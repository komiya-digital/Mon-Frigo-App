package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 30 additional verified North African, East African & Mediterranean recipes (rec-af-01..rec-af-30).
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogAfricaIntlExtraRecipes {
    val all: List<BuiltRecipe> = listOf(
        build(
            "rec-af-01", "Tajine de Poulet au Citron & Carottes",
            "Classique marocain parfumé au curcuma, gingembre et citron, léger et réconfortant.",
            15, 40, 4, "EASY", "Maroc", "AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "healthy", "muscle_gain"), "curry", Photos.YASSA_POULET,
            listOf(
                "Faire dorer le poulet avec oignon, ail, gingembre, curcuma et cumin.",
                "Ajouter les carottes en bâtonnets, le jus de citron et un verre d'eau.",
                "Couvrir et laisser mijoter 30 min à feu doux.",
                "Parsemer de coriandre fraîche avant de servir avec du couscous."
            ),
            listOf(IngUse("ing-77", 580.0), IngUse("ing-24", 3.0), IngUse("ing-67", 240.0), IngUse("ing-22", 1.5), IngUse("ing-36", 1.0), IngUse("ing-95", 10.0), IngUse("ing-114", 1.0), IngUse("ing-112", 1.0), IngUse("ing-50", 15.0), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-af-02", "Tajine d'Agneau aux Courges & Pois Chiches",
            "Mijoté sucré-salé parfumé au miel, cumin et courge fondante.",
            20, 55, 4, "MEDIUM", "Maroc", "AFRICAN", "TRADITIONAL", "HIGH",
            listOf("african", "balanced"), "mediterranean", Photos.MAFE,
            listOf(
                "Saisir l'agneau avec oignon, ail, cumin et curcuma.",
                "Mouiller d'eau chaude et mijoter 35 min à couvert.",
                "Ajouter la courge en cubes, les pois chiches et le miel.",
                "Poursuivre 15 min jusqu'à sauce nappante et servir chaud."
            ),
            listOf(IngUse("ing-79", 560.0), IngUse("ing-96", 400.0), IngUse("ing-53", 240.0), IngUse("ing-22", 1.5), IngUse("ing-56", 1.0), IngUse("ing-112", 1.0), IngUse("ing-114", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-af-03", "Couscous Végétarien aux 7 Légumes",
            "Semoule légère accompagnée d'un bouillon parfumé aux pois chiches et légumes fondants.",
            20, 35, 4, "EASY", "Maghreb", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "healthy"), "bowl", Photos.QUINOA_SALAD,
            listOf(
                "Faire revenir oignon, concentré, cumin, curcuma et paprika dans l'huile d'olive.",
                "Ajouter carottes, navets, courgette, courge, chou et eau; cuire 25 min.",
                "Incorporer les pois chiches en fin de cuisson.",
                "Hydrater la semoule de couscous à la vapeur et servir avec légumes et bouillon."
            ),
            listOf(IngUse("ing-67", 280.0), IngUse("ing-53", 260.0), IngUse("ing-24", 2.0), IngUse("ing-97", 1.0), IngUse("ing-21", 1.0), IngUse("ing-96", 200.0), IngUse("ing-91", 150.0), IngUse("ing-22", 1.0), IngUse("ing-109", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-af-04", "Harira Express aux Lentilles & Pois Chiches",
            "Soupe marocaine nourrissante riche en protéines végétales et herbes fraîches.",
            15, 30, 4, "EASY", "Maroc", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "healthy", "weight_loss"), "bowl", Photos.SHAKSHUKA,
            listOf(
                "Faire revenir oignon, tomate, concentré, gingembre et curcuma.",
                "Ajouter les lentilles vertes, pois chiches, bouillon et 1,2 L d'eau.",
                "Mijoter 25 min jusqu'à ce que les lentilles soient tendres.",
                "Servir chaud avec coriandre, persil et quartier de citron."
            ),
            listOf(IngUse("ing-75", 160.0), IngUse("ing-53", 240.0), IngUse("ing-20", 3.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-114", 1.0), IngUse("ing-115", 15.0), IngUse("ing-36", 1.0))
        ),
        build(
            "rec-af-05", "Shakshuka Verte aux Épinards & Feta",
            "Variante fraîche de la shakshuka nord-africaine aux épinards, courgette et fromage feta.",
            10, 15, 2, "EASY", "Tunisie / Maghreb", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "healthy", "quick", "weight_loss"), "frittata", Photos.SHAKSHUKA,
            listOf(
                "Faire revenir oignon, ail et courgette râpée dans l'huile d'olive 6 min.",
                "Ajouter les épinards frais et le cumin, laisser tomber 3 min.",
                "Creuser 4 puits, casser les œufs et parsemer de feta.",
                "Couvrir 6 min à feu doux jusqu'à blancs pris et jaunes coulants."
            ),
            listOf(IngUse("ing-1", 4.0), IngUse("ing-27", 200.0), IngUse("ing-21", 1.0), IngUse("ing-45", 50.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-112", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-af-06", "Koshari Égyptien Simplifié",
            "Bol réconfortant d'Égypte mêlant riz, lentilles, pâtes, pois chiches et sauce tomate épicée.",
            15, 25, 4, "EASY", "Égypte", "AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "vegetarian", "balanced"), "bowl", Photos.BOLOGNESE,
            listOf(
                "Cuire riz basmati, lentilles vertes et pâtes complètes séparément puis égoutter.",
                "Préparer une sauce tomate parfumée à l'ail, cumin et paprika.",
                "Dorer l'oignon émincé très fin à la poêle.",
                "Superposer riz, lentilles, pâtes, pois chiches, sauce tomate et oignons dorés."
            ),
            listOf(IngUse("ing-11", 160.0), IngUse("ing-75", 140.0), IngUse("ing-10", 120.0), IngUse("ing-53", 180.0), IngUse("ing-52", 250.0), IngUse("ing-22", 2.0), IngUse("ing-23", 2.0), IngUse("ing-112", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-af-07", "Doro Wat Simplifié (Poulet Épicé Éthiopien)",
            "Poulet mijoté dans une sauce riche aux oignons, paprika doux, gingembre et œufs durs.",
            20, 40, 4, "MEDIUM", "Éthiopie", "AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "muscle_gain"), "curry", Photos.KEDJENOU_POULET,
            listOf(
                "Faire compoter longuement les oignons finement hachés avec ail et gingembre.",
                "Ajouter paprika, cumin, concentré de tomate et un filet d'eau.",
                "Déposer les morceaux de poulet et cuire 25 min à couvert.",
                "Ajouter les œufs durs écalés 5 min avant de servir avec du riz."
            ),
            listOf(IngUse("ing-77", 580.0), IngUse("ing-1", 4.0), IngUse("ing-22", 3.0), IngUse("ing-23", 3.0), IngUse("ing-95", 15.0), IngUse("ing-113", 2.0), IngUse("ing-112", 1.0), IngUse("ing-109", 1.0), IngUse("ing-66", 260.0))
        ),
        build(
            "rec-af-08", "Misir Wat (Lentilles Corail Éthiopiennes)",
            "Ragoût parfumé et économique de lentilles corail au paprika et gingembre.",
            10, 25, 3, "EASY", "Éthiopie", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "healthy"), "curry", Photos.SHAKSHUKA,
            listOf(
                "Faire revenir l'oignon finement ciselé avec ail et gingembre.",
                "Ajouter concentré de tomate, paprika, curcuma et cumin.",
                "Verser les lentilles corail rincées et 700 ml d'eau chaude.",
                "Mijoter 20 min jusqu'à purée épicée et fondante."
            ),
            listOf(IngUse("ing-9", 240.0), IngUse("ing-22", 1.5), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-109", 1.5), IngUse("ing-113", 1.5), IngUse("ing-112", 1.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-af-09", "Sukuma Wiki & Ugali (Kenya)",
            "Émincé de chou vert et épinards sauté à la tomate servi avec pâte de maïs.",
            10, 20, 3, "EASY", "Kenya", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "healthy", "weight_loss"), "salad", Photos.RATATOUILLE,
            listOf(
                "Faire sauter oignon et tomates 4 min puis ajouter chou vert et épinards émincés.",
                "Cuire 8 min à feu vif pour garder du croquant.",
                "Préparer l'ugali en cuisant la farine de maïs dans l'eau bouillante 10 min.",
                "Servir chaud côte à côte."
            ),
            listOf(IngUse("ing-91", 280.0), IngUse("ing-27", 200.0), IngUse("ing-65", 200.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-af-10", "Ravitoto Malgache Revisité au Poulet",
            "Feuilles de manioc mijotées au lait de coco avec poulet doré et ail.",
            15, 40, 4, "EASY", "Madagascar", "AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "balanced"), "bowl", Photos.NDOLE,
            listOf(
                "Faire dorer le poulet avec oignon, ail et gingembre.",
                "Ajouter les feuilles de manioc finement hachées et couvrir d'eau; cuire 25 min.",
                "Verser le lait de coco et laisser épaissir 10 min.",
                "Servir chaud avec du riz parfumé."
            ),
            listOf(IngUse("ing-92", 340.0), IngUse("ing-77", 520.0), IngUse("ing-54", 180.0), IngUse("ing-66", 280.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0))
        ),
        build(
            "rec-af-11", "M'chicha Tanzanien (Épinards au Lait de Coco)",
            "Accompagnement ou plat végétarien crémeux d'Afrique de l'Est aux arachides et coco.",
            10, 15, 3, "EASY", "Tanzanie", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "healthy", "quick"), "curry", Photos.KONTOMIRE,
            listOf(
                "Faire fondre oignon et tomates dans un filet d'huile végétale.",
                "Ajouter les épinards frais et laisser réduire 5 min.",
                "Incorporer lait de coco et pâte d'arachide, mijoter 6 min.",
                "Servir avec du riz ou du plantain."
            ),
            listOf(IngUse("ing-27", 360.0), IngUse("ing-54", 160.0), IngUse("ing-103", 1.5), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 10.0), IngUse("ing-11", 180.0))
        ),
        build(
            "rec-af-12", "Salade Méchouia Tunisienne au Thon & Œufs",
            "Poivrons et tomates rôtis au four, écrasés à l'huile d'olive avec thon et œufs durs.",
            15, 25, 2, "EASY", "Tunisie", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "healthy", "muscle_gain", "weight_loss"), "salad", Photos.GREEK_SALAD,
            listOf(
                "Rôtir poivrons, tomates et ail 22 min au four à 210°C puis peler.",
                "Couper finement et assaisonner d'huile d'olive, cumin et citron.",
                "Dresser avec le thon émietté et les œufs durs coupés en quartiers."
            ),
            listOf(IngUse("ing-26", 2.0), IngUse("ing-98", 1.0), IngUse("ing-20", 2.0), IngUse("ing-5", 180.0), IngUse("ing-1", 2.0), IngUse("ing-23", 2.0), IngUse("ing-50", 15.0), IngUse("ing-112", 1.0), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-af-13", "Pita Garnie au Poulet Cumin & Tzatziki",
            "Pain pita tiède garni de poulet grillé, concombre, tomate et sauce fromage blanc.",
            10, 12, 2, "EASY", "Méditerranée", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "quick", "muscle_gain"), "wrap", Photos.FALAFEL,
            listOf(
                "Saisir le blanc de poulet émincé avec cumin, paprika et ail 8 min.",
                "Mélanger fromage blanc, concombre râpé, citron et persil.",
                "Garnir les pains pita chauds de sauce, laitue, tomate et poulet."
            ),
            listOf(IngUse("ing-70", 2.0), IngUse("ing-2", 260.0), IngUse("ing-42", 100.0), IngUse("ing-30", 0.5), IngUse("ing-20", 1.0), IngUse("ing-99", 50.0), IngUse("ing-112", 1.0), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-af-14", "Aubergines Rôties à la Feta & Pois Chiches",
            "Assiette méditerranéenne fondante au four, idéale en dîner léger végétarien.",
            10, 30, 2, "EASY", "Grèce", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "weight_loss"), "mediterranean", Photos.RATATOUILLE,
            listOf(
                "Couper l'aubergine en deux, quadriller la chair et badigeonner d'huile d'olive.",
                "Rôtir 25 min à 200°C avec les pois chiches épicés au paprika et cumin.",
                "Garnir de tomates en dés, feta émiettée et coriandre fraîche."
            ),
            listOf(IngUse("ing-90", 2.0), IngUse("ing-53", 200.0), IngUse("ing-45", 70.0), IngUse("ing-20", 2.0), IngUse("ing-50", 15.0), IngUse("ing-113", 1.0), IngUse("ing-112", 0.5), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-af-15", "Poêlée Espagnole Pommes de Terre & Thon",
            "Tortilla rapide à la poêle enrichie au thon et poivron rouge.",
            10, 20, 3, "EASY", "Espagne", "INTERNATIONAL", "MODERN", "LOW",
            listOf("balanced", "muscle_gain"), "frittata", Photos.FRITTATA,
            listOf(
                "Faire revenir pommes de terre en dés, oignon et poivron à la poêle 15 min.",
                "Ajouter le thon égoutté et verser les œufs battus.",
                "Cuire 5 min à couvert à feu doux et servir avec une salade."
            ),
            listOf(IngUse("ing-12", 360.0), IngUse("ing-5", 200.0), IngUse("ing-1", 5.0), IngUse("ing-26", 1.0), IngUse("ing-22", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-af-16", "Poulet Basquaise Allégé & Riz",
            "Poulet mijoté aux poivrons rouges et verts, tomates et ail doux.",
            15, 35, 4, "EASY", "France", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("healthy", "balanced"), "mediterranean", Photos.RATATOUILLE,
            listOf(
                "Saisir le poulet puis le réserver.",
                "Faire fondre poivrons, oignon, ail et tomates concassées 12 min.",
                "Remettre le poulet avec paprika et cuire 20 min à couvert.",
                "Servir avec du riz basmati cuit à la vapeur."
            ),
            listOf(IngUse("ing-2", 520.0), IngUse("ing-26", 1.5), IngUse("ing-98", 1.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-11", 240.0), IngUse("ing-50", 15.0), IngUse("ing-113", 1.0))
        ),
        build(
            "rec-af-17", "Lasagnes Rapides de Courgette au Bœuf 5%",
            "Version légère sans pâte à la poêle et au four avec coulis de tomate et mozzarella.",
            15, 25, 3, "EASY", "Italie", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("healthy", "muscle_gain", "weight_loss"), "bolognese", Photos.BOLOGNESE,
            listOf(
                "Faire revenir le steak haché 5% avec oignon, ail et coulis de tomate 8 min.",
                "Trancher les courgettes en fines lanières.",
                "Alterner couches de courgettes et sauce bolognaise, couvrir de mozzarella.",
                "Cuire 22 min au four à 195°C."
            ),
            listOf(IngUse("ing-21", 3.0), IngUse("ing-3", 360.0), IngUse("ing-52", 300.0), IngUse("ing-41", 100.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-af-18", "Risotto de Quinoa aux Champignons & Parmesan",
            "Alternative protéinée au risotto traditionnel, crémeuse et parfumée.",
            10, 20, 2, "EASY", "Italie", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("vegetarian", "healthy"), "creamy", Photos.QUINOA_SALAD,
            listOf(
                "Faire revenir oignon, ail et champignons émincés dans un filet d'huile d'olive.",
                "Ajouter le quinoa rincé et mouiller progressivement de bouillon chaud 15 min.",
                "Hors du feu, incorporer le parmesan râpé et le persil frais."
            ),
            listOf(IngUse("ing-13", 160.0), IngUse("ing-28", 220.0), IngUse("ing-44", 35.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-50", 10.0), IngUse("ing-116", 10.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-af-19", "Cabillaud Méditerranéen Tomates & Courgettes",
            "Cuisson au four en papillote pour un poisson tendre et un repas ultra léger.",
            10, 20, 2, "EASY", "Méditerranée", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("healthy", "weight_loss", "muscle_gain"), "salmon", Photos.RATATOUILLE,
            listOf(
                "Disposer courgette en rondelles, tomate, ail et persil sur un lit d'huile d'olive.",
                "Poser les filets de cabillaud, arroser de jus de citron.",
                "Cuire 18 min à 195°C et servir aussitôt."
            ),
            listOf(IngUse("ing-85", 340.0), IngUse("ing-21", 1.5), IngUse("ing-20", 2.0), IngUse("ing-36", 1.0), IngUse("ing-23", 1.0), IngUse("ing-50", 12.0), IngUse("ing-116", 10.0))
        ),
        build(
            "rec-af-20", "Pâtes Complètes Crème de Brocoli & Poulet",
            "Sauce verte veloutée mixée avec brocoli cuit et fromage blanc pour alléger la crème.",
            10, 15, 2, "EASY", "Italie", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "quick", "muscle_gain"), "pasta", Photos.BOLOGNESE,
            listOf(
                "Cuire pâtes complètes et fleurettes de brocoli dans la même eau bouillante 9 min.",
                "Saisir le poulet en dés à la poêle avec ail.",
                "Mixer la moitié du brocoli avec fromage blanc, parmesan et un peu d'eau de cuisson.",
                "Enrober les pâtes de sauce verte et dresser avec le poulet."
            ),
            listOf(IngUse("ing-10", 160.0), IngUse("ing-25", 260.0), IngUse("ing-2", 260.0), IngUse("ing-42", 80.0), IngUse("ing-44", 20.0), IngUse("ing-23", 1.0))
        ),
        build(
            "rec-af-21", "Moules Marinières Légères & Persil",
            "Plat iodé rapide, pauvre en calories et très riche en micronutriments.",
            10, 12, 2, "EASY", "France / Belgique", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("healthy", "quick", "weight_loss"), "shrimp", Photos.PAELLA,
            listOf(
                "Faire fondre oignon et ail émincés dans un filet d'huile d'olive.",
                "Ajouter les moules décortiquées, le citron et un fond d'eau.",
                "Cuire 6 min à feu vif et parsemer généreusement de persil frais."
            ),
            listOf(IngUse("ing-87", 360.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-36", 1.0), IngUse("ing-50", 10.0), IngUse("ing-116", 20.0), IngUse("ing-15", 80.0))
        ),
        build(
            "rec-af-22", "Curry Vert Doux de Crevettes & Brocoli",
            "Poêlée asiatique crémeuse au lait de coco, gingembre et curry doux.",
            10, 15, 2, "EASY", "Asie du Sud-Est", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("healthy", "quick", "weight_loss"), "curry", Photos.PAD_THAI,
            listOf(
                "Faire revenir ail, gingembre et curry doux dans un filet d'huile.",
                "Ajouter brocoli et lait de coco, mijoter 6 min.",
                "Incorporer les crevettes et cuire 4 min; finir au citron vert et coriandre."
            ),
            listOf(IngUse("ing-8", 300.0), IngUse("ing-25", 240.0), IngUse("ing-54", 160.0), IngUse("ing-55", 1.5), IngUse("ing-95", 10.0), IngUse("ing-23", 1.0), IngUse("ing-101", 1.0), IngUse("ing-115", 10.0), IngUse("ing-11", 130.0))
        ),
        build(
            "rec-af-23", "Riz Cantonais Healthy aux Crevettes",
            "Riz sauté léger aux œufs brouillés, carottes, maïs et sauce soja.",
            10, 15, 3, "EASY", "Asie", "INTERNATIONAL", "MODERN", "LOW",
            listOf("quick", "balanced"), "wok", Photos.BIBIMBAP,
            listOf(
                "Saisir les crevettes et réserver; brouiller les œufs dans le wok.",
                "Faire sauter carottes en petits dés, maïs et oignon 4 min.",
                "Ajouter le riz basmati cuit froid, les œufs, crevettes et sauce soja; sauter 3 min."
            ),
            listOf(IngUse("ing-11", 220.0), IngUse("ing-8", 220.0), IngUse("ing-1", 3.0), IngUse("ing-24", 1.5), IngUse("ing-74", 120.0), IngUse("ing-22", 1.0), IngUse("ing-51", 20.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-af-24", "Nouilles de Riz au Bœuf & Poivrons",
            "Wok express mariné au gingembre, ail, sésame et sauce soja.",
            10, 12, 2, "EASY", "Asie", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("quick", "muscle_gain"), "wok", Photos.RAMEN,
            listOf(
                "Réhydrater les nouilles de riz 6 min dans l'eau chaude puis égoutter.",
                "Saisir le bœuf émincé à feu vif avec ail et gingembre.",
                "Ajouter poivrons, nouilles et sauce soja; sauter 3 min et parsemer de sésame."
            ),
            listOf(IngUse("ing-69", 150.0), IngUse("ing-78", 260.0), IngUse("ing-26", 1.0), IngUse("ing-98", 1.0), IngUse("ing-23", 1.0), IngUse("ing-95", 10.0), IngUse("ing-51", 20.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-af-25", "Saumon Teriyaki Maison & Haricots Verts",
            "Pavé de saumon glacé au miel, soja et gingembre servi avec riz et haricots verts.",
            10, 15, 2, "EASY", "Japon", "INTERNATIONAL", "HEALTHY", "HIGH",
            listOf("healthy", "quick", "muscle_gain"), "salmon", Photos.BIBIMBAP,
            listOf(
                "Mélanger sauce soja, miel, gingembre râpé et ail.",
                "Cuire les haricots verts 7 min à la vapeur.",
                "Saisir les pavés de saumon 3 min par face puis napper de glaçage teriyaki."
            ),
            listOf(IngUse("ing-4", 300.0), IngUse("ing-31", 220.0), IngUse("ing-11", 130.0), IngUse("ing-51", 20.0), IngUse("ing-56", 1.0), IngUse("ing-95", 8.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-af-26", "Soupe Miso-Gingembre au Tofu & Épinards",
            "Dîner japonais ultra léger et réconfortant prêt en 15 minutes.",
            5, 10, 2, "EASY", "Japon", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "quick", "weight_loss"), "bowl", Photos.RAMEN,
            listOf(
                "Porter à frémissement le bouillon avec gingembre râpé et sauce soja.",
                "Ajouter les cubes de tofu ferme, carottes en julienne et épinards.",
                "Cuire 5 min et parsemer de graines de sésame."
            ),
            listOf(IngUse("ing-6", 240.0), IngUse("ing-27", 150.0), IngUse("ing-24", 1.0), IngUse("ing-95", 10.0), IngUse("ing-51", 20.0), IngUse("ing-117", 1.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-af-27", "Burger Maison Complet Dinde & Avocat",
            "Burger équilibré servi sans friture avec escalope grillée et crudités.",
            10, 12, 2, "EASY", "International", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("quick", "balanced"), "wrap", Photos.AVOCADO_TOAST,
            listOf(
                "Assaisonner et griller les escalopes de dinde 4 min par face.",
                "Toastés les pains burger complets et écraser l'avocat avec un filet de citron.",
                "Monter avec laitue, tomate, dinde et oignon finement émincé."
            ),
            listOf(IngUse("ing-71", 2.0), IngUse("ing-7", 260.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0), IngUse("ing-99", 50.0), IngUse("ing-22", 0.5), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-af-28", "Salade Niçoise Équilibrée aux Haricots Verts",
            "Salade complète croquante associant thon, œufs durs, pommes de terre et tomates.",
            15, 15, 2, "EASY", "France", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "muscle_gain", "weight_loss"), "salad", Photos.GREEK_SALAD,
            listOf(
                "Cuire pommes de terre, haricots verts et œufs durs puis laisser tiédir.",
                "Dresser sur la laitue avec tomate, concombre, thon et oignon émincé.",
                "Arroser d'huile d'olive, moutarde et jus de citron."
            ),
            listOf(IngUse("ing-5", 200.0), IngUse("ing-1", 2.0), IngUse("ing-12", 200.0), IngUse("ing-31", 150.0), IngUse("ing-20", 2.0), IngUse("ing-30", 0.5), IngUse("ing-99", 60.0), IngUse("ing-50", 12.0), IngUse("ing-110", 0.5), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-af-29", "Soupe Veloutée de Courge & Lait de Coco",
            "Velouté d'automne doux et parfumé au curry et gingembre.",
            10, 25, 4, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "weight_loss"), "curry", Photos.SHAKSHUKA,
            listOf(
                "Faire suer oignon, ail, gingembre et curry dans un filet d'huile.",
                "Ajouter la courge en cubes, la carotte et couvrir d'eau; cuire 20 min.",
                "Verser le lait de coco et mixer jusqu'à texture veloutée."
            ),
            listOf(IngUse("ing-96", 700.0), IngUse("ing-24", 2.0), IngUse("ing-54", 150.0), IngUse("ing-22", 1.0), IngUse("ing-55", 1.0), IngUse("ing-95", 10.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-af-30", "Gratin de Pâtes Complètes Thon & Mozzarella",
            "Plat familial réconfortant à petit budget prêt en 30 minutes.",
            10, 20, 4, "EASY", "Italie", "INTERNATIONAL", "MODERN", "LOW",
            listOf("balanced", "muscle_gain"), "pasta", Photos.BOLOGNESE,
            listOf(
                "Cuire les pâtes complètes al dente et mélanger avec le coulis de tomate.",
                "Incorporer le thon égoutté, oignon revenu et épinards frais.",
                "Parsemer de mozzarella et gratiner 15 min à 200°C."
            ),
            listOf(IngUse("ing-10", 300.0), IngUse("ing-5", 260.0), IngUse("ing-52", 300.0), IngUse("ing-27", 150.0), IngUse("ing-41", 100.0), IngUse("ing-22", 1.0))
        )
    )
}
