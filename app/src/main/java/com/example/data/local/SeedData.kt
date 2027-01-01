package com.example.data.local

import com.example.data.local.catalog.CatalogAfricaIntlExtraRecipes
import com.example.data.local.catalog.CatalogBuilder
import com.example.data.local.catalog.CatalogHealthyFusionExtraRecipes
import com.example.data.local.catalog.CatalogIngredients
import com.example.data.local.catalog.CatalogIntlFusionRecipes
import com.example.data.local.catalog.CatalogIvorianExtraRecipes
import com.example.data.local.catalog.CatalogIvorianRecipes
import com.example.data.local.catalog.CatalogWestAfricanExtraRecipes
import com.example.data.local.catalog.CatalogWestAfricanRecipes
import com.example.domain.DateUtils

/**
 * Offline bundled catalog: 230 structured recipes (65 Ivorian, 65 West/Central African,
 * 100 African/International/Healthy/Fusion) with verifiable nutrition computed from CatalogIngredients.
 */
object SeedData {
    const val STEP_DELIMITER = CatalogBuilder.STEP_DELIMITER

    val ingredients: List<IngredientEntity> = CatalogIngredients.all

    private val allBuiltRecipes: List<CatalogBuilder.BuiltRecipe> =
        CatalogIvorianRecipes.all +
            CatalogIvorianExtraRecipes.all +
            CatalogWestAfricanRecipes.all +
            CatalogWestAfricanExtraRecipes.all +
            CatalogIntlFusionRecipes.all +
            CatalogAfricaIntlExtraRecipes.all +
            CatalogHealthyFusionExtraRecipes.all

    val recipes: List<RecipeEntity> = allBuiltRecipes.map { it.entity }

    val recipeIngredients: List<RecipeIngredientEntity> = allBuiltRecipes.flatMap { it.ingredients }

    fun demoFridgeItems(): List<FridgeItemEntity> {
        val today = DateUtils.todayEpochDay()
        return listOf(
            FridgeItemEntity(
                ingredientId = "ing-27",
                customName = "Épinards frais",
                quantity = 150.0,
                unit = "G",
                location = "FRIDGE",
                addedDateEpochDay = today - 3,
                expirationDateEpochDay = today + 1
            ),
            FridgeItemEntity(
                ingredientId = "ing-2",
                customName = "Blanc de poulet",
                quantity = 320.0,
                unit = "G",
                location = "FRIDGE",
                addedDateEpochDay = today - 2,
                expirationDateEpochDay = today + 2
            ),
            FridgeItemEntity(
                ingredientId = "ing-57",
                customName = "Attiéké (semoule de manioc)",
                quantity = 400.0,
                unit = "G",
                location = "FRIDGE",
                addedDateEpochDay = today - 1,
                expirationDateEpochDay = today + 3
            ),
            FridgeItemEntity(
                ingredientId = "ing-1",
                customName = "Œuf",
                quantity = 6.0,
                unit = "PIECE",
                location = "FRIDGE",
                addedDateEpochDay = today - 1,
                expirationDateEpochDay = today + 14
            ),
            FridgeItemEntity(
                ingredientId = "ing-20",
                customName = "Tomate",
                quantity = 4.0,
                unit = "PIECE",
                location = "FRIDGE",
                addedDateEpochDay = today - 1,
                expirationDateEpochDay = today + 4
            ),
            FridgeItemEntity(
                ingredientId = "ing-22",
                customName = "Oignon",
                quantity = 3.0,
                unit = "PIECE",
                location = "PANTRY",
                addedDateEpochDay = today - 4,
                expirationDateEpochDay = today + 20
            ),
            FridgeItemEntity(
                ingredientId = "ing-11",
                customName = "Riz basmati",
                quantity = 500.0,
                unit = "G",
                location = "PANTRY",
                addedDateEpochDay = today - 10,
                expirationDateEpochDay = today + 180
            ),
            FridgeItemEntity(
                ingredientId = "ing-5",
                customName = "Thon en boîte",
                quantity = 260.0,
                unit = "G",
                location = "PANTRY",
                addedDateEpochDay = today - 12,
                expirationDateEpochDay = today + 240
            )
        )
    }
}
