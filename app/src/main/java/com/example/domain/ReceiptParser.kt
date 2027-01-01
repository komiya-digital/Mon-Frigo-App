package com.example.domain

import com.example.data.model.IngredientCategory
import com.example.data.model.IngredientEntityModel
import com.example.data.model.MeasurementUnit
import com.example.data.model.StorageLocation
import java.text.Normalizer
import java.util.UUID

data class ScannedReceiptItem(
    val id: String = UUID.randomUUID().toString(),
    val ingredientId: String? = null,
    val name: String,
    val quantity: Double,
    val unit: MeasurementUnit,
    val location: StorageLocation,
    val expirationDateEpochDay: Long,
    val category: IngredientCategory = IngredientCategory.AUTRES,
    val isSelected: Boolean = true,
    val matchedCatalogName: String? = null
)

/**
 * Parses raw OCR text from French & West African supermarket/market receipts
 * into structured stock items automatically routed to Frigo, Placards, or Congélateur.
 */
object ReceiptParser {

    private val noiseKeywords = listOf(
        "total", "sous-total", "sous total", "s/total", "tva", "ht", "ttc",
        "espece", "especes", "carte", "cb", "visa", "mastercard", "wave",
        "orange money", "mtn", "moov", "rendu", "monnaie", "remise", "promo",
        "reduction", "fidelite", "avoir", "ticket", "caisse", "caissier",
        "merci", "au revoir", "bienvenue", "tel", "fax", "siret", "rccm",
        "www", "http", "@", "facture", "recu", "date", "heure", "client",
        "avenue", "boulevard", "abidjan", "cocody", "marcory", "yopougon",
        "plateau", "carrefour", "prosuma", "sococe", "cash ivoire", "auchan",
        "leader price", "casino", "super u", "bon prix", "cap sud", "duplicata",
        "original", "articles", "nb art", "qte", "montant", "net a payer",
        "a payer", "paiement", "reference", "transaction", "solde", "ecart"
    )

    private val freezerKeywords = listOf(
        "surgel", "congel", "glace", "sorbet", "frozen", "freezer", "picard",
        "frites surg", "legumes surg", "poissons surg", "viande cong"
    )

    private val fridgeKeywords = listOf(
        "frais", "fraiche", "lait", "yaourt", "yogourt", "fromage", "beurre",
        "creme", "oeuf", "poulet", "dinde", "boeuf", "steak", "veau", "agneau",
        "porc", "jambon", "saucisse", "viande", "poisson", "tilapia", "capitaine",
        "saumon", "cabillaud", "thon frais", "crevette", "crabe", "moule",
        "maquereau", "attieke", "placali", "tofu", "salade", "laitue", "epinard",
        "tomate", "carotte", "courgette", "concombre", "poivron", "avocat",
        "brocoli", "haricot vert", "champignon", "gombo", "aubergine", "chou",
        "navet", "courge", "citron", "mangue", "ananas", "pomme", "banane",
        "coriandre", "persil", "piment", "gingembre", "feuilles"
    )

    private val pantryKeywords = listOf(
        "riz", "pate", "spaghetti", "penne", "macaroni", "semoule", "couscous",
        "quinoa", "fonio", "mil", "farine", "mais", "gari", "avoine", "lentille",
        "pois chiche", "haricot rouge", "haricot sec", "niebe", "conserve",
        "boite", "thon en boite", "sardine", "huile", "sauce", "soja", "coulis",
        "concentre", "moutarde", "miel", "sucre", "sel", "poivre", "epice",
        "curry", "cumin", "paprika", "curcuma", "bouillon", "cube", "maggi",
        "arachide", "egusi", "ogbono", "soumbala", "sesame", "coco", "pain",
        "wrap", "pita", "biscuit", "the", "cafe", "eau", "jus brique", "oignon",
        "ail", "pomme de terre", "patate douce", "igname", "manioc", "plantain",
        "brique", "uht"
    )

    /** Maps common French / Ivorian receipt abbreviations or synonyms to catalog IDs. */
    private val synonymToIngredientId: Map<String, String> = mapOf(
        "oeuf" to "ing-1",
        "oeufs" to "ing-1",
        "poulet" to "ing-2",
        "filet poulet" to "ing-2",
        "blanc poulet" to "ing-2",
        "escalope poulet" to "ing-2",
        "cuisse poulet" to "ing-77",
        "cuisses poulet" to "ing-77",
        "steak hache" to "ing-3",
        "viande hachee" to "ing-3",
        "saumon" to "ing-4",
        "thon boite" to "ing-5",
        "thon huile" to "ing-5",
        "thon naturel" to "ing-5",
        "thon" to "ing-5",
        "tofu" to "ing-6",
        "dinde" to "ing-7",
        "crevette" to "ing-8",
        "crevettes" to "ing-8",
        "lentilles corail" to "ing-9",
        "lentilles vertes" to "ing-75",
        "lentilles" to "ing-75",
        "spaghetti" to "ing-10",
        "pates" to "ing-10",
        "macaroni" to "ing-10",
        "penne" to "ing-10",
        "riz basmati" to "ing-11",
        "riz parfume" to "ing-66",
        "riz casse" to "ing-66",
        "riz" to "ing-11",
        "pommes de terre" to "ing-12",
        "pomme de terre" to "ing-12",
        "pdt" to "ing-12",
        "quinoa" to "ing-13",
        "avoine" to "ing-14",
        "flocons avoine" to "ing-14",
        "pain complet" to "ing-15",
        "pain" to "ing-15",
        "baguette" to "ing-15",
        "patate douce" to "ing-16",
        "wrap" to "ing-17",
        "tortilla" to "ing-17",
        "tomate" to "ing-20",
        "tomates" to "ing-20",
        "courgette" to "ing-21",
        "oignon" to "ing-22",
        "oignons" to "ing-22",
        "ail" to "ing-23",
        "carotte" to "ing-24",
        "carottes" to "ing-24",
        "brocoli" to "ing-25",
        "poivron rouge" to "ing-26",
        "poivron vert" to "ing-98",
        "poivron" to "ing-26",
        "epinard" to "ing-27",
        "epinards" to "ing-27",
        "champignon" to "ing-28",
        "champignons" to "ing-28",
        "avocat" to "ing-29",
        "concombre" to "ing-30",
        "haricot vert" to "ing-31",
        "haricots verts" to "ing-31",
        "banane plantain" to "ing-58",
        "plantain mur" to "ing-58",
        "plantain vert" to "ing-59",
        "plantain" to "ing-58",
        "alloco" to "ing-58",
        "banane" to "ing-35",
        "bananes" to "ing-35",
        "citron vert" to "ing-101",
        "citron" to "ing-36",
        "pomme" to "ing-37",
        "pommes" to "ing-37",
        "gruyere" to "ing-40",
        "emmental" to "ing-40",
        "mozzarella" to "ing-41",
        "fromage blanc" to "ing-42",
        "yaourt" to "ing-42",
        "yogourt" to "ing-42",
        "creme fraiche" to "ing-43",
        "parmesan" to "ing-44",
        "feta" to "ing-45",
        "lait" to "ing-46",
        "huile olive" to "ing-50",
        "huile palme" to "ing-105",
        "huile rouge" to "ing-105",
        "huile tournesol" to "ing-106",
        "huile vegetale" to "ing-106",
        "huile" to "ing-106",
        "sauce soja" to "ing-51",
        "coulis tomate" to "ing-52",
        "concentre tomate" to "ing-109",
        "pois chiches" to "ing-53",
        "lait de coco" to "ing-54",
        "lait coco" to "ing-54",
        "curry" to "ing-55",
        "miel" to "ing-56",
        "attieke" to "ing-57",
        "igname" to "ing-60",
        "manioc" to "ing-61",
        "placali" to "ing-62",
        "fonio" to "ing-63",
        "mil" to "ing-64",
        "farine mais" to "ing-65",
        "farine de mais" to "ing-65",
        "couscous" to "ing-67",
        "semoule" to "ing-67",
        "nouilles" to "ing-69",
        "pita" to "ing-70",
        "pain burger" to "ing-71",
        "niebe" to "ing-72",
        "haricot rouge" to "ing-73",
        "haricots rouges" to "ing-73",
        "mais" to "ing-74",
        "gari" to "ing-76",
        "boeuf" to "ing-78",
        "agneau" to "ing-79",
        "lapin" to "ing-80",
        "tilapia" to "ing-81",
        "capitaine" to "ing-81",
        "maquereau fume" to "ing-82",
        "maquereau" to "ing-82",
        "poisson fume" to "ing-82",
        "poisson seche" to "ing-83",
        "cabillaud" to "ing-85",
        "crabe" to "ing-86",
        "moule" to "ing-87",
        "moules" to "ing-87",
        "gombo" to "ing-88",
        "ndrowa" to "ing-89",
        "aubergine africaine" to "ing-89",
        "aubergine" to "ing-90",
        "chou" to "ing-91",
        "feuilles manioc" to "ing-92",
        "oseille" to "ing-93",
        "dah" to "ing-93",
        "piment" to "ing-94",
        "gingembre" to "ing-95",
        "courge" to "ing-96",
        "potiron" to "ing-96",
        "navet" to "ing-97",
        "salade" to "ing-99",
        "laitue" to "ing-99",
        "mangue" to "ing-100",
        "ananas" to "ing-102",
        "pate arachide" to "ing-103",
        "arachide" to "ing-103",
        "beurre cacahuete" to "ing-103",
        "graine palme" to "ing-104",
        "sauce graine" to "ing-104",
        "egusi" to "ing-107",
        "pistache africaine" to "ing-107",
        "sesame" to "ing-108",
        "moutarde" to "ing-110",
        "soumbala" to "ing-111",
        "cumin" to "ing-112",
        "paprika" to "ing-113",
        "curcuma" to "ing-114",
        "coriandre" to "ing-115",
        "persil" to "ing-116",
        "maggi" to "ing-117",
        "bouillon" to "ing-117",
        "cube" to "ing-117",
        "noix de coco" to "ing-118",
        "ogbono" to "ing-119",
        "beurre" to "ing-120",
        "karite" to "ing-120"
    )

    private val trailingPriceRegex = Regex(
        """(?:\s|^)(?:\d{1,3}(?:[\s.]\d{3})+|\d+(?:[.,]\d{1,2})?)\s*(?:fcfa|xof|cfa|eur|€|f)?\s*$""",
        RegexOption.IGNORE_CASE
    )
    private val leadingMultiplierRegex = Regex("""^(\d{1,2})\s*[xX*×]\s*(.+)$""")
    private val inlineMultiplierRegex = Regex("""\s+[xX*×]\s*(\d{1,2})(?:\s|$)""")
    private val qtyUnitRegex = Regex(
        """(\d+(?:[.,]\d+)?)\s*(kg|g|gr|l|cl|ml|pcs?|pce|boite|bouteille|sachet)\b""",
        RegexOption.IGNORE_CASE
    )
    private val pureNumberLineRegex = Regex("""^[\d\s.,:/€%+\-*=#]+(?:fcfa|xof|cfa|eur|f)?$""", RegexOption.IGNORE_CASE)

    fun parseReceiptText(
        rawText: String,
        catalog: List<IngredientEntityModel>,
        todayEpochDay: Long = DateUtils.todayEpochDay()
    ): List<ScannedReceiptItem> {
        val byId = catalog.associateBy { it.id }
        val normalizedCatalog = catalog.map { it to normalize(it.name) }
        val sortedSynonyms = synonymToIngredientId.entries.sortedByDescending { it.key.length }

        val results = mutableListOf<ScannedReceiptItem>()
        val seenKeys = mutableSetOf<String>()

        rawText.lines().forEach { originalLine ->
            val cleanedLine = originalLine.trim().replace(Regex("""\s+"""), " ")
            if (cleanedLine.length < 3) return@forEach
            if (pureNumberLineRegex.matches(cleanedLine)) return@forEach

            val normFull = normalize(cleanedLine)
            if (isNoiseLine(normFull)) return@forEach

            // Extract leading multiplier e.g. "2x Yaourt nature"
            var parsedQty = 1.0
            var working = cleanedLine
            leadingMultiplierRegex.find(working)?.let { m ->
                parsedQty = m.groupValues[1].toDoubleOrNull()?.coerceIn(1.0, 99.0) ?: 1.0
                working = m.groupValues[2].trim()
            }

            // Strip trailing price tokens twice (handles "1 500 FCFA" or unit + total price)
            repeat(2) {
                val stripped = working.replace(trailingPriceRegex, "").trim()
                if (stripped.length >= 3) working = stripped
            }

            // Extract inline multiplier e.g. "Lait 1L x2"
            inlineMultiplierRegex.find(working)?.let { m ->
                val mult = m.groupValues[1].toDoubleOrNull()?.coerceIn(1.0, 99.0) ?: 1.0
                parsedQty = if (parsedQty == 1.0) mult else parsedQty * mult
                working = working.removeRange(m.range).trim()
            }

            // Extract weight / volume / unit
            var parsedUnit: MeasurementUnit? = null
            var unitAmount: Double? = null
            qtyUnitRegex.find(working)?.let { m ->
                val rawNum = m.groupValues[1].replace(",", ".").toDoubleOrNull()
                val rawUnit = m.groupValues[2].lowercase()
                if (rawNum != null && rawNum > 0) {
                    when (rawUnit) {
                        "kg" -> {
                            unitAmount = rawNum * 1000.0
                            parsedUnit = MeasurementUnit.G
                        }
                        "g", "gr" -> {
                            unitAmount = rawNum
                            parsedUnit = MeasurementUnit.G
                        }
                        "l" -> {
                            unitAmount = rawNum * 1000.0
                            parsedUnit = MeasurementUnit.ML
                        }
                        "cl" -> {
                            unitAmount = rawNum * 10.0
                            parsedUnit = MeasurementUnit.ML
                        }
                        "ml" -> {
                            unitAmount = rawNum
                            parsedUnit = MeasurementUnit.ML
                        }
                        else -> {
                            unitAmount = rawNum
                            parsedUnit = MeasurementUnit.PIECE
                        }
                    }
                    working = (working.removeRange(m.range)).replace(Regex("""\s+"""), " ").trim()
                }
            }

            // Clean stray punctuation around product label
            working = working
                .replace(Regex("""^[^A-Za-zÀ-ÿ0-9]+|[^A-Za-zÀ-ÿ0-9)]+$"""), "")
                .replace(Regex("""\b\d{4,}\b"""), "") // barcode digits
                .replace(Regex("""\s+"""), " ")
                .trim()

            if (working.length < 3 || pureNumberLineRegex.matches(working)) return@forEach
            val normLabel = normalize(working)
            if (isNoiseLine(normLabel)) return@forEach

            // Match ingredient in catalog or synonym table
            val matchedIng = findBestIngredient(normLabel, byId, normalizedCatalog, sortedSynonyms)

            // Final quantity & unit
            val finalUnit = parsedUnit ?: matchedIng?.defaultUnit ?: MeasurementUnit.PIECE
            val finalQty = when {
                unitAmount != null -> (unitAmount!! * parsedQty).coerceIn(0.1, 50000.0)
                finalUnit == MeasurementUnit.G -> defaultGramsFor(matchedIng) * parsedQty
                finalUnit == MeasurementUnit.ML -> 500.0 * parsedQty
                else -> parsedQty.coerceIn(1.0, 99.0)
            }

            // Automatic StorageLocation classification
            val location = classifyLocation(normFull, matchedIng)
            val shelfLife = computeShelfLifeDays(location, matchedIng)
            val displayName = (matchedIng?.name ?: prettifyName(working)).take(60)
            val dedupeKey = "${displayName.lowercase()}_${location.name}"
            if (!seenKeys.add(dedupeKey)) {
                val idx = results.indexOfFirst { "${it.name.lowercase()}_${it.location.name}" == dedupeKey }
                if (idx >= 0) {
                    val prev = results[idx]
                    if (prev.unit == finalUnit) {
                        results[idx] = prev.copy(quantity = (prev.quantity + finalQty).coerceAtMost(50000.0))
                    }
                }
                return@forEach
            }

            results.add(
                ScannedReceiptItem(
                    ingredientId = matchedIng?.id,
                    name = displayName,
                    quantity = finalQty,
                    unit = finalUnit,
                    location = location,
                    expirationDateEpochDay = todayEpochDay + shelfLife,
                    category = matchedIng?.category ?: inferCategory(normFull),
                    isSelected = true,
                    matchedCatalogName = matchedIng?.name
                )
            )
        }

        return results.sortedBy { it.location.ordinal }
    }

    private fun isNoiseLine(norm: String): Boolean {
        if (norm.length < 3) return true
        // Lines that are mostly digits/symbols
        val letters = norm.count { it.isLetter() }
        if (letters < 2) return true
        return noiseKeywords.any { kw ->
            if (kw.contains(' ') || kw.length >= 4) {
                norm.contains(kw)
            } else {
                Regex("""\b${Regex.escape(kw)}\b""").containsMatchIn(norm)
            }
        }
    }

    private fun findBestIngredient(
        normLabel: String,
        byId: Map<String, IngredientEntityModel>,
        normalizedCatalog: List<Pair<IngredientEntityModel, String>>,
        sortedSynonyms: List<Map.Entry<String, String>>
    ): IngredientEntityModel? {
        // 1. Exact or substring match against full catalog names
        normalizedCatalog
            .filter { (_, normName) -> normName.length >= 4 && normLabel.contains(normName) }
            .maxByOrNull { (_, normName) -> normName.length }
            ?.let { return it.first }

        // 2. Longest keyword match from French / Ivorian synonym dictionary
        for ((syn, id) in sortedSynonyms) {
            val matched = if (syn.contains(' ') || syn.length >= 5) {
                normLabel.contains(syn)
            } else {
                Regex("""\b${Regex.escape(syn)}\b""").containsMatchIn(normLabel)
            }
            if (matched) {
                byId[id]?.let { return it }
            }
        }

        // 3. Fallback: catalog name contains label (e.g. "poulet" matches "Blanc de poulet")
        if (normLabel.length >= 4) {
            normalizedCatalog.firstOrNull { (_, normName) -> normName.contains(normLabel) }?.let {
                return it.first
            }
        }
        return null
    }

    private fun classifyLocation(normText: String, ing: IngredientEntityModel?): StorageLocation {
        // Frozen keywords ALWAYS win (e.g. "Poulet surgelé" -> Congélateur)
        if (freezerKeywords.any { normText.contains(it) }) {
            return StorageLocation.FREEZER
        }
        // Explicit dry / pantry overrides (e.g. "Thon en boîte", "Lait UHT", "Huile")
        if (normText.contains("conserve") || normText.contains("boite") || normText.contains("uht") || normText.contains("brique")) {
            return StorageLocation.PANTRY
        }
        // Explicit fresh keywords override default
        if (normText.contains("frais") || normText.contains("fraiche") || normText.contains("yaourt") || normText.contains("fromage") || normText.contains("attieke") || normText.contains("placali")) {
            return StorageLocation.FRIDGE
        }
        // Use matched catalog category default when available
        if (ing != null) {
            return when (ing.id) {
                "ing-5" -> StorageLocation.PANTRY // Thon en boîte
                "ing-46" -> if (normText.contains("frais")) StorageLocation.FRIDGE else StorageLocation.PANTRY
                "ing-57", "ing-62" -> StorageLocation.FRIDGE // Attiéké & Placali frais
                "ing-22", "ing-23", "ing-12", "ing-16", "ing-60", "ing-61", "ing-58", "ing-59" -> StorageLocation.PANTRY
                else -> ing.category.defaultLocation
            }
        }
        // Heuristic fallback for unknown grocery lines
        if (pantryKeywords.any { normText.contains(it) }) return StorageLocation.PANTRY
        if (fridgeKeywords.any { normText.contains(it) }) return StorageLocation.FRIDGE
        return StorageLocation.PANTRY
    }

    private fun computeShelfLifeDays(location: StorageLocation, ing: IngredientEntityModel?): Long {
        if (location == StorageLocation.FREEZER) return 90L
        if (ing != null) return ing.shelfLifeDaysDefault.toLong().coerceIn(2L, 365L)
        return when (location) {
            StorageLocation.FRIDGE -> 6L
            StorageLocation.PANTRY -> 180L
            StorageLocation.FREEZER -> 90L
        }
    }

    private fun defaultGramsFor(ing: IngredientEntityModel?): Double {
        return when (ing?.category) {
            IngredientCategory.FECULENTS -> 500.0
            IngredientCategory.VIANDES, IngredientCategory.POISSONS -> 350.0
            IngredientCategory.LEGUMES -> 300.0
            IngredientCategory.LAITIERS -> 250.0
            IngredientCategory.CONDIMENTS -> 150.0
            else -> 250.0
        }
    }

    private fun inferCategory(norm: String): IngredientCategory {
        return when {
            listOf("poulet", "boeuf", "dinde", "viande", "steak", "jambon", "agneau").any { norm.contains(it) } -> IngredientCategory.VIANDES
            listOf("poisson", "thon", "saumon", "crevette", "tilapia", "crabe", "maquereau").any { norm.contains(it) } -> IngredientCategory.POISSONS
            listOf("lait", "yaourt", "fromage", "beurre", "oeuf", "creme").any { norm.contains(it) } -> IngredientCategory.LAITIERS
            listOf("tomate", "carotte", "oignon", "salade", "courgette", "gombo", "epinard", "chou", "poivron").any { norm.contains(it) } -> IngredientCategory.LEGUMES
            listOf("banane", "pomme", "mangue", "ananas", "citron", "avocat", "orange").any { norm.contains(it) } -> IngredientCategory.FRUITS
            listOf("riz", "pate", "farine", "pain", "semoule", "igname", "manioc", "attieke", "plantain", "lentille", "haricot").any { norm.contains(it) } -> IngredientCategory.FECULENTS
            listOf("huile", "sauce", "epice", "bouillon", "sucre", "sel", "miel", "moutarde").any { norm.contains(it) } -> IngredientCategory.CONDIMENTS
            listOf("eau", "jus", "soda", "the", "cafe").any { norm.contains(it) } -> IngredientCategory.BOISSONS
            else -> IngredientCategory.AUTRES
        }
    }

    private fun prettifyName(raw: String): String {
        val lower = raw.lowercase().replace(Regex("""\s+"""), " ").trim()
        return lower.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }

    private fun normalize(input: String): String {
        return Normalizer.normalize(input, Normalizer.Form.NFD)
            .replace(Regex("""\p{InCombiningDiacriticalMarks}+"""), "")
            .lowercase()
            .replace(Regex("""[^a-z0-9\s]"""), " ")
            .replace(Regex("""\s+"""), " ")
            .trim()
    }
}
