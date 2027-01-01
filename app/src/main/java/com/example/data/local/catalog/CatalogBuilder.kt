package com.example.data.local.catalog

import com.example.data.local.RecipeEntity
import com.example.data.local.RecipeIngredientEntity
import java.net.URLEncoder
import kotlin.math.roundToInt

/**
 * Helper to construct recipe entries with mathematically computed nutrition totals
 * directly derived from CatalogIngredients (no invented macro values).
 */
object CatalogBuilder {
    const val STEP_DELIMITER = "\n|||\n"

    /**
     * Builds an official Wikimedia Commons Special:FilePath redirect URL for a verified filename.
     * Coil caches the downloaded image on disk and falls back seamlessly to local drawables offline.
     */
    fun commonsUrl(fileName: String, width: Int = 800): String {
        val encoded = URLEncoder.encode(fileName, "UTF-8").replace("+", "%20")
        return "https://commons.wikimedia.org/wiki/Special:FilePath/$encoded?width=$width"
    }

    // Verified Wikimedia Commons filenames obtained via web search
    object Photos {
        val ATTIEKE_KEDJENOU = commonsUrl("Attiéké et kédjénou de poulet.jpg")
        val ATTIEKE_ALLOCO_POULET = commonsUrl("Attiéké, alloco, poulet.jpg")
        val ATTIEKE = commonsUrl("Attieke.JPG")
        val GARBA = commonsUrl("Garba plat ivoirien.JPG")
        val GARBA_ALT = commonsUrl("Garba de cote d'ivore.jpg")
        val ALLOCO = commonsUrl("Alloco_chaud.JPG")
        val ALLOCO_ALT = commonsUrl("Aloko.jpg")
        val FOUTOU_GRAINE = commonsUrl("Cuisine Ivoirienne Foutou sauce graine.jpg")
        val FOUTOU_IGNAME = commonsUrl("Des vrais paires de foutou igname africain.JPG")
        val FOUFOU_BANANE = commonsUrl("Foufou banane 04.JPG")
        val PLACALI_GOMBO = commonsUrl("Placali à la sauce gombo.jpg")
        val PLACALI_GOMBO_ALT = commonsUrl("Placali avec sauce gombo.jpg")
        val SAUCE_GRAINE_GOMBO = commonsUrl("Sauce graine et sauce gombo accompagnées de riz.jpg")
        val SAUCE_ARACHIDE_RIZ = commonsUrl("Riz avec sauce arachide.jpg")
        val SAUCE_ARACHIDE = commonsUrl("Sauce arachide.jpg")
        val KEDJENOU_POULET = commonsUrl("Kedjenou de Poulet.jpg")
        val KEDJENOU_POISSON = commonsUrl("Kedjenou de Poisson.JPG")
        val KEDJENOU = commonsUrl("Kedjenou.JPG")
        val CHOUKOUYA_POULET = commonsUrl("Choukouya de poulet.JPG")
        val CHOUKOUYA_BOEUF = commonsUrl("Boeuf braisé, Beef Choukouya d'Abidjan,.jpg")
        val POISSON_BRAISE = commonsUrl("Poisson braisé à Kinkole.jpg")

        val THIEBOUDIENNE = commonsUrl("Thieboudienne.JPG")
        val THIEBOUDIENNE_ALT = commonsUrl("Assiette de Thiéboudiène.jpg")
        val YASSA_POULET = commonsUrl("Poulet yassa.jpg")
        val YASSA_POULET_ALT = commonsUrl("Poulet yassa 01.jpg")
        val MAFE = commonsUrl("Mafé Sénégélais.jpg")
        val JOLLOF = commonsUrl("Jollof rice.jpg")
        val JOLLOF_GHANA = commonsUrl("Ghanaian Jollof Rice.jpg")
        val JOLLOF_VEG = commonsUrl("Jollof rice with vegetable.jpg")
        val WAAKYE = commonsUrl("Waakye101.jpg")
        val BANKU = commonsUrl("Banku_with_pepper_in_Asanka.jpg")
        val KELEWELE = commonsUrl("Kelewele.jpg")
        val EGUSI = commonsUrl("EGUSI SOUP.JPG")
        val OGBONO = commonsUrl("Ogbono soup with assorted meats.jpg")
        val MOI_MOI = commonsUrl("Moin Moin.jpg")
        val MOI_MOI_ALT = commonsUrl("Sliced Moi Moi.jpg")
        val SUYA = commonsUrl("Suya in skewers.jpg")
        val PEPPER_SOUP = commonsUrl("A bowl of catfish peppersoup.jpg")
        val AKARA = commonsUrl("Beans Ball-Akara.jpg")
        val NDOLE = commonsUrl("Ndolé camerounais.JPG")
        val NDOLE_ROYAL = commonsUrl("Ndole royal.jpg")
        val POULET_DG = commonsUrl("Poulet DG.JPG")
        val KONTOMIRE = commonsUrl("“Kontomire” stew with “Agushi”.jpg")
        val THIERE_MIL = commonsUrl("Thièré millet couscous 15. to serve.jpg")

        val SHAKSHUKA = commonsUrl("Shakshuka by Calliopejen1.jpg")
        val PAD_THAI = commonsUrl("Phat Thai kung Chang Khien street_stall.jpg")
        val BIBIMBAP = commonsUrl("Dolsot-bibimbap.jpg")
        val RAMEN = commonsUrl("Ramen Bowl.jpg")
        val FALAFEL = commonsUrl("Crispy Falafel.jpg")
        val RATATOUILLE = commonsUrl("Ratatouille.jpg")
        val PAELLA = commonsUrl("01 Paella Valenciana original.jpg")
        val GREEK_SALAD = commonsUrl("Feta Cheese Greek Salad.jpg")
        val AVOCADO_TOAST = commonsUrl("Avocado toast with eggs (28508171495).jpg")
        val FRITTATA = commonsUrl("Frittata (2407295513).jpg")
        val BOLOGNESE = commonsUrl("Spaghetti bolognese (hozinja).jpg")
        val QUINOA_SALAD = commonsUrl("Quinoa salad (8625914022).jpg")
    }

    data class IngUse(
        val id: String,
        val qty: Double,
        val unit: String? = null,
        val optional: Boolean = false
    )

    data class BuiltRecipe(
        val entity: RecipeEntity,
        val ingredients: List<RecipeIngredientEntity>
    )

    fun build(
        id: String,
        title: String,
        description: String,
        prepMin: Int,
        cookMin: Int,
        servings: Int,
        difficulty: String,
        origin: String,
        cuisineRegion: String,
        style: String,
        budgetLevel: String,
        tags: List<String>,
        imageKey: String,
        imageUrl: String?,
        steps: List<String>,
        uses: List<IngUse>
    ): BuiltRecipe {
        var totalCal = 0.0
        var totalProt = 0.0
        var totalCarbs = 0.0
        var totalFat = 0.0

        val ingredientEntities = uses.map { use ->
            val ref = CatalogIngredients.byId[use.id]
                ?: error("Unknown ingredientId '${use.id}' in recipe '$id' ($title)")
            val resolvedUnit = use.unit ?: ref.defaultUnit
            val grams = CatalogIngredients.toGrams(ref.id, use.qty, resolvedUnit)
            val factor = grams / 100.0
            totalCal += ref.caloriesPer100g * factor
            totalProt += ref.proteinsPer100g * factor
            totalCarbs += ref.carbsPer100g * factor
            totalFat += ref.fatsPer100g * factor

            RecipeIngredientEntity(
                recipeId = id,
                ingredientId = ref.id,
                name = ref.name,
                quantity = use.qty,
                unit = resolvedUnit,
                isOptional = use.optional,
                category = ref.category
            )
        }

        // Automatically enrich nutritional tags based on computed per-serving values
        val safeServings = servings.coerceAtLeast(1)
        val calPerServing = totalCal / safeServings
        val protPerServing = totalProt / safeServings
        val computedTags = tags.toMutableSet()
        if (protPerServing >= 28.0) computedTags.add("muscle_gain")
        if (calPerServing in 1.0..460.0) computedTags.add("weight_loss")
        if ((prepMin + cookMin) <= 25) computedTags.add("quick")
        if (style == "HEALTHY") computedTags.add("healthy")
        if (style == "TRADITIONAL") computedTags.add("traditional")
        if (style == "MODERN") computedTags.add("modern")

        val entity = RecipeEntity(
            id = id,
            title = title,
            description = description,
            prepTimeMin = prepMin,
            cookTimeMin = cookMin,
            servings = servings,
            difficulty = difficulty,
            instructionsJoined = steps.joinToString(STEP_DELIMITER),
            tagsJoined = computedTags.joinToString(","),
            totalCalories = (totalCal * 10.0).roundToInt() / 10.0,
            totalProtein = (totalProt * 10.0).roundToInt() / 10.0,
            totalCarbs = (totalCarbs * 10.0).roundToInt() / 10.0,
            totalFat = (totalFat * 10.0).roundToInt() / 10.0,
            imageKey = imageKey,
            origin = origin,
            cuisineRegion = cuisineRegion,
            style = style,
            budgetLevel = budgetLevel,
            imageUrl = imageUrl
        )
        return BuiltRecipe(entity, ingredientEntities)
    }
}
