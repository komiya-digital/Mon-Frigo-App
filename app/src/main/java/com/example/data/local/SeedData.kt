package com.example.data.local

import com.example.domain.DateUtils

object SeedData {
    const val STEP_DELIMITER = "\n|||\n"

    val ingredients: List<IngredientEntity> = listOf(
        // Protéines
        IngredientEntity("ing-1", "Œuf", "LAITIERS", "PIECE", 143.0, 12.6, 0.7, 9.5, 21),
        IngredientEntity("ing-2", "Blanc de poulet", "VIANDES", "G", 120.0, 26.0, 0.0, 1.5, 4),
        IngredientEntity("ing-3", "Steak haché 5%", "VIANDES", "G", 130.0, 21.0, 0.0, 5.0, 3),
        IngredientEntity("ing-4", "Pavé de saumon", "POISSONS", "G", 208.0, 20.0, 0.0, 13.0, 3),
        IngredientEntity("ing-5", "Thon en boîte", "POISSONS", "G", 105.0, 24.0, 0.0, 1.0, 365),
        IngredientEntity("ing-6", "Tofu ferme", "AUTRES", "G", 85.0, 10.0, 1.5, 4.5, 14),
        IngredientEntity("ing-7", "Dinde escalope", "VIANDES", "G", 112.0, 24.5, 0.0, 1.2, 4),
        IngredientEntity("ing-8", "Crevettes décortiquées", "POISSONS", "G", 99.0, 24.0, 0.2, 0.3, 3),
        IngredientEntity("ing-9", "Lentilles corail", "FECULENTS", "G", 330.0, 24.0, 55.0, 1.1, 365),
        // Féculents
        IngredientEntity("ing-10", "Pâtes complètes", "FECULENTS", "G", 350.0, 12.5, 71.0, 1.5, 365),
        IngredientEntity("ing-11", "Riz basmati", "FECULENTS", "G", 350.0, 8.5, 77.0, 1.0, 365),
        IngredientEntity("ing-12", "Pommes de terre", "FECULENTS", "G", 77.0, 2.0, 17.0, 0.1, 20),
        IngredientEntity("ing-13", "Quinoa", "FECULENTS", "G", 368.0, 14.1, 64.2, 6.1, 365),
        IngredientEntity("ing-14", "Flocons d'avoine", "FECULENTS", "G", 370.0, 13.5, 59.0, 7.0, 180),
        IngredientEntity("ing-15", "Pain complet", "FECULENTS", "G", 247.0, 10.0, 44.0, 3.2, 5),
        IngredientEntity("ing-16", "Patate douce", "FECULENTS", "G", 86.0, 1.6, 20.0, 0.1, 21),
        IngredientEntity("ing-17", "Wrap complet", "FECULENTS", "PIECE", 290.0, 9.0, 50.0, 5.5, 20),
        IngredientEntity("ing-53", "Pois chiches", "FECULENTS", "G", 120.0, 7.0, 18.0, 2.5, 365),
        // Légumes
        IngredientEntity("ing-20", "Tomate", "LEGUMES", "PIECE", 18.0, 0.9, 3.9, 0.2, 7),
        IngredientEntity("ing-21", "Courgette", "LEGUMES", "PIECE", 17.0, 1.2, 3.1, 0.3, 7),
        IngredientEntity("ing-22", "Oignon", "LEGUMES", "PIECE", 40.0, 1.1, 9.3, 0.1, 30),
        IngredientEntity("ing-23", "Ail", "LEGUMES", "PIECE", 149.0, 6.4, 33.1, 0.5, 60),
        IngredientEntity("ing-24", "Carotte", "LEGUMES", "PIECE", 41.0, 0.9, 9.6, 0.2, 14),
        IngredientEntity("ing-25", "Brocoli", "LEGUMES", "G", 34.0, 2.8, 6.6, 0.4, 6),
        IngredientEntity("ing-26", "Poivron rouge", "LEGUMES", "PIECE", 31.0, 1.0, 6.0, 0.3, 8),
        IngredientEntity("ing-27", "Épinards frais", "LEGUMES", "G", 23.0, 2.9, 3.6, 0.4, 4),
        IngredientEntity("ing-28", "Champignons", "LEGUMES", "G", 22.0, 3.1, 3.3, 0.3, 5),
        IngredientEntity("ing-30", "Concombre", "LEGUMES", "PIECE", 15.0, 0.7, 3.6, 0.1, 7),
        IngredientEntity("ing-31", "Haricots verts", "LEGUMES", "G", 31.0, 1.8, 7.0, 0.1, 6),
        // Fruits
        IngredientEntity("ing-29", "Avocat", "FRUITS", "PIECE", 160.0, 2.0, 8.5, 14.7, 5),
        IngredientEntity("ing-35", "Banane", "FRUITS", "PIECE", 89.0, 1.1, 22.8, 0.3, 6),
        IngredientEntity("ing-36", "Citron", "FRUITS", "PIECE", 29.0, 1.1, 9.3, 0.3, 21),
        IngredientEntity("ing-37", "Pomme", "FRUITS", "PIECE", 52.0, 0.3, 13.8, 0.2, 20),
        // Laitiers
        IngredientEntity("ing-40", "Gruyère râpé", "LAITIERS", "G", 413.0, 27.0, 0.5, 34.0, 15),
        IngredientEntity("ing-41", "Mozzarella", "LAITIERS", "G", 280.0, 28.0, 2.2, 17.0, 10),
        IngredientEntity("ing-42", "Fromage blanc 0%", "LAITIERS", "G", 48.0, 8.0, 4.0, 0.1, 14),
        IngredientEntity("ing-43", "Crème fraîche légère", "LAITIERS", "ML", 160.0, 2.8, 4.2, 15.0, 12),
        IngredientEntity("ing-44", "Parmesan râpé", "LAITIERS", "G", 431.0, 38.0, 4.1, 29.0, 45),
        IngredientEntity("ing-45", "Feta", "LAITIERS", "G", 264.0, 14.0, 4.1, 21.0, 20),
        IngredientEntity("ing-46", "Lait demi-écrémé", "BOISSONS", "ML", 46.0, 3.2, 4.8, 1.6, 10),
        // Condiments & Sauces
        IngredientEntity("ing-50", "Huile d'olive", "CONDIMENTS", "ML", 884.0, 0.0, 0.0, 100.0, 365),
        IngredientEntity("ing-51", "Sauce soja", "CONDIMENTS", "ML", 53.0, 6.0, 4.9, 0.0, 365),
        IngredientEntity("ing-52", "Coulis de tomate", "CONDIMENTS", "G", 32.0, 1.4, 5.2, 0.3, 180),
        IngredientEntity("ing-54", "Lait de coco", "CONDIMENTS", "ML", 180.0, 1.6, 3.5, 18.0, 180),
        IngredientEntity("ing-55", "Curry doux", "CONDIMENTS", "CUILLERE", 325.0, 12.7, 58.0, 14.0, 365),
        IngredientEntity("ing-56", "Miel", "CONDIMENTS", "CUILLERE", 304.0, 0.3, 82.4, 0.0, 365)
    )

    private fun recipe(
        id: String,
        title: String,
        description: String,
        prepMin: Int,
        cookMin: Int,
        servings: Int,
        difficulty: String,
        instructions: List<String>,
        tags: List<String>,
        cal: Double,
        protein: Double,
        carbs: Double,
        fat: Double,
        imageKey: String
    ) = RecipeEntity(
        id = id,
        title = title,
        description = description,
        prepTimeMin = prepMin,
        cookTimeMin = cookMin,
        servings = servings,
        difficulty = difficulty,
        instructionsJoined = instructions.joinToString(STEP_DELIMITER),
        tagsJoined = tags.joinToString(","),
        totalCalories = cal,
        totalProtein = protein,
        totalCarbs = carbs,
        totalFat = fat,
        imageKey = imageKey
    )

    val recipes: List<RecipeEntity> = listOf(
        recipe(
            "rec-1",
            "Omelette aux champignons et épinards",
            "Ultra-rapide et riche en protéines, parfaite le soir ou après le sport.",
            5, 8, 1, "EASY",
            listOf(
                "Battre 3 œufs dans un bol avec une pincée de sel et de poivre.",
                "Faire sauter les champignons émincés 3 min à la poêle avec un filet d'huile d'olive.",
                "Ajouter les épinards frais et laisser tomber 1 min à feu moyen.",
                "Verser les œufs battus et ramener doucement les bords vers le centre.",
                "Plier l'omelette dès qu'elle est baveuse et servir aussitôt."
            ),
            listOf("quick", "muscle_gain", "weight_loss", "vegetarian"),
            310.0, 25.5, 4.2, 21.0, "omelette"
        ),
        recipe(
            "rec-2",
            "Bowl de Poulet Rôti, Brocoli & Riz",
            "Le grand classique équilibré : protéines maigres et glucides lents.",
            10, 15, 1, "EASY",
            listOf(
                "Rincer et cuire le riz basmati dans l'eau bouillante salée pendant 11 min.",
                "Couper le blanc de poulet en dés et le dorer 7 min à la poêle avec l'ail émincé.",
                "Cuire les fleurettes de brocoli 5 min à la vapeur ou à l'eau pour garder le croquant.",
                "Assembler dans un bol : riz chaud, poulet doré et brocolis.",
                "Arroser d'un filet de sauce soja et parsemer de sésame ou poivre."
            ),
            listOf("muscle_gain", "balanced"),
            495.0, 42.0, 62.0, 7.5, "bowl"
        ),
        recipe(
            "rec-3",
            "Poêlée Méditerranéenne Courgettes & Feta",
            "Plat végétarien ensoleillé, très rassasiant et léger en calories.",
            10, 15, 2, "EASY",
            listOf(
                "Découper les courgettes en demi-rondelles et les tomates en dés.",
                "Faire revenir l'oignon émincé 3 min dans un filet d'huile d'olive.",
                "Ajouter courgettes, ail et tomates puis mijoter 12 min à couvert.",
                "Émietter la feta sur la poêlée 2 min avant la fin de cuisson.",
                "Servir chaud avec des herbes de Provence."
            ),
            listOf("weight_loss", "quick", "vegetarian"),
            480.0, 19.0, 24.0, 32.0, "mediterranean"
        ),
        recipe(
            "rec-4",
            "Pavé de Saumon et Courgettes Fondantes",
            "Riche en oméga-3 et protéines nobles pour un dîner savoureux.",
            10, 18, 1, "EASY",
            listOf(
                "Tailler les courgettes en petits dés et émincer l'oignon.",
                "Faire fondre l'oignon et les courgettes 10 min avec un filet d'huile.",
                "Incorporer une touche de crème fraîche légère, saler et poivrer.",
                "Saisir le pavé de saumon côté peau 4 min, retourner et cuire 3 min.",
                "Dresser le saumon croustillant sur les légumes fondants."
            ),
            listOf("muscle_gain", "low_carb"),
            460.0, 36.0, 8.5, 31.0, "mediterranean"
        ),
        recipe(
            "rec-5",
            "Pâtes au Thon & Coulis de Tomate",
            "Le repas anti-gaspi express du placard, économique et protéiné.",
            5, 12, 1, "EASY",
            listOf(
                "Cuire les pâtes complètes al dente dans une casserole d'eau bouillante salée.",
                "Faire chauffer le coulis de tomate à la poêle avec l'ail émincé.",
                "Émietter le thon égoutté dans la sauce tomate frémissante.",
                "Égoutter les pâtes et les mélanger directement dans la sauce.",
                "Parsemer de parmesan râpé avant de déguster."
            ),
            listOf("quick", "muscle_gain", "balanced"),
            480.0, 38.0, 65.0, 6.5, "bowl"
        ),
        recipe(
            "rec-6",
            "Salade Quinoa, Avocat & Pois Chiches",
            "Fraîcheur, fibres et satiété sans cuisson supplémentaire.",
            10, 0, 1, "EASY",
            listOf(
                "Rincer et égoutter soigneusement les pois chiches.",
                "Couper l'avocat et la tomate en dés réguliers.",
                "Mélanger le quinoa cuit refroidi avec pois chiches, tomate et avocat.",
                "Assaisonner d'huile d'olive, jus de citron, sel et poivre.",
                "Servir bien frais."
            ),
            listOf("weight_loss", "quick", "vegetarian"),
            430.0, 15.0, 52.0, 18.0, "bowl"
        ),
        recipe(
            "rec-7",
            "Dahl de Lentilles Corail au Curry & Coco",
            "Comfort food végétarien crémeux, riche en protéines végétales.",
            8, 18, 2, "EASY",
            listOf(
                "Émincer l'oignon et l'ail, faire revenir 3 min avec le curry doux.",
                "Ajouter les lentilles corail rincées et le coulis de tomate.",
                "Verser 350 ml d'eau et le lait de coco, couvrir.",
                "Laisser mijoter 15 min à feu doux en remuant de temps en temps.",
                "Rectifier l'assaisonnement et servir chaud avec du citron."
            ),
            listOf("vegetarian", "balanced", "weight_loss"),
            780.0, 36.0, 102.0, 24.0, "mediterranean"
        ),
        recipe(
            "rec-8",
            "Wok de Tofu Croustillant & Brocoli",
            "Sauté asiatique léger prêt en un quart d'heure.",
            7, 10, 1, "EASY",
            listOf(
                "Presser et couper le tofu ferme en cubes réguliers.",
                "Saisir le tofu à feu vif 5 min dans un filet d'huile jusqu'à ce qu'il dore.",
                "Ajouter le brocoli et les poivrons en lanières, sauter 4 min.",
                "Déglacer à la sauce soja et ajouter l'ail haché.",
                "Servir aussitôt bien chaud."
            ),
            listOf("quick", "weight_loss", "vegetarian"),
            340.0, 22.0, 24.0, 16.0, "bowl"
        ),
        recipe(
            "rec-9",
            "Tartine Avocat, Œuf Mollet & Tomate",
            "Assiette complète express pour un déjeuner équilibré.",
            5, 6, 1, "EASY",
            listOf(
                "Plonger l'œuf 6 min dans l'eau frémissante puis rafraîchir à l'eau froide.",
                "Toaster les tranches de pain complet.",
                "Écraser l'avocat avec quelques gouttes de citron, sel et poivre.",
                "Étaler sur le pain, ajouter les rondelles de tomate et l'œuf écalé.",
                "Terminer par un tour de moulin à poivre."
            ),
            listOf("quick", "weight_loss", "vegetarian"),
            395.0, 16.0, 36.0, 21.0, "omelette"
        ),
        recipe(
            "rec-10",
            "Bolognaise Express au Steak 5%",
            "Version légère et ultra-protéinée du grand classique italien.",
            5, 15, 2, "EASY",
            listOf(
                "Lancer la cuisson des pâtes complètes dans l'eau bouillante salée.",
                "Faire revenir l'oignon et l'ail hachés 2 min à la poêle.",
                "Ajouter le steak haché 5% et saisir en émiettant 4 min.",
                "Verser le coulis de tomate et laisser réduire 8 min à feu doux.",
                "Mélanger aux pâtes égouttées et servir avec un voile de parmesan."
            ),
            listOf("muscle_gain", "balanced"),
            920.0, 68.0, 118.0, 18.0, "bowl"
        ),
        recipe(
            "rec-11",
            "Wrap Poulet, Avocat & Crudités",
            "Idéal à emporter ou à préparer en 10 minutes top chrono.",
            8, 6, 1, "EASY",
            listOf(
                "Émincer le blanc de poulet et le griller 5 min à la poêle avec sel et curry.",
                "Couper le concombre, la tomate et l'avocat en lamelles.",
                "Tartiner le wrap complet de fromage blanc 0% assaisonné.",
                "Garnir de poulet tiède et de crudités fraîches.",
                "Rouler fermement le wrap et couper en deux en biais."
            ),
            listOf("quick", "muscle_gain", "balanced"),
            490.0, 41.0, 42.0, 16.5, "bowl"
        ),
        recipe(
            "rec-12",
            "Poêlée Crevettes, Ail & Haricots Verts",
            "Plat iodé ultra-léger et riche en protéines maigres.",
            5, 9, 1, "EASY",
            listOf(
                "Blanchir les haricots verts 5 min dans l'eau bouillante puis égoutter.",
                "Saisir les crevettes à la poêle avec l'ail émincé et l'huile d'olive.",
                "Ajouter les haricots verts et faire sauter 3 min à feu vif.",
                "Arroser de jus de citron et de sauce soja en fin de cuisson.",
                "Servir immédiatement."
            ),
            listOf("quick", "weight_loss", "muscle_gain"),
            265.0, 34.0, 12.0, 8.5, "mediterranean"
        ),
        recipe(
            "rec-13",
            "Escalope de Dinde & Patates Douces Rôties",
            "Repas sportif complet aux glucides complexes et peu gras.",
            10, 20, 1, "EASY",
            listOf(
                "Couper la patate douce en dés et mélanger avec un filet d'huile d'olive.",
                "Rôtir 20 min au four à 200°C (ou 12 min à la poêle couverte).",
                "Saisir l'escalope de dinde 3 min par face avec sel et épices.",
                "Cuire quelques carottes en bâtonnets pour accompagner.",
                "Dresser l'assiette chaude et savourer."
            ),
            listOf("muscle_gain", "balanced"),
            470.0, 44.0, 52.0, 8.0, "bowl"
        ),
        recipe(
            "rec-14",
            "Frittata Légère Pommes de Terre & Épinards",
            "Anti-gaspi parfait pour utiliser légumes et œufs avant péremption.",
            8, 14, 2, "MEDIUM",
            listOf(
                "Couper les pommes de terre en fines tranches et précuire 8 min à la poêle.",
                "Ajouter les épinards et l'oignon émincé pendant 2 min.",
                "Verser les œufs battus avec le gruyère râpé sur les légumes.",
                "Couvrir et laisser prendre 6 min à feu doux.",
                "Servir tiède coupé en parts."
            ),
            listOf("vegetarian", "balanced"),
            660.0, 38.0, 48.0, 34.0, "omelette"
        ),
        recipe(
            "rec-15",
            "Salade Grecque Protéinée Thon & Feta",
            "Zéro cuisson, fraîche et croquante pour les midis pressés.",
            8, 0, 1, "EASY",
            listOf(
                "Couper le concombre, la tomate et le poivron en dés.",
                "Ajouter le thon égoutté et la feta émiettée.",
                "Parsemer de quelques rondelles d'oignon finement émincé.",
                "Assaisonner d'huile d'olive, citron et poivre.",
                "Déguster immédiatement."
            ),
            listOf("quick", "weight_loss", "muscle_gain"),
            345.0, 36.0, 12.0, 16.5, "mediterranean"
        ),
        recipe(
            "rec-16",
            "Bol d'Avoine Salé aux Œufs & Champignons",
            "Original, ultra-satiétant et riche en fibres solubles.",
            5, 10, 1, "EASY",
            listOf(
                "Faire cuire les flocons d'avoine 5 min dans le lait demi-écrémé ou l'eau.",
                "Pendant ce temps, poêler les champignons et épinards 4 min.",
                "Ajouter une pincée de parmesan dans l'avoine crémeuse.",
                "Déposer un œuf au plat sur le bol chaud.",
                "Compléter avec les légumes sautés et poivrer."
            ),
            listOf("quick", "vegetarian", "balanced"),
            415.0, 22.0, 44.0, 16.0, "omelette"
        ),
        recipe(
            "rec-17",
            "Poulet Crémeux aux Champignons & Riz",
            "Plat réconfortant allégé à la crème fraîche légère.",
            8, 16, 2, "EASY",
            listOf(
                "Lancer la cuisson du riz basmati.",
                "Faire dorer le poulet coupé en morceaux 6 min à la poêle.",
                "Ajouter les champignons émincés et l'oignon, cuire 5 min.",
                "Verser la crème fraîche légère et mijoter 3 min.",
                "Servir nappé de sauce sur le riz chaud."
            ),
            listOf("muscle_gain", "balanced"),
            890.0, 74.0, 96.0, 22.0, "bowl"
        ),
        recipe(
            "rec-18",
            "Bowl Fromage Blanc, Banane & Avoine",
            "Collation ou déjeuner sucré express hyper protéiné.",
            4, 0, 1, "EASY",
            listOf(
                "Déposer le fromage blanc 0% bien frais dans un bol.",
                "Couper la banane et la pomme en tranches fines.",
                "Ajouter les flocons d'avoine pour le croquant.",
                "Terminer par un filet de miel.",
                "Déguster tout de suite."
            ),
            listOf("quick", "vegetarian", "weight_loss", "balanced"),
            365.0, 23.0, 62.0, 3.0, "omelette"
        )
    )

    private fun ri(
        recipeId: String,
        ingredientId: String,
        name: String,
        qty: Double,
        unit: String,
        optional: Boolean,
        category: String
    ) = RecipeIngredientEntity(
        recipeId = recipeId,
        ingredientId = ingredientId,
        name = name,
        quantity = qty,
        unit = unit,
        isOptional = optional,
        category = category
    )

    val recipeIngredients: List<RecipeIngredientEntity> = listOf(
        // rec-1 Omelette
        ri("rec-1", "ing-1", "Œuf", 3.0, "PIECE", false, "LAITIERS"),
        ri("rec-1", "ing-28", "Champignons", 100.0, "G", false, "LEGUMES"),
        ri("rec-1", "ing-27", "Épinards frais", 50.0, "G", false, "LEGUMES"),
        ri("rec-1", "ing-50", "Huile d'olive", 10.0, "ML", true, "CONDIMENTS"),
        // rec-2 Bowl poulet
        ri("rec-2", "ing-2", "Blanc de poulet", 160.0, "G", false, "VIANDES"),
        ri("rec-2", "ing-11", "Riz basmati", 75.0, "G", false, "FECULENTS"),
        ri("rec-2", "ing-25", "Brocoli", 150.0, "G", false, "LEGUMES"),
        ri("rec-2", "ing-23", "Ail", 1.0, "PIECE", true, "LEGUMES"),
        ri("rec-2", "ing-51", "Sauce soja", 15.0, "ML", true, "CONDIMENTS"),
        // rec-3 Poêlée méditerranéenne
        ri("rec-3", "ing-21", "Courgette", 2.0, "PIECE", false, "LEGUMES"),
        ri("rec-3", "ing-20", "Tomate", 2.0, "PIECE", false, "LEGUMES"),
        ri("rec-3", "ing-45", "Feta", 80.0, "G", false, "LAITIERS"),
        ri("rec-3", "ing-22", "Oignon", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-3", "ing-50", "Huile d'olive", 10.0, "ML", true, "CONDIMENTS"),
        // rec-4 Saumon courgettes
        ri("rec-4", "ing-4", "Pavé de saumon", 150.0, "G", false, "POISSONS"),
        ri("rec-4", "ing-21", "Courgette", 2.0, "PIECE", false, "LEGUMES"),
        ri("rec-4", "ing-43", "Crème fraîche légère", 30.0, "ML", true, "LAITIERS"),
        ri("rec-4", "ing-22", "Oignon", 1.0, "PIECE", true, "LEGUMES"),
        // rec-5 Pâtes au thon
        ri("rec-5", "ing-10", "Pâtes complètes", 80.0, "G", false, "FECULENTS"),
        ri("rec-5", "ing-5", "Thon en boîte", 130.0, "G", false, "POISSONS"),
        ri("rec-5", "ing-52", "Coulis de tomate", 150.0, "G", false, "CONDIMENTS"),
        ri("rec-5", "ing-44", "Parmesan râpé", 15.0, "G", true, "LAITIERS"),
        // rec-6 Salade quinoa
        ri("rec-6", "ing-13", "Quinoa", 60.0, "G", false, "FECULENTS"),
        ri("rec-6", "ing-53", "Pois chiches", 120.0, "G", false, "FECULENTS"),
        ri("rec-6", "ing-29", "Avocat", 1.0, "PIECE", false, "FRUITS"),
        ri("rec-6", "ing-20", "Tomate", 1.0, "PIECE", false, "LEGUMES"),
        // rec-7 Dahl lentilles
        ri("rec-7", "ing-9", "Lentilles corail", 180.0, "G", false, "FECULENTS"),
        ri("rec-7", "ing-54", "Lait de coco", 200.0, "ML", false, "CONDIMENTS"),
        ri("rec-7", "ing-52", "Coulis de tomate", 200.0, "G", false, "CONDIMENTS"),
        ri("rec-7", "ing-22", "Oignon", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-7", "ing-55", "Curry doux", 1.0, "CUILLERE", true, "CONDIMENTS"),
        // rec-8 Wok tofu
        ri("rec-8", "ing-6", "Tofu ferme", 180.0, "G", false, "AUTRES"),
        ri("rec-8", "ing-25", "Brocoli", 150.0, "G", false, "LEGUMES"),
        ri("rec-8", "ing-26", "Poivron rouge", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-8", "ing-51", "Sauce soja", 20.0, "ML", false, "CONDIMENTS"),
        // rec-9 Tartine avocat œuf
        ri("rec-9", "ing-15", "Pain complet", 80.0, "G", false, "FECULENTS"),
        ri("rec-9", "ing-29", "Avocat", 1.0, "PIECE", false, "FRUITS"),
        ri("rec-9", "ing-1", "Œuf", 1.0, "PIECE", false, "LAITIERS"),
        ri("rec-9", "ing-20", "Tomate", 1.0, "PIECE", true, "LEGUMES"),
        // rec-10 Bolognaise
        ri("rec-10", "ing-10", "Pâtes complètes", 160.0, "G", false, "FECULENTS"),
        ri("rec-10", "ing-3", "Steak haché 5%", 250.0, "G", false, "VIANDES"),
        ri("rec-10", "ing-52", "Coulis de tomate", 250.0, "G", false, "CONDIMENTS"),
        ri("rec-10", "ing-22", "Oignon", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-10", "ing-44", "Parmesan râpé", 20.0, "G", true, "LAITIERS"),
        // rec-11 Wrap poulet
        ri("rec-11", "ing-17", "Wrap complet", 1.0, "PIECE", false, "FECULENTS"),
        ri("rec-11", "ing-2", "Blanc de poulet", 120.0, "G", false, "VIANDES"),
        ri("rec-11", "ing-29", "Avocat", 1.0, "PIECE", false, "FRUITS"),
        ri("rec-11", "ing-30", "Concombre", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-11", "ing-42", "Fromage blanc 0%", 40.0, "G", true, "LAITIERS"),
        // rec-12 Crevettes haricots
        ri("rec-12", "ing-8", "Crevettes décortiquées", 160.0, "G", false, "POISSONS"),
        ri("rec-12", "ing-31", "Haricots verts", 180.0, "G", false, "LEGUMES"),
        ri("rec-12", "ing-23", "Ail", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-12", "ing-36", "Citron", 1.0, "PIECE", true, "FRUITS"),
        // rec-13 Dinde patate douce
        ri("rec-13", "ing-7", "Dinde escalope", 160.0, "G", false, "VIANDES"),
        ri("rec-13", "ing-16", "Patate douce", 200.0, "G", false, "FECULENTS"),
        ri("rec-13", "ing-24", "Carotte", 2.0, "PIECE", false, "LEGUMES"),
        ri("rec-13", "ing-50", "Huile d'olive", 10.0, "ML", true, "CONDIMENTS"),
        // rec-14 Frittata
        ri("rec-14", "ing-1", "Œuf", 4.0, "PIECE", false, "LAITIERS"),
        ri("rec-14", "ing-12", "Pommes de terre", 250.0, "G", false, "FECULENTS"),
        ri("rec-14", "ing-27", "Épinards frais", 100.0, "G", false, "LEGUMES"),
        ri("rec-14", "ing-40", "Gruyère râpé", 40.0, "G", true, "LAITIERS"),
        // rec-15 Salade grecque thon
        ri("rec-15", "ing-5", "Thon en boîte", 130.0, "G", false, "POISSONS"),
        ri("rec-15", "ing-45", "Feta", 60.0, "G", false, "LAITIERS"),
        ri("rec-15", "ing-30", "Concombre", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-15", "ing-20", "Tomate", 1.0, "PIECE", false, "LEGUMES"),
        ri("rec-15", "ing-26", "Poivron rouge", 1.0, "PIECE", true, "LEGUMES"),
        // rec-16 Bol avoine salé
        ri("rec-16", "ing-14", "Flocons d'avoine", 60.0, "G", false, "FECULENTS"),
        ri("rec-16", "ing-46", "Lait demi-écrémé", 200.0, "ML", false, "BOISSONS"),
        ri("rec-16", "ing-1", "Œuf", 1.0, "PIECE", false, "LAITIERS"),
        ri("rec-16", "ing-28", "Champignons", 80.0, "G", false, "LEGUMES"),
        // rec-17 Poulet crémeux
        ri("rec-17", "ing-2", "Blanc de poulet", 280.0, "G", false, "VIANDES"),
        ri("rec-17", "ing-28", "Champignons", 180.0, "G", false, "LEGUMES"),
        ri("rec-17", "ing-11", "Riz basmati", 140.0, "G", false, "FECULENTS"),
        ri("rec-17", "ing-43", "Crème fraîche légère", 80.0, "ML", false, "LAITIERS"),
        // rec-18 Bol fromage blanc
        ri("rec-18", "ing-42", "Fromage blanc 0%", 250.0, "G", false, "LAITIERS"),
        ri("rec-18", "ing-35", "Banane", 1.0, "PIECE", false, "FRUITS"),
        ri("rec-18", "ing-37", "Pomme", 1.0, "PIECE", false, "FRUITS"),
        ri("rec-18", "ing-14", "Flocons d'avoine", 35.0, "G", false, "FECULENTS"),
        ri("rec-18", "ing-56", "Miel", 1.0, "CUILLERE", true, "CONDIMENTS")
    )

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
                ingredientId = "ing-28",
                customName = "Champignons",
                quantity = 200.0,
                unit = "G",
                location = "FRIDGE",
                addedDateEpochDay = today - 2,
                expirationDateEpochDay = today + 2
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
                ingredientId = "ing-25",
                customName = "Brocoli",
                quantity = 300.0,
                unit = "G",
                location = "FRIDGE",
                addedDateEpochDay = today - 1,
                expirationDateEpochDay = today + 4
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
            ),
            FridgeItemEntity(
                ingredientId = "ing-4",
                customName = "Pavé de saumon",
                quantity = 300.0,
                unit = "G",
                location = "FREEZER",
                addedDateEpochDay = today - 5,
                expirationDateEpochDay = today + 30
            )
        )
    }
}
