import * as admin from "firebase-admin";
import { getFirestore, FieldValue, Timestamp } from "firebase-admin/firestore";
import { onCall, HttpsError } from "firebase-functions/v2/https";
import { onSchedule } from "firebase-functions/v2/scheduler";

admin.initializeApp();

const DATABASE_ID = "ai-studio-android-monfrigo-1e08aa31-bcd7-4c91-b4d5-a7508bdbb80d";
const db = getFirestore(DATABASE_ID);

const DEFAULT_ADMIN_EMAIL = "ivoircenter@gmail.com";
const MS_PER_DAY = 86_400_000;

async function assertAdmin(request: { auth?: { uid: string; token: Record<string, unknown> } }): Promise<{ uid: string; email: string }> {
  if (!request.auth) {
    throw new HttpsError("unauthenticated", "Connexion requise.");
  }
  const email = String(request.auth.token.email ?? "").trim().toLowerCase();
  const verified = request.auth.token.email_verified === true;
  if (!email || !verified) {
    throw new HttpsError("permission-denied", "Adresse e-mail non vérifiée.");
  }

  if (email === DEFAULT_ADMIN_EMAIL) {
    return { uid: request.auth.uid, email };
  }

  const settingsSnap = await db.collection("payment_settings").doc("global").get();
  const adminEmails: string[] = Array.isArray(settingsSnap.data()?.adminEmails)
    ? settingsSnap.data()!.adminEmails.map((e: string) => String(e).toLowerCase())
    : [];

  if (!adminEmails.includes(email)) {
    throw new HttpsError("permission-denied", "Accès administrateur refusé.");
  }
  return { uid: request.auth.uid, email };
}

function computeCumulativeExpiry(
  currentStatus: string | undefined,
  currentExpiresAt: Timestamp | undefined,
  durationDays: number
): Timestamp {
  const nowMs = Date.now();
  const baseMs =
    currentStatus === "active" && currentExpiresAt && currentExpiresAt.toMillis() > nowMs
      ? currentExpiresAt.toMillis()
      : nowMs;
  return Timestamp.fromMillis(baseMs + durationDays * MS_PER_DAY);
}

/**
 * Validates a reported payment order after real receipt verification.
 * Performs cumulative renewal atomically and writes history + admin audit log.
 */
export const approvePaymentOrder = onCall({ region: "europe-west1" }, async (request) => {
  const actor = await assertAdmin(request);
  const orderId = String(request.data?.orderId ?? "").trim();
  const adminNote = String(request.data?.adminNote ?? "").trim().slice(0, 300);
  if (!orderId) {
    throw new HttpsError("invalid-argument", "orderId requis.");
  }

  const result = await db.runTransaction(async (tx) => {
    const orderRef = db.collection("payment_orders").doc(orderId);
    const orderSnap = await tx.get(orderRef);
    if (!orderSnap.exists) {
      throw new HttpsError("not-found", "Commande introuvable.");
    }
    const order = orderSnap.data()!;
    if (order.status !== "payment_reported") {
      throw new HttpsError("failed-precondition", "La commande n'est pas au statut payment_reported.");
    }

    const userId = String(order.userId);
    const durationDays = Number(order.durationDays);
    const subRef = db.collection("subscriptions").doc(userId);
    const subSnap = await tx.get(subRef);
    const existingSub = subSnap.exists ? subSnap.data() : undefined;
    const isRenewal =
      existingSub?.status === "active" &&
      existingSub?.expiresAt instanceof Timestamp &&
      existingSub.expiresAt.toMillis() > Date.now();
    const newExpiresAt = computeCumulativeExpiry(existingSub?.status, existingSub?.expiresAt, durationDays);

    tx.update(orderRef, {
      status: "approved",
      reviewedBy: actor.email,
      reviewedAt: FieldValue.serverTimestamp(),
      updatedAt: FieldValue.serverTimestamp(),
      ...(adminNote ? { adminNote } : {}),
    });

    tx.set(subRef, {
      userId,
      userEmail: String(order.userEmail ?? ""),
      userName: String(order.userName ?? "Membre"),
      status: "active",
      planId: String(order.planId),
      planName: String(order.planName),
      isTrial: false,
      trialUsed: Boolean(existingSub?.trialUsed ?? false),
      startedAt: isRenewal && existingSub?.startedAt ? existingSub.startedAt : FieldValue.serverTimestamp(),
      expiresAt: newExpiresAt,
      lastOrderId: orderId,
      lastOrderRef: String(order.orderRef),
      renewalCount: Number(existingSub?.renewalCount ?? 0) + (isRenewal ? 1 : 0),
      updatedBy: actor.email,
      createdAt: existingSub?.createdAt ?? FieldValue.serverTimestamp(),
      updatedAt: FieldValue.serverTimestamp(),
    });

    tx.set(subRef.collection("history").doc(), {
      userId,
      eventType: isRenewal ? "RENEWED" : "ACTIVATED",
      planId: String(order.planId),
      planName: String(order.planName),
      durationDays,
      orderId,
      orderRef: String(order.orderRef),
      note: adminNote || `Validation serveur (${order.reportedMethod ?? "Mobile Money"} · ${order.transactionRef ?? "—"})`,
      actorEmail: actor.email,
      newExpiresAt,
      createdAt: FieldValue.serverTimestamp(),
    });

    tx.set(db.collection("admin_logs").doc(), {
      actorUid: actor.uid,
      actorEmail: actor.email,
      action: isRenewal ? "APPROVE_RENEWAL" : "APPROVE_ORDER",
      targetType: "ORDER",
      targetId: orderId,
      summary: `Validation ${order.orderRef} → ${order.planName} (${durationDays} j)`,
      createdAt: FieldValue.serverTimestamp(),
    });

    return { userId, isRenewal, expiresAtMs: newExpiresAt.toMillis() };
  });

  return result;
});

/**
 * Rejects a reported payment order with mandatory reason.
 */
export const rejectPaymentOrder = onCall({ region: "europe-west1" }, async (request) => {
  const actor = await assertAdmin(request);
  const orderId = String(request.data?.orderId ?? "").trim();
  const reason = String(request.data?.reason ?? "").trim().slice(0, 300);
  if (!orderId || reason.length < 3) {
    throw new HttpsError("invalid-argument", "orderId et motif requis.");
  }

  await db.runTransaction(async (tx) => {
    const orderRef = db.collection("payment_orders").doc(orderId);
    const snap = await tx.get(orderRef);
    if (!snap.exists) throw new HttpsError("not-found", "Commande introuvable.");
    const order = snap.data()!;
    if (order.status !== "payment_reported") {
      throw new HttpsError("failed-precondition", "Statut de commande incompatible.");
    }

    tx.update(orderRef, {
      status: "rejected",
      rejectionReason: reason,
      reviewedBy: actor.email,
      reviewedAt: FieldValue.serverTimestamp(),
      updatedAt: FieldValue.serverTimestamp(),
    });

    tx.set(db.collection("subscriptions").doc(String(order.userId)).collection("history").doc(), {
      userId: String(order.userId),
      eventType: "ORDER_REJECTED",
      planId: String(order.planId),
      planName: String(order.planName),
      durationDays: 0,
      orderId,
      orderRef: String(order.orderRef),
      note: reason,
      actorEmail: actor.email,
      createdAt: FieldValue.serverTimestamp(),
    });

    tx.set(db.collection("admin_logs").doc(), {
      actorUid: actor.uid,
      actorEmail: actor.email,
      action: "REJECT_ORDER",
      targetType: "ORDER",
      targetId: orderId,
      summary: `Refus ${order.orderRef} : ${reason}`,
      createdAt: FieldValue.serverTimestamp(),
    });
  });

  return { ok: true };
});

/**
 * Grants complimentary Premium access to a user.
 */
export const grantPremium = onCall({ region: "europe-west1" }, async (request) => {
  const actor = await assertAdmin(request);
  const targetUid = String(request.data?.userId ?? "").trim();
  const durationDays = Number(request.data?.durationDays ?? 30);
  const note = String(request.data?.note ?? "Accès Premium offert").trim().slice(0, 300);
  if (!targetUid || durationDays < 1 || durationDays > 3650) {
    throw new HttpsError("invalid-argument", "Paramètres invalides.");
  }

  const subRef = db.collection("subscriptions").doc(targetUid);
  await db.runTransaction(async (tx) => {
    const snap = await tx.get(subRef);
    const existing = snap.exists ? snap.data() : undefined;
    const newExpiresAt = computeCumulativeExpiry(existing?.status, existing?.expiresAt, durationDays);

    tx.set(subRef, {
      userId: targetUid,
      userEmail: String(existing?.userEmail ?? ""),
      userName: String(existing?.userName ?? "Membre"),
      status: "active",
      planId: `gift_${durationDays}d`,
      planName: `Premium offert (${durationDays} j)`,
      isTrial: false,
      trialUsed: Boolean(existing?.trialUsed ?? false),
      startedAt: FieldValue.serverTimestamp(),
      expiresAt: newExpiresAt,
      renewalCount: Number(existing?.renewalCount ?? 0),
      updatedBy: actor.email,
      createdAt: existing?.createdAt ?? FieldValue.serverTimestamp(),
      updatedAt: FieldValue.serverTimestamp(),
    });

    tx.set(subRef.collection("history").doc(), {
      userId: targetUid,
      eventType: "GRANTED",
      planId: `gift_${durationDays}d`,
      planName: `Premium offert (${durationDays} j)`,
      durationDays,
      note,
      actorEmail: actor.email,
      newExpiresAt,
      createdAt: FieldValue.serverTimestamp(),
    });

    tx.set(db.collection("admin_logs").doc(), {
      actorUid: actor.uid,
      actorEmail: actor.email,
      action: "GRANT_FREE_PREMIUM",
      targetType: "SUBSCRIPTION",
      targetId: targetUid,
      summary: `Premium offert (${durationDays} j) à ${existing?.userEmail || targetUid}`,
      createdAt: FieldValue.serverTimestamp(),
    });
  });

  return { ok: true };
});

/**
 * Suspends an active subscription.
 */
export const suspendSubscription = onCall({ region: "europe-west1" }, async (request) => {
  const actor = await assertAdmin(request);
  const targetUid = String(request.data?.userId ?? "").trim();
  const reason = String(request.data?.reason ?? "Suspendu par l'administration").trim().slice(0, 300);
  if (!targetUid) throw new HttpsError("invalid-argument", "userId requis.");

  const subRef = db.collection("subscriptions").doc(targetUid);
  const batch = db.batch();
  batch.update(subRef, {
    status: "suspended",
    suspendedAt: FieldValue.serverTimestamp(),
    suspensionReason: reason,
    updatedBy: actor.email,
    updatedAt: FieldValue.serverTimestamp(),
  });
  batch.set(subRef.collection("history").doc(), {
    userId: targetUid,
    eventType: "SUSPENDED",
    planId: "suspended",
    planName: "Suspendu",
    durationDays: 0,
    note: reason,
    actorEmail: actor.email,
    createdAt: FieldValue.serverTimestamp(),
  });
  batch.set(db.collection("admin_logs").doc(), {
    actorUid: actor.uid,
    actorEmail: actor.email,
    action: "SUSPEND_SUBSCRIPTION",
    targetType: "SUBSCRIPTION",
    targetId: targetUid,
    summary: `Suspension de ${targetUid} : ${reason}`,
    createdAt: FieldValue.serverTimestamp(),
  });
  await batch.commit();
  return { ok: true };
});

/**
 * Daily scheduled job: automatically expires active subscriptions past expiresAt
 * and returns those accounts to Free access with an immutable history event.
 */
export const expireSubscriptions = onSchedule(
  { schedule: "every 6 hours", region: "europe-west1", timeZone: "Africa/Abidjan" },
  async () => {
    const now = Timestamp.now();
    const snap = await db
      .collection("subscriptions")
      .where("status", "==", "active")
      .where("expiresAt", "<=", now)
      .limit(200)
      .get();

    if (snap.empty) return;

    const batch = db.batch();
    snap.docs.forEach((doc) => {
      const data = doc.data();
      batch.update(doc.ref, {
        status: "expired",
        updatedAt: FieldValue.serverTimestamp(),
      });
      batch.set(doc.ref.collection("history").doc(), {
        userId: doc.id,
        eventType: "EXPIRED",
        planId: String(data.planId ?? "free"),
        planName: String(data.planName ?? "Premium"),
        durationDays: 0,
        note: "Expiration automatique côté serveur : retour au compte gratuit.",
        actorEmail: "system@monfrigo",
        createdAt: FieldValue.serverTimestamp(),
      });
    });

    await batch.commit();
  }
);
