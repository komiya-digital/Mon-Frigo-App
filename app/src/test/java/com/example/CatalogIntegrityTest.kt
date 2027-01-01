package com.example

import com.example.data.local.SeedData
import com.example.data.local.catalog.CatalogIngredients
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogIntegrityTest {
    @Test
    fun offlineCatalogHas370IngredientsAnd230Recipes() {
        assertEquals(370, CatalogIngredients.all.size)
        assertEquals(370, CatalogIngredients.all.map { it.id }.toSet().size)
        assertEquals(370, SeedData.ingredients.size)
        assertEquals(230, SeedData.recipes.size)
        assertEquals(230, SeedData.recipes.map { it.id }.toSet().size)
        assertTrue(SeedData.recipeIngredients.isNotEmpty())
        val recipeIds = SeedData.recipes.map { it.id }.toSet()
        assertTrue(SeedData.recipeIngredients.all { it.recipeId in recipeIds })
    }
}
