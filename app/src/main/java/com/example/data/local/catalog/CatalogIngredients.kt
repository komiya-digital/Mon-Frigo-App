package com.example.data.local.catalog

import com.example.data.local.IngredientEntity

/**
 * Verifiable ingredient nutrition reference table (values per 100g edible portion).
 * Sources: CIQUAL (ANSES), USDA FoodData Central, and FAO/INFOODS West African Food Composition Table.
 * Existing IDs ing-1..ing-56 are preserved for full backward compatibility with saved user data.
 */
object CatalogIngredients {

    private val coreIngredients: List<IngredientEntity> = listOf(
        // === Existing core ingredients (ing-1..ing-56) ===
        IngredientEntity("ing-1", "Œuf", "LAITIERS", "PIECE", 143.0, 12.6, 0.7, 9.5, 21),
        IngredientEntity("ing-2", "Blanc de poulet", "VIANDES", "G", 120.0, 26.0, 0.0, 1.5, 4),
        IngredientEntity("ing-3", "Steak haché 5%", "VIANDES", "G", 130.0, 21.0, 0.0, 5.0, 3),
        IngredientEntity("ing-4", "Pavé de saumon", "POISSONS", "G", 208.0, 20.0, 0.0, 13.0, 3),
        IngredientEntity("ing-5", "Thon en boîte", "POISSONS", "G", 105.0, 24.0, 0.0, 1.0, 365),
        IngredientEntity("ing-6", "Tofu ferme", "AUTRES", "G", 85.0, 10.0, 1.5, 4.5, 14),
        IngredientEntity("ing-7", "Dinde escalope", "VIANDES", "G", 112.0, 24.5, 0.0, 1.2, 4),
        IngredientEntity("ing-8", "Crevettes décortiquées", "POISSONS", "G", 99.0, 24.0, 0.2, 0.3, 3),
        IngredientEntity("ing-9", "Lentilles corail", "FECULENTS", "G", 330.0, 24.0, 55.0, 1.1, 365),
        IngredientEntity("ing-10", "Pâtes complètes", "FECULENTS", "G", 350.0, 12.5, 71.0, 1.5, 365),
        IngredientEntity("ing-11", "Riz basmati", "FECULENTS", "G", 350.0, 8.5, 77.0, 1.0, 365),
        IngredientEntity("ing-12", "Pommes de terre", "FECULENTS", "G", 77.0, 2.0, 17.0, 0.1, 20),
        IngredientEntity("ing-13", "Quinoa", "FECULENTS", "G", 368.0, 14.1, 64.2, 6.1, 365),
        IngredientEntity("ing-14", "Flocons d'avoine", "FECULENTS", "G", 370.0, 13.5, 59.0, 7.0, 180),
        IngredientEntity("ing-15", "Pain complet", "FECULENTS", "G", 247.0, 10.0, 44.0, 3.2, 5),
        IngredientEntity("ing-16", "Patate douce", "FECULENTS", "G", 86.0, 1.6, 20.0, 0.1, 21),
        IngredientEntity("ing-17", "Wrap complet", "FECULENTS", "PIECE", 290.0, 9.0, 50.0, 5.5, 20),
        IngredientEntity("ing-20", "Tomate", "LEGUMES", "PIECE", 18.0, 0.9, 3.9, 0.2, 7),
        IngredientEntity("ing-21", "Courgette", "LEGUMES", "PIECE", 17.0, 1.2, 3.1, 0.3, 7),
        IngredientEntity("ing-22", "Oignon", "LEGUMES", "PIECE", 40.0, 1.1, 9.3, 0.1, 30),
        IngredientEntity("ing-23", "Ail", "LEGUMES", "PIECE", 149.0, 6.4, 33.1, 0.5, 60),
        IngredientEntity("ing-24", "Carotte", "LEGUMES", "PIECE", 41.0, 0.9, 9.6, 0.2, 14),
        IngredientEntity("ing-25", "Brocoli", "LEGUMES", "G", 34.0, 2.8, 6.6, 0.4, 6),
        IngredientEntity("ing-26", "Poivron rouge", "LEGUMES", "PIECE", 31.0, 1.0, 6.0, 0.3, 8),
        IngredientEntity("ing-27", "Épinards frais", "LEGUMES", "G", 23.0, 2.9, 3.6, 0.4, 4),
        IngredientEntity("ing-28", "Champignons", "LEGUMES", "G", 22.0, 3.1, 3.3, 0.3, 5),
        IngredientEntity("ing-29", "Avocat", "FRUITS", "PIECE", 160.0, 2.0, 8.5, 14.7, 5),
        IngredientEntity("ing-30", "Concombre", "LEGUMES", "PIECE", 15.0, 0.7, 3.6, 0.1, 7),
        IngredientEntity("ing-31", "Haricots verts", "LEGUMES", "G", 31.0, 1.8, 7.0, 0.1, 6),
        IngredientEntity("ing-35", "Banane", "FRUITS", "PIECE", 89.0, 1.1, 22.8, 0.3, 6),
        IngredientEntity("ing-36", "Citron", "FRUITS", "PIECE", 29.0, 1.1, 9.3, 0.3, 21),
        IngredientEntity("ing-37", "Pomme", "FRUITS", "PIECE", 52.0, 0.3, 13.8, 0.2, 20),
        IngredientEntity("ing-40", "Gruyère râpé", "LAITIERS", "G", 413.0, 27.0, 0.5, 34.0, 15),
        IngredientEntity("ing-41", "Mozzarella", "LAITIERS", "G", 280.0, 28.0, 2.2, 17.0, 10),
        IngredientEntity("ing-42", "Fromage blanc 0%", "LAITIERS", "G", 48.0, 8.0, 4.0, 0.1, 14),
        IngredientEntity("ing-43", "Crème fraîche légère", "LAITIERS", "ML", 160.0, 2.8, 4.2, 15.0, 12),
        IngredientEntity("ing-44", "Parmesan râpé", "LAITIERS", "G", 431.0, 38.0, 4.1, 29.0, 45),
        IngredientEntity("ing-45", "Feta", "LAITIERS", "G", 264.0, 14.0, 4.1, 21.0, 20),
        IngredientEntity("ing-46", "Lait demi-écrémé", "BOISSONS", "ML", 46.0, 3.2, 4.8, 1.6, 10),
        IngredientEntity("ing-50", "Huile d'olive", "CONDIMENTS", "ML", 884.0, 0.0, 0.0, 100.0, 365),
        IngredientEntity("ing-51", "Sauce soja", "CONDIMENTS", "ML", 53.0, 6.0, 4.9, 0.0, 365),
        IngredientEntity("ing-52", "Coulis de tomate", "CONDIMENTS", "G", 32.0, 1.4, 5.2, 0.3, 180),
        IngredientEntity("ing-53", "Pois chiches", "FECULENTS", "G", 120.0, 7.0, 18.0, 2.5, 365),
        IngredientEntity("ing-54", "Lait de coco", "CONDIMENTS", "ML", 180.0, 1.6, 3.5, 18.0, 180),
        IngredientEntity("ing-55", "Curry doux", "CONDIMENTS", "CUILLERE", 325.0, 12.7, 58.0, 14.0, 365),
        IngredientEntity("ing-56", "Miel", "CONDIMENTS", "CUILLERE", 304.0, 0.3, 82.4, 0.0, 365),

        // === Féculents africains & céréales (FAO / CIQUAL / USDA) ===
        IngredientEntity("ing-57", "Attiéké (semoule de manioc)", "FECULENTS", "G", 171.0, 0.9, 41.2, 0.2, 4),
        IngredientEntity("ing-58", "Banane plantain mûre", "FECULENTS", "PIECE", 122.0, 1.3, 31.9, 0.4, 7),
        IngredientEntity("ing-59", "Banane plantain verte", "FECULENTS", "PIECE", 116.0, 1.1, 30.2, 0.2, 10),
        IngredientEntity("ing-60", "Igname", "FECULENTS", "G", 118.0, 1.5, 27.9, 0.2, 30),
        IngredientEntity("ing-61", "Manioc frais", "FECULENTS", "G", 160.0, 1.4, 38.1, 0.3, 7),
        IngredientEntity("ing-62", "Placali (pâte de manioc)", "FECULENTS", "G", 155.0, 0.8, 37.0, 0.2, 5),
        IngredientEntity("ing-63", "Fonio sec", "FECULENTS", "G", 367.0, 7.2, 75.5, 1.8, 365),
        IngredientEntity("ing-64", "Semoule de mil", "FECULENTS", "G", 364.0, 11.0, 72.8, 4.2, 240),
        IngredientEntity("ing-65", "Farine de maïs", "FECULENTS", "G", 362.0, 8.1, 76.9, 3.6, 240),
        IngredientEntity("ing-66", "Riz cassé parfumé", "FECULENTS", "G", 358.0, 7.1, 79.0, 0.7, 365),
        IngredientEntity("ing-67", "Couscous (semoule blé)", "FECULENTS", "G", 376.0, 12.8, 77.4, 0.6, 365),
        IngredientEntity("ing-68", "Riz arborio", "FECULENTS", "G", 354.0, 6.8, 79.0, 0.6, 365),
        IngredientEntity("ing-69", "Nouilles de riz", "FECULENTS", "G", 364.0, 5.9, 80.2, 0.6, 365),
        IngredientEntity("ing-70", "Pain pita", "FECULENTS", "PIECE", 275.0, 9.1, 55.7, 1.2, 6),
        IngredientEntity("ing-71", "Pain burger complet", "FECULENTS", "PIECE", 265.0, 9.5, 49.0, 3.5, 5),
        IngredientEntity("ing-72", "Haricots niébé (cuits)", "FECULENTS", "G", 116.0, 7.7, 20.8, 0.5, 5),
        IngredientEntity("ing-73", "Haricots rouges (cuits)", "FECULENTS", "G", 127.0, 8.7, 22.8, 0.5, 5),
        IngredientEntity("ing-74", "Maïs en grains", "FECULENTS", "G", 86.0, 3.3, 19.0, 1.4, 180),
        IngredientEntity("ing-75", "Lentilles vertes sèches", "FECULENTS", "G", 352.0, 24.6, 63.4, 1.1, 365),
        IngredientEntity("ing-76", "Gari (semoule manioc sèche)", "FECULENTS", "G", 357.0, 1.3, 86.4, 0.5, 365),

        // === Viandes, poissons & protéines ouest-africaines ===
        IngredientEntity("ing-77", "Cuisse de poulet", "VIANDES", "G", 177.0, 24.2, 0.0, 8.4, 4),
        IngredientEntity("ing-78", "Bœuf à braiser", "VIANDES", "G", 187.0, 21.0, 0.0, 11.0, 3),
        IngredientEntity("ing-79", "Épaule d'agneau", "VIANDES", "G", 215.0, 18.5, 0.0, 15.5, 3),
        IngredientEntity("ing-80", "Lapin", "VIANDES", "G", 136.0, 20.1, 0.0, 5.6, 3),
        IngredientEntity("ing-81", "Tilapia (capitaine)", "POISSONS", "G", 96.0, 20.1, 0.0, 1.7, 3),
        IngredientEntity("ing-82", "Maquereau fumé", "POISSONS", "G", 242.0, 23.8, 0.0, 16.3, 7),
        IngredientEntity("ing-83", "Poisson séché", "POISSONS", "G", 290.0, 62.8, 0.0, 2.4, 180),
        IngredientEntity("ing-84", "Thon frais", "POISSONS", "G", 144.0, 23.3, 0.0, 4.9, 2),
        IngredientEntity("ing-85", "Cabillaud", "POISSONS", "G", 82.0, 17.8, 0.0, 0.7, 2),
        IngredientEntity("ing-86", "Crabe cuit", "POISSONS", "G", 97.0, 19.4, 0.0, 1.5, 2),
        IngredientEntity("ing-87", "Moules décortiquées", "POISSONS", "G", 86.0, 11.9, 3.7, 2.2, 2),

        // === Légumes africains & du marché ===
        IngredientEntity("ing-88", "Gombo frais", "LEGUMES", "G", 33.0, 1.9, 7.5, 0.2, 5),
        IngredientEntity("ing-89", "Aubergine africaine (ndrowa)", "LEGUMES", "G", 25.0, 1.0, 5.9, 0.2, 7),
        IngredientEntity("ing-90", "Aubergine violette", "LEGUMES", "PIECE", 25.0, 1.0, 5.9, 0.2, 7),
        IngredientEntity("ing-91", "Chou vert", "LEGUMES", "G", 25.0, 1.3, 5.8, 0.1, 14),
        IngredientEntity("ing-92", "Feuilles de manioc", "LEGUMES", "G", 45.0, 4.1, 7.5, 0.6, 3),
        IngredientEntity("ing-93", "Feuilles d'oseille (dah)", "LEGUMES", "G", 22.0, 2.0, 3.2, 0.7, 4),
        IngredientEntity("ing-94", "Piment fort (frais)", "LEGUMES", "PIECE", 40.0, 1.9, 8.8, 0.4, 14),
        IngredientEntity("ing-95", "Gingembre frais", "LEGUMES", "G", 80.0, 1.8, 17.8, 0.8, 21),
        IngredientEntity("ing-96", "Courge / potiron", "LEGUMES", "G", 26.0, 1.0, 6.5, 0.1, 20),
        IngredientEntity("ing-97", "Navet", "LEGUMES", "PIECE", 28.0, 0.9, 6.4, 0.1, 14),
        IngredientEntity("ing-98", "Poivron vert", "LEGUMES", "PIECE", 20.0, 0.9, 4.6, 0.2, 8),
        IngredientEntity("ing-99", "Laitue / salade", "LEGUMES", "G", 15.0, 1.4, 2.9, 0.2, 5),

        // === Fruits tropicaux & frais ===
        IngredientEntity("ing-100", "Mangue", "FRUITS", "PIECE", 60.0, 0.8, 15.0, 0.4, 6),
        IngredientEntity("ing-101", "Citron vert", "FRUITS", "PIECE", 30.0, 0.7, 10.5, 0.2, 14),
        IngredientEntity("ing-102", "Ananas", "FRUITS", "G", 50.0, 0.5, 13.1, 0.1, 5),

        // === Graines, huiles, épices & condiments ===
        IngredientEntity("ing-103", "Pâte d'arachide pure", "CONDIMENTS", "CUILLERE", 588.0, 25.8, 20.0, 50.0, 180),
        IngredientEntity("ing-104", "Graines de palme (sauce)", "CONDIMENTS", "G", 340.0, 2.0, 12.0, 32.0, 90),
        IngredientEntity("ing-105", "Huile de palme rouge", "CONDIMENTS", "CUILLERE", 884.0, 0.0, 0.0, 100.0, 365),
        IngredientEntity("ing-106", "Huile végétale (tournesol)", "CONDIMENTS", "ML", 884.0, 0.0, 0.0, 100.0, 365),
        IngredientEntity("ing-107", "Graines de courge (egusi)", "CONDIMENTS", "G", 559.0, 30.2, 10.7, 49.1, 180),
        IngredientEntity("ing-108", "Graines de sésame", "CONDIMENTS", "CUILLERE", 573.0, 17.7, 23.4, 49.7, 180),
        IngredientEntity("ing-109", "Concentré de tomate", "CONDIMENTS", "CUILLERE", 82.0, 4.3, 18.9, 0.5, 180),
        IngredientEntity("ing-110", "Moutarde", "CONDIMENTS", "CUILLERE", 66.0, 4.4, 5.3, 3.3, 180),
        IngredientEntity("ing-111", "Soumbala (néré fermenté)", "CONDIMENTS", "CUILLERE", 420.0, 35.0, 24.0, 21.0, 180),
        IngredientEntity("ing-112", "Cumin moulu", "CONDIMENTS", "CUILLERE", 375.0, 17.8, 44.2, 22.3, 365),
        IngredientEntity("ing-113", "Paprika", "CONDIMENTS", "CUILLERE", 282.0, 14.1, 53.9, 12.9, 365),
        IngredientEntity("ing-114", "Curcuma", "CONDIMENTS", "CUILLERE", 312.0, 9.7, 67.1, 3.3, 365),
        IngredientEntity("ing-115", "Coriandre fraîche", "CONDIMENTS", "G", 23.0, 2.1, 3.7, 0.5, 5),
        IngredientEntity("ing-116", "Persil frais", "CONDIMENTS", "G", 36.0, 3.0, 6.3, 0.8, 6),
        IngredientEntity("ing-117", "Bouillon légumes (cube)", "CONDIMENTS", "PIECE", 220.0, 8.0, 35.0, 5.0, 365),
        IngredientEntity("ing-118", "Noix de coco râpée", "CONDIMENTS", "G", 660.0, 6.9, 23.7, 64.5, 180),
        IngredientEntity("ing-119", "Graines d'ogbono (mangue sauvage)", "CONDIMENTS", "G", 697.0, 8.6, 15.0, 67.0, 180),
        IngredientEntity("ing-120", "Beurre de karité / beurre doux", "LAITIERS", "G", 717.0, 0.9, 0.1, 81.1, 30)
    )

    /**
     * Full offline reference table: 370 verified foods (110 core + 85 African + 175 world/cooked).
     * Sources: CIQUAL (ANSES), USDA FoodData Central, FAO/INFOODS West Africa, FCÉN.
     */
    val all: List<IngredientEntity> =
        coreIngredients + CatalogIngredientsAfricanExtra.all + CatalogIngredientsWorldExtra.all

    val byId: Map<String, IngredientEntity> = all.associateBy { it.id }

    /**
     * Standard edible gram-equivalent weight per unit (PIECE or CUILLERE) used to compute
     * verifiable recipe nutrition totals from ingredient quantities.
     */
    val pieceWeightGrams: Map<String, Double> = mapOf(
        "ing-1" to 55.0,    // 1 Œuf moyen
        "ing-17" to 60.0,   // 1 Wrap complet
        "ing-20" to 120.0,  // 1 Tomate moyenne
        "ing-21" to 200.0,  // 1 Courgette moyenne
        "ing-22" to 110.0,  // 1 Oignon moyen
        "ing-23" to 5.0,    // 1 Gousse d'ail
        "ing-24" to 80.0,   // 1 Carotte moyenne
        "ing-26" to 150.0,  // 1 Poivron rouge
        "ing-29" to 140.0,  // 1 Avocat (chair)
        "ing-30" to 220.0,  // 1 Concombre
        "ing-35" to 115.0,  // 1 Banane (chair)
        "ing-36" to 55.0,   // 1 Citron
        "ing-37" to 150.0,  // 1 Pomme
        "ing-58" to 180.0,  // 1 Banane plantain mûre (chair)
        "ing-59" to 170.0,  // 1 Banane plantain verte (chair)
        "ing-70" to 65.0,   // 1 Pain pita
        "ing-71" to 60.0,   // 1 Pain burger
        "ing-90" to 220.0,  // 1 Aubergine violette
        "ing-94" to 12.0,   // 1 Piment fort
        "ing-97" to 110.0,  // 1 Navet
        "ing-98" to 140.0,  // 1 Poivron vert
        "ing-100" to 210.0, // 1 Mangue (chair)
        "ing-101" to 45.0,  // 1 Citron vert
        "ing-117" to 10.0,  // 1 Cube bouillon
        "ing-194" to 90.0,  // 1 Goyave
        "ing-196" to 45.0,  // 1 Fruit de la passion
        "ing-240" to 9.0,   // 1 Galette de riz
        "ing-259" to 55.0,  // 1 Œuf dur
        "ing-260" to 55.0,  // 1 Œuf brouillé
        "ing-261" to 33.0,  // 1 Blanc d'œuf
        "ing-306" to 150.0, // 1 Poireau
        "ing-313" to 120.0, // 1 Endive
        "ing-318" to 150.0, // 1 Poivron jaune
        "ing-320" to 35.0,  // 1 Échalote
        "ing-321" to 110.0, // 1 Oignon rouge
        "ing-327" to 140.0, // 1 Orange
        "ing-328" to 70.0,  // 1 Clémentine
        "ing-329" to 230.0, // 1 Pamplemousse
        "ing-330" to 160.0, // 1 Poire
        "ing-331" to 75.0,  // 1 Kiwi
        "ing-338" to 130.0, // 1 Pêche
        "ing-339" to 45.0,  // 1 Abricot
        "ing-340" to 55.0   // 1 Prune
    )

    val spoonWeightGrams: Map<String, Double> = mapOf(
        "ing-55" to 6.0,    // Curry doux (1 c.à.s rase)
        "ing-56" to 20.0,   // Miel
        "ing-103" to 18.0,  // Pâte d'arachide
        "ing-105" to 13.5,  // Huile de palme rouge
        "ing-108" to 9.0,   // Graines de sésame
        "ing-109" to 16.0,  // Concentré de tomate
        "ing-110" to 15.0,  // Moutarde
        "ing-111" to 10.0,  // Soumbala
        "ing-112" to 6.0,   // Cumin
        "ing-113" to 6.0,   // Paprika
        "ing-114" to 6.0,   // Curcuma
        "ing-182" to 6.0,   // Gingembre moulu
        "ing-185" to 6.0,   // Cannelle moulue
        "ing-191" to 13.5,  // Huile de coco
        "ing-352" to 12.0,  // Graines de chia
        "ing-353" to 10.0,  // Graines de lin
        "ing-356" to 16.0,  // Purée d'amande
        "ing-357" to 15.0,  // Tahini
        "ing-359" to 13.5,  // Huile de sésame
        "ing-360" to 15.0,  // Vinaigre balsamique
        "ing-362" to 16.0,  // Pesto
        "ing-374" to 7.0,   // Cacao en poudre
        "ing-376" to 20.0,  // Sirop d'érable
        "ing-377" to 12.0   // Sucre roux
    )

    fun toGrams(ingredientId: String, quantity: Double, unit: String): Double {
        return when (unit) {
            "G" -> quantity
            "ML" -> quantity
            "PIECE" -> quantity * (pieceWeightGrams[ingredientId] ?: 100.0)
            "CUILLERE" -> quantity * (spoonWeightGrams[ingredientId] ?: 12.0)
            else -> quantity
        }
    }
}
