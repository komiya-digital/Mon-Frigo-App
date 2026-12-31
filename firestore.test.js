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

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function pastDate(msAgo = 10000) {
  return new Date(Date.now() - msAgo);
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

test("Unauthenticated users cannot read or write any personal Mon Frigo path", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID))
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("fridge_items").get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("fridge_items")
      .doc("item_1")
      .set(validFridgeItem(ALICE_UID))
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("shopping_items").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("meal_plans").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("meal_logs").get()
  );
});

test("User profile: owner create, partial update, immutable guards, and list denial", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(profileRef.set(validProfile(ALICE_UID)));
  await assertSucceeds(profileRef.get());
  await assertFails(aliceDb.collection("users").get());

  // Partial update allowed
  await assertSucceeds(
    profileRef.update({
      displayName: "Camille D.",
      darkMode: true,
      updatedAt: pastDate(1000),
    })
  );

  // Immutable createdAt mutation rejected
  await assertFails(
    profileRef.update({
      createdAt: pastDate(500),
      updatedAt: pastDate(500),
    })
  );

  // Extra id field rejected
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).set({
      ...validProfile(BOB_UID),
      id: BOB_UID,
    })
  );

  // Future timestamp rejected
  const futureProfile = validProfile(ALICE_UID);
  futureProfile.updatedAt = new Date(Date.now() + 60000);
  await assertFails(profileRef.update({ updatedAt: futureProfile.updatedAt }));
});

test("Fridge items: owner CRUD, optional ingredientId omission, invalid enum/qty rejection", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("fridge_items");

  // Full payload with ingredientId
  await assertSucceeds(col.doc("item_1").set(validFridgeItem(ALICE_UID)));

  // Payload omitting optional ingredientId (mirrors Kotlin buildMap)
  const noIng = validFridgeItem(ALICE_UID);
  delete noIng.ingredientId;
  await assertSucceeds(col.doc("item_2").set(noIng));

  // Partial quantity/status update
  await assertSucceeds(
    col.doc("item_1").update({
      quantity: 150.0,
      updatedAt: pastDate(1000),
    })
  );
  await assertSucceeds(
    col.doc("item_1").update({
      status: "CONSUMED",
      updatedAt: pastDate(500),
    })
  );

  // List works even on owner collection
  await assertSucceeds(col.get());

  // Reject negative quantity, extra id key, invalid status
  await assertFails(
    col.doc("item_bad_qty").set({ ...validFridgeItem(ALICE_UID), quantity: -2 })
  );
  await assertFails(
    col.doc("item_bad_id").set({ ...validFridgeItem(ALICE_UID), id: "item_bad_id" })
  );
  await assertFails(
    col.doc("item_bad_status").set({ ...validFridgeItem(ALICE_UID), status: "EXPIRED_HACK" })
  );

  await assertSucceeds(col.doc("item_2").delete());
});

test("Shopping items: owner create, toggle bought, optional keys omitted, delete", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("shopping_items");

  await assertSucceeds(col.doc("shop_1").set(validShoppingItem(ALICE_UID)));

  const minimal = validShoppingItem(ALICE_UID);
  delete minimal.ingredientId;
  delete minimal.sourceRecipeId;
  await assertSucceeds(col.doc("shop_2").set(minimal));

  await assertSucceeds(
    col.doc("shop_1").update({
      bought: true,
      updatedAt: pastDate(1000),
    })
  );

  // Reject legacy isBought key mismatch
  await assertFails(
    col.doc("shop_1").update({
      isBought: true,
      updatedAt: pastDate(500),
    })
  );

  await assertSucceeds(col.get());
  await assertSucceeds(col.doc("shop_1").delete());
});

test("Meal plans & meal logs: Kotlin range queries succeed and invalid fields fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const plansCol = aliceDb.collection("users").doc(ALICE_UID).collection("meal_plans");
  const logsCol = aliceDb.collection("users").doc(ALICE_UID).collection("meal_logs");

  await assertSucceeds(plansCol.doc("20450_LUNCH").set(validMealPlan(ALICE_UID)));
  await assertSucceeds(
    plansCol
      .where("planDateEpochDay", ">=", 20450)
      .where("planDateEpochDay", "<=", 20456)
      .get()
  );
  await assertSucceeds(
    plansCol.doc("20450_LUNCH").update({
      completed: true,
      updatedAt: pastDate(1000),
    })
  );
  await assertFails(
    plansCol.doc("20450_DINNER").set({ ...validMealPlan(ALICE_UID), mealType: "SNACK" })
  );

  await assertSucceeds(logsCol.doc("log_1").set(validMealLog(ALICE_UID)));
  await assertSucceeds(logsCol.where("logDateEpochDay", ">=", 20444).get());
  await assertFails(
    logsCol.doc("log_bad").set({ ...validMealLog(ALICE_UID), calories: 99999 })
  );
});

test("Cross-user isolation: Alice cannot read, list, update, or delete Bob's data", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const adminDb = ctx.firestore();
    await adminDb.collection("users").doc(BOB_UID).set(validProfile(BOB_UID));
    await adminDb
      .collection("users")
      .doc(BOB_UID)
      .collection("fridge_items")
      .doc("bob_item")
      .set(validFridgeItem(BOB_UID));
    await adminDb
      .collection("users")
      .doc(BOB_UID)
      .collection("shopping_items")
      .doc("bob_shop")
      .set(validShoppingItem(BOB_UID));
    await adminDb
      .collection("users")
      .doc(BOB_UID)
      .collection("meal_plans")
      .doc("20450_LUNCH")
      .set(validMealPlan(BOB_UID));
    await adminDb
      .collection("users")
      .doc(BOB_UID)
      .collection("meal_logs")
      .doc("bob_log")
      .set(validMealLog(BOB_UID));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobRoot = aliceDb.collection("users").doc(BOB_UID);

  await assertFails(bobRoot.get());
  await assertFails(bobRoot.update({ displayName: "Hacked", updatedAt: pastDate(500) }));
  await assertFails(bobRoot.collection("fridge_items").get());
  await assertFails(bobRoot.collection("fridge_items").doc("bob_item").delete());
  await assertFails(bobRoot.collection("shopping_items").get());
  await assertFails(bobRoot.collection("meal_plans").get());
  await assertFails(bobRoot.collection("meal_logs").get());
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("fridge_items").doc("spoof").set(validFridgeItem(BOB_UID))
  );
});
