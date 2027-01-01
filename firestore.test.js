const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";
const ADMIN_UID = "admin_001";
const ADMIN_EMAIL = "ivoircenter@gmail.com";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function pastDate(msAgo = 10000) {
  return new Date(Date.now() - msAgo);
}

function futureDays(days) {
  return new Date(Date.now() + days * 24 * 60 * 60 * 1000);
}

function adminContext() {
  return testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  });
}

function spoofedAdminContext() {
  return testEnv.authenticatedContext("spoof_999", {
    email: ADMIN_EMAIL,
    email_verified: false,
  });
}

function aliceContext() {
  return testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  });
}

function bobContext() {
  return testEnv.authenticatedContext(BOB_UID, {
    email: "bob@example.com",
    email_verified: true,
  });
}

function validProfile(uid) {
  const ts = pastDate(10000);
  return {
    userId: uid,
    displayName: "Camille",
    email: "camille@example.com",
    goal: "MAINTENANCE",
    weightKg: 70.0,
    heightCm: 172.0,
    age: 28,
    gender: "FEMALE",
    activityLevel: "MODERATE",
    notificationsEnabled: false,
    reminderHour: 18,
    reminderMinute: 0,
    darkMode: false,
    onboardingCompleted: true,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validFridgeItem(uid) {
  const ts = pastDate(10000);
  return {
    userId: uid,
    ingredientId: "tomate",
    customName: "Tomates cerises",
    quantity: 250.0,
    unit: "G",
    location: "FRIDGE",
    addedDateEpochDay: 20450,
    expirationDateEpochDay: 20455,
    status: "AVAILABLE",
    createdAt: ts,
    updatedAt: ts,
  };
}

function validShoppingItem(uid) {
  const ts = pastDate(10000);
  return {
    userId: uid,
    ingredientId: "poulet",
    customName: "Filet de poulet",
    quantity: 500.0,
    unit: "G",
    category: "VIANDES",
    bought: false,
    sourceRecipeId: "rec_bowl_poulet",
    createdAt: ts,
    updatedAt: ts,
  };
}

function validMealPlan(uid) {
  const ts = pastDate(10000);
  return {
    userId: uid,
    planDateEpochDay: 20450,
    mealType: "LUNCH",
    recipeId: "rec_bowl_poulet",
    servings: 1,
    completed: false,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validMealLog(uid) {
  const ts = pastDate(10000);
  return {
    userId: uid,
    recipeId: "rec_bowl_poulet",
    title: "Bowl poulet avocat",
    logDateEpochDay: 20450,
    calories: 560,
    proteinsG: 42.5,
    carbsG: 48.0,
    fatsG: 20.5,
    rescuedUrgentCount: 2,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validMonthlyPlan() {
  return {
    code: "monthly",
    name: "Mensuel",
    description: "Planning hebdo et macros détaillées",
    priceFcfa: 1500,
    durationDays: 30,
    planType: "PAID",
    active: true,
    badge: "Populaire",
    sortOrder: 3,
    updatedAt: pastDate(5000),
  };
}

function validSettings(adminEmails = [ADMIN_EMAIL]) {
  return {
    waveInstructions: "Envoyez via le lien Wave reçu.",
    orangeMoneyInstructions: "Réglez via le lien Orange Money reçu.",
    otherInstructions: "Autre moyen convenu avec le support.",
    supportContact: ADMIN_EMAIL,
    paymentNotice: "Activation après vérification réelle de l'encaissement.",
    trialDurationDays: 7,
    adminEmails,
    updatedAt: pastDate(5000),
  };
}

function validOrder(uid, overrides = {}) {
  const ts = pastDate(5000);
  return {
    userId: uid,
    userEmail: "alice@example.com",
    userName: "Alice",
    orderRef: "MF-20270101-AB12",
    planId: "monthly",
    planName: "Mensuel",
    amountFcfa: 1500,
    durationDays: 30,
    status: "pending_link",
    createdAt: ts,
    updatedAt: ts,
    ...overrides,
  };
}

async function seedPlansAndSettings() {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("subscription_plans").doc("monthly").set(validMonthlyPlan());
    await db.collection("payment_settings").doc("global").set(validSettings());
  });
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Existing personal collections remain protected & isolated", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("subscription_plans").get());
  await assertFails(unauthDb.collection("payment_orders").get());

  const aliceDb = aliceContext().firestore();
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID)));
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("fridge_items").doc("item_1").set(validFridgeItem(ALICE_UID))
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("shopping_items").doc("shop_1").set(validShoppingItem(ALICE_UID))
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("meal_plans").doc("20450_LUNCH").set(validMealPlan(ALICE_UID))
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("meal_logs").doc("log_1").set(validMealLog(ALICE_UID))
  );

  const bobDb = bobContext().firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("fridge_items").get());
});

test("Admin authorization blocks unverified email spoof and regular users", async () => {
  await seedPlansAndSettings();

  const spoofDb = spoofedAdminContext().firestore();
  const aliceDb = aliceContext().firestore();
  const realAdminDb = adminContext().firestore();

  // Unverified spoof cannot edit plans, settings, or read admin_logs
  await assertFails(spoofDb.collection("subscription_plans").doc("monthly").set(validMonthlyPlan()));
  await assertFails(spoofDb.collection("payment_settings").doc("global").update({ supportContact: "hacked@evil.com", updatedAt: pastDate(1000) }));
  await assertFails(spoofDb.collection("admin_logs").get());
  await assertFails(spoofDb.collection("subscriptions").get());

  // Regular user can read plans/settings global, cannot write or list settings/logs
  await assertSucceeds(aliceDb.collection("subscription_plans").get());
  await assertSucceeds(aliceDb.collection("payment_settings").doc("global").get());
  await assertFails(aliceDb.collection("payment_settings").get());
  await assertFails(aliceDb.collection("subscription_plans").doc("monthly").update({ priceFcfa: 1, updatedAt: pastDate(1000) }));
  await assertFails(aliceDb.collection("admin_logs").get());

  // Verified admin succeeds
  await assertSucceeds(
    realAdminDb.collection("subscription_plans").doc("monthly").update({
      priceFcfa: 2000,
      updatedAt: pastDate(1000),
    })
  );
  await assertSucceeds(
    realAdminDb.collection("admin_logs").doc("log_1").set({
      actorUid: ADMIN_UID,
      actorEmail: ADMIN_EMAIL,
      action: "UPDATE_PLAN_PRICE",
      targetType: "PLAN",
      targetId: "monthly",
      summary: "Tarif mensuel passé à 2000 FCFA",
      createdAt: pastDate(1000),
    })
  );
  // Admin logs are append-only (no update/delete even for admin)
  await assertFails(realAdminDb.collection("admin_logs").doc("log_1").delete());
  await assertFails(realAdminDb.collection("admin_logs").doc("log_1").update({ summary: "tampered" }));
});

test("Dynamic admin email list in payment_settings works cleanly", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().collection("payment_settings").doc("global").set(
      validSettings([ADMIN_EMAIL, "delegate@example.com"])
    );
  });

  const delegateDb = testEnv.authenticatedContext("del_1", {
    email: "delegate@example.com",
    email_verified: true,
  }).firestore();

  await assertSucceeds(delegateDb.collection("subscription_plans").doc("weekly").set({
    code: "weekly",
    name: "Hebdomadaire",
    description: "7 jours Premium",
    priceFcfa: 500,
    durationDays: 7,
    planType: "PAID",
    active: true,
    sortOrder: 2,
    updatedAt: pastDate(1000),
  }));
});

test("Payment order lifecycle: price lock, no self-approval, https link, admin approval & terminal lock", async () => {
  await seedPlansAndSettings();
  const aliceDb = aliceContext().firestore();
  const bobDb = bobContext().firestore();
  const adminDb = adminContext().firestore();

  // Reject tampered price
  await assertFails(aliceDb.collection("payment_orders").doc("ord_bad_price").set(validOrder(ALICE_UID, { amountFcfa: 100 })));
  // Reject creating order directly as approved or with paymentLink
  await assertFails(aliceDb.collection("payment_orders").doc("ord_bad_status").set(validOrder(ALICE_UID, { status: "approved" })));
  await assertFails(
    aliceDb.collection("payment_orders").doc("ord_bad_link").set(
      validOrder(ALICE_UID, { paymentLink: "https://pay.wave.com/fake" })
    )
  );

  // Valid user order creation
  const orderRef = aliceDb.collection("payment_orders").doc("ord_1");
  await assertSucceeds(orderRef.set(validOrder(ALICE_UID)));

  // Cross-user isolation on orders
  await assertFails(bobDb.collection("payment_orders").doc("ord_1").get());
  await assertFails(bobDb.collection("payment_orders").get()); // unfiltered list denied
  await assertSucceeds(aliceDb.collection("payment_orders").where("userId", "==", ALICE_UID).get());
  await assertSucceeds(adminDb.collection("payment_orders").get());

  // User cannot skip to payment_reported before link is attached
  await assertFails(orderRef.update({
    status: "payment_reported",
    transactionRef: "TX123456",
    reportedMethod: "Wave",
    reportedAt: pastDate(1000),
    updatedAt: pastDate(1000),
  }));

  // Admin rejects javascript: URL
  await assertFails(adminDb.collection("payment_orders").doc("ord_1").update({
    status: "awaiting_payment",
    paymentLink: "javascript:alert(1)",
    linkAssignedAt: pastDate(1000),
    updatedAt: pastDate(1000),
  }));

  // Admin attaches valid https:// payment link
  await assertSucceeds(adminDb.collection("payment_orders").doc("ord_1").update({
    status: "awaiting_payment",
    paymentLink: "https://pay.wave.com/m/merchant/1500",
    paymentProvider: "Wave",
    linkAssignedAt: pastDate(1000),
    updatedAt: pastDate(1000),
  }));

  // User reports transaction ref
  await assertSucceeds(orderRef.update({
    status: "payment_reported",
    transactionRef: "WV-987654321",
    reportedMethod: "Wave",
    reportedAt: pastDate(500),
    updatedAt: pastDate(500),
  }));

  // User CANNOT self-approve
  await assertFails(orderRef.update({
    status: "approved",
    reviewedBy: "alice@example.com",
    reviewedAt: pastDate(200),
    updatedAt: pastDate(200),
  }));

  // Admin approves reported payment
  await assertSucceeds(adminDb.collection("payment_orders").doc("ord_1").update({
    status: "approved",
    reviewedBy: ADMIN_EMAIL,
    reviewedAt: pastDate(100),
    updatedAt: pastDate(100),
  }));

  // Terminal state locked against mutation and deletion
  await assertFails(adminDb.collection("payment_orders").doc("ord_1").update({
    status: "rejected",
    rejectionReason: "too late",
    updatedAt: pastDate(50),
  }));
  await assertFails(adminDb.collection("payment_orders").doc("ord_1").delete());
});

test("Subscriptions: single manual 7-day trial, no paid escalation, auto-expire downgrade, admin renewal", async () => {
  const aliceDb = aliceContext().firestore();
  const bobDb = bobContext().firestore();
  const adminDb = adminContext().firestore();
  const aliceSubRef = aliceDb.collection("subscriptions").doc(ALICE_UID);

  // Cannot create paid active subscription as user
  await assertFails(aliceSubRef.set({
    userId: ALICE_UID,
    status: "active",
    planId: "annual",
    planName: "Annuel",
    isTrial: false,
    trialUsed: false,
    startedAt: pastDate(2000),
    expiresAt: futureDays(365),
    renewalCount: 0,
    createdAt: pastDate(2000),
    updatedAt: pastDate(2000),
  }));

  // Cannot claim 30-day trial
  await assertFails(aliceSubRef.set({
    userId: ALICE_UID,
    status: "active",
    planId: "trial_7d",
    planName: "Essai 7 jours",
    isTrial: true,
    trialUsed: true,
    startedAt: pastDate(2000),
    expiresAt: futureDays(30),
    renewalCount: 0,
    createdAt: pastDate(2000),
    updatedAt: pastDate(2000),
  }));

  // Valid manual 7-day trial activation on fresh account
  await assertSucceeds(aliceSubRef.set({
    userId: ALICE_UID,
    userEmail: "alice@example.com",
    userName: "Alice",
    status: "active",
    planId: "trial_7d",
    planName: "Essai découverte 7 jours",
    isTrial: true,
    trialUsed: true,
    startedAt: pastDate(2000),
    expiresAt: futureDays(6.9),
    renewalCount: 0,
    createdAt: pastDate(2000),
    updatedAt: pastDate(2000),
  }));

  // Cross-user isolation on subscriptions
  await assertFails(bobDb.collection("subscriptions").doc(ALICE_UID).get());
  await assertFails(aliceDb.collection("subscriptions").get());

  // User cannot extend trial or reset trialUsed
  await assertFails(aliceSubRef.update({
    expiresAt: futureDays(30),
    updatedAt: pastDate(1000),
  }));
  await assertFails(aliceSubRef.update({
    trialUsed: false,
    updatedAt: pastDate(1000),
  }));

  // Simulate expired subscription and verify owner can mark expired
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().collection("subscriptions").doc(ALICE_UID).update({
      expiresAt: pastDate(60000),
    });
  });

  await assertSucceeds(aliceSubRef.update({
    status: "expired",
    updatedAt: pastDate(500),
  }));

  // Second trial attempt strictly rejected
  await assertFails(aliceSubRef.update({
    status: "active",
    planId: "trial_7d",
    planName: "Essai découverte 7 jours",
    isTrial: true,
    trialUsed: true,
    startedAt: pastDate(400),
    expiresAt: futureDays(6.9),
    updatedAt: pastDate(400),
  }));

  // Admin activates paid renewal & writes immutable history
  await assertSucceeds(adminDb.collection("subscriptions").doc(ALICE_UID).update({
    status: "active",
    planId: "monthly",
    planName: "Mensuel",
    isTrial: false,
    startedAt: pastDate(300),
    expiresAt: futureDays(30),
    renewalCount: 1,
    updatedBy: ADMIN_EMAIL,
    updatedAt: pastDate(300),
  }));
  await assertSucceeds(
    adminDb.collection("subscriptions").doc(ALICE_UID).collection("history").doc("evt_1").set({
      userId: ALICE_UID,
      eventType: "ACTIVATED",
      planId: "monthly",
      planName: "Mensuel",
      durationDays: 30,
      actorEmail: ADMIN_EMAIL,
      newExpiresAt: futureDays(30),
      createdAt: pastDate(300),
    })
  );
  // History is immutable
  await assertFails(aliceSubRef.collection("history").doc("evt_1").delete());
  await assertSucceeds(aliceSubRef.collection("history").get());
});
