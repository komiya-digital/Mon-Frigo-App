package com.example.data.local.catalog

import com.example.data.local.IngredientEntity

/**
 * 85 additional West, Central, North & East African reference ingredients (ing-121..ing-205).
 * Values per 100g edible portion.
 * Primary sources: FAO/INFOODS West African Food Composition Table, SAFOODS, USDA FoodData Central.
 */
object CatalogIngredientsAfricanExtra {
    val all: List<IngredientEntity> = listOf(
        // === Tubercules, bananes & féculents africains (crus vs cuits) ===
        IngredientEntity("ing-121", "Taro (macabo) cru", "FECULENTS", "G", 112.0, 1.5, 26.5, 0.2, 21, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-122", "Taro (macabo) bouilli", "FECULENTS", "G", 142.0, 0.5, 34.6, 0.1, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-123", "Igname bouillie", "FECULENTS", "G", 116.0, 1.5, 27.5, 0.1, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-124", "Igname frite", "FECULENTS", "G", 252.0, 2.0, 35.0, 11.6, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-125", "Manioc bouilli", "FECULENTS", "G", 160.0, 1.4, 38.1, 0.3, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-126", "Banane plantain mûre bouillie", "FECULENTS", "G", 116.0, 0.8, 31.2, 0.2, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-127", "Alloco (plantain mûr frit)", "FECULENTS", "G", 248.0, 1.3, 38.0, 10.2, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-128", "Foutou banane (pâte)", "FECULENTS", "G", 138.0, 1.1, 33.4, 0.3, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-129", "Foutou igname (pâte)", "FECULENTS", "G", 132.0, 1.4, 31.2, 0.2, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-130", "Foufou de manioc cuit", "FECULENTS", "G", 158.0, 0.9, 38.2, 0.2, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-131", "Kabato / tô de maïs cuit", "FECULENTS", "G", 114.0, 2.5, 24.1, 0.9, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-132", "Fonio cuit à la vapeur", "FECULENTS", "G", 142.0, 2.8, 29.8, 0.7, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-133", "Mil (semoule) cuit", "FECULENTS", "G", 119.0, 3.5, 23.7, 1.0, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-134", "Sorgho en grains sec", "FECULENTS", "G", 329.0, 10.6, 72.1, 3.5, 365, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-135", "Sorgho cuit", "FECULENTS", "G", 123.0, 3.6, 26.8, 1.2, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-136", "Tapioca (perles de manioc)", "FECULENTS", "G", 358.0, 0.2, 88.7, 0.0, 365, "USDA", "DRY"),
        IngredientEntity("ing-137", "Farine de manioc", "FECULENTS", "G", 360.0, 1.5, 86.0, 0.4, 300, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-138", "Farine d'igname (elubo)", "FECULENTS", "G", 350.0, 3.8, 81.2, 0.4, 300, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-139", "Farine de mil", "FECULENTS", "G", 360.0, 10.8, 73.0, 4.0, 180, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-140", "Baguette blanche (pain local)", "FECULENTS", "G", 274.0, 9.0, 56.0, 1.3, 2, "CIQUAL", "PROCESSED"),
        IngredientEntity("ing-141", "Pain sénégalais / tapalapa", "FECULENTS", "G", 278.0, 9.5, 55.2, 1.8, 3, "FAO/INFOODS", "PROCESSED"),
        IngredientEntity("ing-142", "Haricots niébé secs", "FECULENTS", "G", 336.0, 23.5, 60.0, 1.3, 365, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-143", "Pois bambara (voandzou) secs", "FECULENTS", "G", 367.0, 18.8, 61.3, 6.2, 365, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-144", "Pois bambara cuits", "FECULENTS", "G", 132.0, 6.8, 22.1, 2.2, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-145", "Patate douce bouillie", "FECULENTS", "G", 76.0, 1.4, 17.7, 0.1, 4, "USDA", "COOKED"),
        IngredientEntity("ing-146", "Patate douce rôtie au four", "FECULENTS", "G", 90.0, 2.0, 20.7, 0.2, 4, "USDA", "COOKED"),
        IngredientEntity("ing-147", "Maïs grillé (épis)", "FECULENTS", "G", 111.0, 3.4, 21.0, 1.5, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-148", "Riz cassé cuit", "FECULENTS", "G", 130.0, 2.7, 28.2, 0.3, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-149", "Couscous de mil (thiéré) cuit", "FECULENTS", "G", 135.0, 3.8, 26.8, 1.4, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-150", "Frikeh (blé vert concassé)", "FECULENTS", "G", 342.0, 12.6, 65.8, 2.4, 365, "USDA", "DRY"),

        // === Viandes & abats africains ===
        IngredientEntity("ing-151", "Pintade crue", "VIANDES", "G", 110.0, 20.6, 0.0, 2.5, 3, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-152", "Pintade grillée / braisée", "VIANDES", "G", 158.0, 28.4, 0.0, 4.1, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-153", "Viande de chèvre crue", "VIANDES", "G", 109.0, 20.6, 0.0, 2.3, 3, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-154", "Viande de chèvre braisée", "VIANDES", "G", 143.0, 27.1, 0.0, 3.0, 4, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-155", "Mouton (gigot) cru", "VIANDES", "G", 190.0, 19.2, 0.0, 12.3, 3, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-156", "Escargots géants africains cuits", "VIANDES", "G", 90.0, 16.1, 2.0, 1.4, 3, "FAO/INFOODS", "COOKED"),
        IngredientEntity("ing-157", "Gésiers de poulet cuits", "VIANDES", "G", 154.0, 30.4, 0.0, 2.7, 3, "USDA", "COOKED"),
        IngredientEntity("ing-158", "Foie de bœuf cru", "VIANDES", "G", 135.0, 20.4, 3.9, 3.6, 2, "CIQUAL", "RAW"),
        IngredientEntity("ing-159", "Poulet braisé (avec peau)", "VIANDES", "G", 215.0, 26.8, 0.0, 11.4, 4, "CIQUAL", "COOKED"),
        IngredientEntity("ing-160", "Poulet rôti (sans peau)", "VIANDES", "G", 165.0, 31.0, 0.0, 3.6, 4, "USDA", "COOKED"),
        IngredientEntity("ing-161", "Tripes de bœuf cuites", "VIANDES", "G", 94.0, 11.7, 0.0, 4.1, 3, "CIQUAL", "COOKED"),
        IngredientEntity("ing-162", "Merguez grillée", "VIANDES", "G", 285.0, 17.5, 1.5, 23.0, 4, "CIQUAL", "COOKED"),

        // === Poissons & fruits de mer africains ===
        IngredientEntity("ing-163", "Silure (poisson-chat) cru", "POISSONS", "G", 95.0, 16.4, 0.0, 2.8, 2, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-164", "Silure fumé", "POISSONS", "G", 220.0, 36.2, 0.0, 7.8, 10, "FAO/INFOODS", "PROCESSED"),
        IngredientEntity("ing-165", "Sardine fraîche", "POISSONS", "G", 168.0, 20.9, 0.0, 9.2, 2, "CIQUAL", "RAW"),
        IngredientEntity("ing-166", "Sardine à l'huile (égouttée)", "POISSONS", "G", 208.0, 24.6, 0.0, 11.5, 365, "CIQUAL", "PROCESSED"),
        IngredientEntity("ing-167", "Hareng fumé", "POISSONS", "G", 217.0, 24.6, 0.0, 12.4, 14, "CIQUAL", "PROCESSED"),
        IngredientEntity("ing-168", "Dorade royale crue", "POISSONS", "G", 115.0, 20.5, 0.0, 3.5, 2, "CIQUAL", "RAW"),
        IngredientEntity("ing-169", "Bar / loup de mer cru", "POISSONS", "G", 97.0, 18.4, 0.0, 2.0, 2, "CIQUAL", "RAW"),
        IngredientEntity("ing-170", "Tilapia braisé / grillé", "POISSONS", "G", 128.0, 26.2, 0.0, 2.7, 3, "USDA", "COOKED"),
        IngredientEntity("ing-171", "Maquereau frais cru", "POISSONS", "G", 205.0, 18.6, 0.0, 13.9, 2, "CIQUAL", "RAW"),
        IngredientEntity("ing-172", "Crevettes grises cuites", "POISSONS", "G", 99.0, 22.8, 0.2, 0.9, 3, "CIQUAL", "COOKED"),
        IngredientEntity("ing-173", "Calamar / encornet cru", "POISSONS", "G", 92.0, 15.6, 3.1, 1.4, 2, "USDA", "RAW"),

        // === Feuilles, légumes & épices d'Afrique ===
        IngredientEntity("ing-174", "Gombo cuit (bouilli)", "LEGUMES", "G", 22.0, 1.9, 4.5, 0.2, 4, "USDA", "COOKED"),
        IngredientEntity("ing-175", "Feuilles d'amarante (épinard local)", "LEGUMES", "G", 23.0, 2.5, 4.0, 0.3, 4, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-176", "Feuilles de baobab fraîches", "LEGUMES", "G", 69.0, 3.8, 12.1, 0.6, 4, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-177", "Feuilles de patate douce", "LEGUMES", "G", 42.0, 2.5, 8.8, 0.5, 4, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-178", "Feuilles de moringa fraîches", "LEGUMES", "G", 64.0, 9.4, 8.3, 1.4, 4, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-179", "Feuilles de ndolé (vernonia)", "LEGUMES", "G", 46.0, 4.3, 7.2, 0.6, 4, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-180", "Fleurs d'hibiscus (bissap) sèches", "CONDIMENTS", "G", 37.0, 0.4, 7.4, 0.7, 365, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-181", "Citronnelle fraîche", "CONDIMENTS", "G", 99.0, 1.8, 25.3, 0.5, 14, "USDA", "RAW"),
        IngredientEntity("ing-182", "Gingembre moulu", "CONDIMENTS", "CUILLERE", 335.0, 9.0, 71.6, 4.2, 365, "USDA", "DRY"),
        IngredientEntity("ing-183", "Noix de muscade moulue", "CONDIMENTS", "CUILLERE", 525.0, 5.8, 49.3, 36.3, 365, "USDA", "DRY"),
        IngredientEntity("ing-184", "Clous de girofle", "CONDIMENTS", "CUILLERE", 274.0, 6.0, 65.5, 13.0, 365, "USDA", "DRY"),
        IngredientEntity("ing-185", "Cannelle moulue", "CONDIMENTS", "CUILLERE", 247.0, 4.0, 80.6, 1.2, 365, "USDA", "DRY"),
        IngredientEntity("ing-186", "Piment de Cayenne / poudre", "CONDIMENTS", "CUILLERE", 318.0, 12.0, 56.6, 17.3, 365, "USDA", "DRY"),
        IngredientEntity("ing-187", "Tamarin (pulpe)", "CONDIMENTS", "G", 239.0, 2.8, 62.5, 0.6, 180, "FAO/INFOODS", "PROCESSED"),
        IngredientEntity("ing-188", "Poudre de baobab (bouye)", "FRUITS", "G", 250.0, 2.2, 76.0, 0.4, 365, "FAO/INFOODS", "DRY"),
        IngredientEntity("ing-189", "Arachides grillées non salées", "CONDIMENTS", "G", 585.0, 23.7, 21.5, 49.7, 180, "FAO/INFOODS", "PROCESSED"),
        IngredientEntity("ing-190", "Huile d'arachide", "CONDIMENTS", "ML", 884.0, 0.0, 0.0, 100.0, 365, "CIQUAL", "PROCESSED"),
        IngredientEntity("ing-191", "Huile de coco vierge", "CONDIMENTS", "CUILLERE", 862.0, 0.0, 0.0, 100.0, 365, "USDA", "PROCESSED"),
        IngredientEntity("ing-192", "Beurre de cacao pur", "CONDIMENTS", "G", 884.0, 0.0, 0.0, 100.0, 365, "USDA", "PROCESSED"),

        // === Fruits tropicaux & nord-africains ===
        IngredientEntity("ing-193", "Papaye mûre", "FRUITS", "G", 43.0, 0.5, 10.8, 0.3, 5, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-194", "Goyave fraîche", "FRUITS", "PIECE", 68.0, 2.6, 14.3, 1.0, 5, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-195", "Corossol (pulpe)", "FRUITS", "G", 66.0, 1.0, 16.8, 0.3, 4, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-196", "Fruit de la passion", "FRUITS", "PIECE", 97.0, 2.2, 23.4, 0.7, 7, "USDA", "RAW"),
        IngredientEntity("ing-197", "Noix de coco fraîche (chair)", "FRUITS", "G", 354.0, 3.3, 15.2, 33.5, 14, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-198", "Eau de coco naturelle", "BOISSONS", "ML", 19.0, 0.7, 3.7, 0.2, 7, "USDA", "PROCESSED"),
        IngredientEntity("ing-199", "Jus de bissap maison peu sucré", "BOISSONS", "ML", 32.0, 0.1, 7.8, 0.0, 5, "FAO/INFOODS", "PROCESSED"),
        IngredientEntity("ing-200", "Jus de gingembre (gnamankoudji)", "BOISSONS", "ML", 42.0, 0.2, 10.1, 0.1, 5, "FAO/INFOODS", "PROCESSED"),
        IngredientEntity("ing-201", "Dattes séchées (Deglet Noor)", "FRUITS", "G", 282.0, 2.5, 75.0, 0.4, 180, "CIQUAL", "DRY"),
        IngredientEntity("ing-202", "Figues sèches", "FRUITS", "G", 249.0, 3.3, 63.9, 0.9, 180, "CIQUAL", "DRY"),
        IngredientEntity("ing-203", "Grenade (graines)", "FRUITS", "G", 83.0, 1.7, 18.7, 1.2, 14, "USDA", "RAW"),
        IngredientEntity("ing-204", "Canne à sucre (jus frais)", "BOISSONS", "ML", 72.0, 0.2, 17.5, 0.0, 2, "FAO/INFOODS", "RAW"),
        IngredientEntity("ing-205", "Safou (prune africaine) cuit", "FRUITS", "G", 216.0, 4.4, 9.6, 17.9, 5, "FAO/INFOODS", "COOKED")
    )
}
