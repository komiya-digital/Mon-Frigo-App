package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 40 structured International, Maghreb & Afro-Fusion recipes.
 * Preserves existing IDs rec-1..rec-18 for full backward compatibility with saved user meal plans/logs.
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogIntlFusionRecipes {
    val all: List<BuiltRecipe> = listOf(
        // === Preserved original catalog IDs (rec-1..rec-18) ===
        build(
            "rec-1", "Omelette aux champignons et épinards",
            "Ultra-rapide et riche en protéines, parfaite le soir ou après le sport.",
            5, 8, 1, "EASY", "France", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("balanced", "vegetarian"), "omelette", Photos.FRITTATA,
            listOf(
                "Battre 3 œufs dans un bol avec une pincée de sel et de poivre.",
                "Faire sauter les champignons émincés 3 min à la poêle avec un filet d'huile d'olive.",
                "Ajouter les épinards frais et laisser tomber 1 min à feu moyen.",
                "Verser les œufs battus et ramener doucement les bords vers le centre.",
                "Plier l'omelette dès qu'elle est baveuse et servir aussitôt."
            ),
            listOf(IngUse("ing-1", 3.0), IngUse("ing-28", 100.0), IngUse("ing-27", 50.0), IngUse("ing-50", 10.0, optional = true))
        ),
        build(
            "rec-2", "Bowl de Poulet Rôti, Brocoli & Riz",
            "Le grand classique équilibré : protéines maigres et glucides lents.",
            10, 15, 1, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("balanced"), "bowl", null,
            listOf(
                "Rincer et cuire le riz basmati dans l'eau bouillante salée pendant 11 min.",
                "Couper le blanc de poulet en dés et le dorer 7 min à la poêle avec l'ail émincé.",
                "Cuire les fleurettes de brocoli 5 min à la vapeur pour garder le croquant.",
                "Assembler dans un bol : riz chaud, poulet doré et brocolis.",
                "Arroser d'un filet de sauce soja et parsemer de poivre."
            ),
            listOf(IngUse("ing-2", 160.0), IngUse("ing-11", 75.0), IngUse("ing-25", 150.0), IngUse("ing-23", 1.0, optional = true), IngUse("ing-51", 15.0, optional = true))
        ),
        build(
            "rec-3", "Poêlée Méditerranéenne Courgettes & Feta",
            "Plat végétarien ensoleillé, très rassasiant et léger en calories.",
            10, 15, 2, "EASY", "Grèce", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "balanced"), "mediterranean", Photos.RATATOUILLE,
            listOf(
                "Découper les courgettes en demi-rondelles et les tomates en dés.",
                "Faire revenir l'oignon émincé 3 min dans un filet d'huile d'olive.",
                "Ajouter courgettes, ail et tomates puis mijoter 12 min à couvert.",
                "Émietter la feta sur la poêlée 2 min avant la fin de cuisson."
            ),
            listOf(IngUse("ing-21", 2.0), IngUse("ing-20", 2.0), IngUse("ing-45", 80.0), IngUse("ing-22", 1.0), IngUse("ing-50", 10.0, optional = true))
        ),
        build(
            "rec-4", "Pavé de Saumon et Courgettes Fondantes",
            "Riche en oméga-3 et protéines nobles pour un dîner savoureux.",
            10, 18, 1, "EASY", "Nordique", "INTERNATIONAL", "HEALTHY", "HIGH",
            listOf("low_carb"), "mediterranean", null,
            listOf(
                "Tailler les courgettes en petits dés et émincer l'oignon.",
                "Faire fondre l'oignon et les courgettes 10 min avec un filet d'huile.",
                "Incorporer une touche de crème fraîche légère, saler et poivrer.",
                "Saisir le pavé de saumon côté peau 4 min, retourner et cuire 3 min."
            ),
            listOf(IngUse("ing-4", 150.0), IngUse("ing-21", 2.0), IngUse("ing-43", 30.0, optional = true), IngUse("ing-22", 1.0, optional = true))
        ),
        build(
            "rec-5", "Pâtes au Thon & Coulis de Tomate",
            "Le repas anti-gaspi express du placard, économique et protéiné.",
            5, 12, 1, "EASY", "Italie", "INTERNATIONAL", "MODERN", "LOW",
            listOf("balanced"), "bowl", Photos.BOLOGNESE,
            listOf(
                "Cuire les pâtes complètes al dente dans l'eau bouillante salée.",
                "Faire chauffer le coulis de tomate à la poêle avec l'ail émincé.",
                "Émietter le thon égoutté dans la sauce tomate frémissante.",
                "Égoutter les pâtes, mélanger dans la sauce et parsemer de parmesan."
            ),
            listOf(IngUse("ing-10", 80.0), IngUse("ing-5", 130.0), IngUse("ing-52", 150.0), IngUse("ing-44", 15.0, optional = true))
        ),
        build(
            "rec-6", "Salade Quinoa, Avocat & Pois Chiches",
            "Fraîcheur, fibres et satiété sans cuisson supplémentaire.",
            10, 0, 1, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "balanced"), "bowl", Photos.QUINOA_SALAD,
            listOf(
                "Rincer et égoutter soigneusement les pois chiches.",
                "Couper l'avocat et la tomate en dés réguliers.",
                "Mélanger le quinoa cuit refroidi avec pois chiches, tomate et avocat.",
                "Assaisonner d'huile d'olive, jus de citron, sel et poivre."
            ),
            listOf(IngUse("ing-13", 60.0), IngUse("ing-53", 120.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0))
        ),
        build(
            "rec-7", "Dahl de Lentilles Corail au Curry & Coco",
            "Comfort food végétarien crémeux, riche en protéines végétales.",
            8, 18, 2, "EASY", "Inde", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "balanced"), "mediterranean", null,
            listOf(
                "Émincer l'oignon et l'ail, faire revenir 3 min avec le curry doux.",
                "Ajouter les lentilles corail rincées et le coulis de tomate.",
                "Verser 350 ml d'eau et le lait de coco, couvrir et mijoter 15 min."
            ),
            listOf(IngUse("ing-9", 180.0), IngUse("ing-54", 200.0), IngUse("ing-52", 200.0), IngUse("ing-22", 1.0), IngUse("ing-55", 1.0, optional = true))
        ),
        build(
            "rec-8", "Wok de Tofu Croustillant & Brocoli",
            "Sauté asiatique léger prêt en un quart d'heure.",
            7, 10, 1, "EASY", "Asie", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian"), "bowl", null,
            listOf(
                "Presser et couper le tofu ferme en cubes réguliers.",
                "Saisir le tofu à feu vif 5 min jusqu'à coloration dorée.",
                "Ajouter brocoli et poivron en lanières, sauter 4 min et déglacer à la sauce soja."
            ),
            listOf(IngUse("ing-6", 180.0), IngUse("ing-25", 150.0), IngUse("ing-26", 1.0), IngUse("ing-51", 20.0))
        ),
        build(
            "rec-9", "Tartine Avocat, Œuf Mollet & Tomate",
            "Assiette complète express pour un déjeuner équilibré.",
            5, 6, 1, "EASY", "International", "INTERNATIONAL", "MODERN", "LOW",
            listOf("vegetarian", "balanced"), "omelette", Photos.AVOCADO_TOAST,
            listOf(
                "Plonger l'œuf 6 min dans l'eau frémissante puis rafraîchir à l'eau froide.",
                "Toaster les tranches de pain complet et écraser l'avocat avec citron.",
                "Ajouter les rondelles de tomate et l'œuf écalé."
            ),
            listOf(IngUse("ing-15", 80.0), IngUse("ing-29", 1.0), IngUse("ing-1", 1.0), IngUse("ing-20", 1.0, optional = true))
        ),
        build(
            "rec-10", "Bolognaise Express au Steak 5%",
            "Version légère et ultra-protéinée du grand classique italien.",
            5, 15, 2, "EASY", "Italie", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("balanced"), "bowl", Photos.BOLOGNESE,
            listOf(
                "Lancer la cuisson des pâtes complètes dans l'eau bouillante salée.",
                "Faire revenir oignon et ail 2 min, ajouter le steak haché 5%.",
                "Verser le coulis de tomate, réduire 8 min et mélanger aux pâtes."
            ),
            listOf(IngUse("ing-10", 160.0), IngUse("ing-3", 250.0), IngUse("ing-52", 250.0), IngUse("ing-22", 1.0), IngUse("ing-44", 20.0, optional = true))
        ),
        build(
            "rec-11", "Wrap Poulet, Avocat & Crudités",
            "Idéal à emporter ou à préparer en 10 minutes top chrono.",
            8, 6, 1, "EASY", "International", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("balanced"), "bowl", null,
            listOf(
                "Émincer le blanc de poulet et le griller 5 min à la poêle.",
                "Tartiner le wrap complet de fromage blanc 0% assaisonné.",
                "Garnir de poulet tiède, concombre et avocat puis rouler fermement."
            ),
            listOf(IngUse("ing-17", 1.0), IngUse("ing-2", 120.0), IngUse("ing-29", 1.0), IngUse("ing-30", 1.0), IngUse("ing-42", 40.0, optional = true))
        ),
        build(
            "rec-12", "Poêlée Crevettes, Ail & Haricots Verts",
            "Plat iodé ultra-léger et riche en protéines maigres.",
            5, 9, 1, "EASY", "Méditerranée", "INTERNATIONAL", "HEALTHY", "HIGH",
            listOf("balanced"), "mediterranean", null,
            listOf(
                "Blanchir les haricots verts 5 min dans l'eau bouillante puis égoutter.",
                "Saisir les crevettes à la poêle avec ail et huile d'olive.",
                "Ajouter les haricots verts et arroser de jus de citron."
            ),
            listOf(IngUse("ing-8", 160.0), IngUse("ing-31", 180.0), IngUse("ing-23", 1.0), IngUse("ing-36", 1.0, optional = true))
        ),
        build(
            "rec-13", "Escalope de Dinde & Patates Douces Rôties",
            "Repas sportif complet aux glucides complexes et peu gras.",
            10, 20, 1, "EASY", "International", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("balanced"), "bowl", null,
            listOf(
                "Couper la patate douce en dés et rôtir 20 min au four à 200°C.",
                "Saisir l'escalope de dinde 3 min par face avec épices.",
                "Dresser avec les carottes en bâtonnets."
            ),
            listOf(IngUse("ing-7", 160.0), IngUse("ing-16", 200.0), IngUse("ing-24", 2.0), IngUse("ing-50", 10.0, optional = true))
        ),
        build(
            "rec-14", "Frittata Légère Pommes de Terre & Épinards",
            "Anti-gaspi parfait pour utiliser légumes et œufs avant péremption.",
            8, 14, 2, "MEDIUM", "Italie", "INTERNATIONAL", "TRADITIONAL", "LOW",
            listOf("vegetarian", "balanced"), "omelette", Photos.FRITTATA,
            listOf(
                "Précuire les pommes de terre en fines tranches 8 min à la poêle.",
                "Ajouter épinards et oignon émincé 2 min.",
                "Verser les œufs battus avec le gruyère et couvrir 6 min."
            ),
            listOf(IngUse("ing-1", 4.0), IngUse("ing-12", 250.0), IngUse("ing-27", 100.0), IngUse("ing-40", 40.0, optional = true))
        ),
        build(
            "rec-15", "Salade Grecque Protéinée Thon & Feta",
            "Zéro cuisson, fraîche et croquante pour les midis pressés.",
            8, 0, 1, "EASY", "Grèce", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("balanced"), "mediterranean", Photos.GREEK_SALAD,
            listOf(
                "Couper concombre, tomate et poivron en dés.",
                "Ajouter thon égoutté et feta émiettée.",
                "Assaisonner d'huile d'olive, citron et poivre."
            ),
            listOf(IngUse("ing-5", 130.0), IngUse("ing-45", 60.0), IngUse("ing-30", 1.0), IngUse("ing-20", 1.0), IngUse("ing-26", 1.0, optional = true))
        ),
        build(
            "rec-16", "Bol d'Avoine Salé aux Œufs & Champignons",
            "Original, ultra-satiétant et riche en fibres solubles.",
            5, 10, 1, "EASY", "International", "INTERNATIONAL", "MODERN", "LOW",
            listOf("vegetarian", "balanced"), "omelette", null,
            listOf(
                "Cuire les flocons d'avoine 5 min dans le lait demi-écrémé.",
                "Poêler les champignons 4 min et cuire un œuf au plat.",
                "Assembler dans le bol chaud et poivrer."
            ),
            listOf(IngUse("ing-14", 60.0), IngUse("ing-46", 200.0), IngUse("ing-1", 1.0), IngUse("ing-28", 80.0))
        ),
        build(
            "rec-17", "Poulet Crémeux aux Champignons & Riz",
            "Plat réconfortant allégé à la crème fraîche légère.",
            8, 16, 2, "EASY", "France", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("balanced"), "bowl", null,
            listOf(
                "Lancer la cuisson du riz basmati.",
                "Dorer le poulet coupé en morceaux 6 min puis ajouter les champignons.",
                "Verser la crème fraîche légère et mijoter 3 min avant de servir."
            ),
            listOf(IngUse("ing-2", 280.0), IngUse("ing-28", 180.0), IngUse("ing-11", 140.0), IngUse("ing-43", 80.0))
        ),
        build(
            "rec-18", "Bowl Fromage Blanc, Banane & Avoine",
            "Collation ou déjeuner sucré express hyper protéiné.",
            4, 0, 1, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "balanced"), "omelette", null,
            listOf(
                "Déposer le fromage blanc 0% bien frais dans un bol.",
                "Couper banane et pomme en tranches fines.",
                "Ajouter les flocons d'avoine et un filet de miel."
            ),
            listOf(IngUse("ing-42", 250.0), IngUse("ing-35", 1.0), IngUse("ing-37", 1.0), IngUse("ing-14", 35.0), IngUse("ing-56", 1.0, optional = true))
        ),

        // === New International, Maghreb & Afro-Fusion recipes (rec-if-19..rec-if-40) ===
        build(
            "rec-if-19", "Couscous Poulet & Légumes du Soleil",
            "Semoule légère accompagnée de poulet mijoté, carottes, courgettes et pois chiches.",
            20, 35, 4, "EASY", "Maghreb", "AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "balanced"), "bowl", Photos.THIERE_MIL,
            listOf(
                "Faire dorer le poulet avec oignon, cumin, paprika et curcuma.",
                "Couvrir d'eau, ajouter carottes, navets, pois chiches et courgettes.",
                "Gonfler la semoule de couscous dans un volume d'eau chaude salée.",
                "Servir nappé de bouillon parfumé."
            ),
            listOf(IngUse("ing-67", 280.0), IngUse("ing-77", 520.0), IngUse("ing-24", 2.0), IngUse("ing-21", 2.0), IngUse("ing-53", 200.0), IngUse("ing-97", 1.0), IngUse("ing-112", 1.0), IngUse("ing-114", 0.5, optional = true))
        ),
        build(
            "rec-if-20", "Tajine de Pois Chiches & Patate Douce",
            "Mijoté marocain parfumé au cumin, curcuma et coriandre fraîche.",
            12, 30, 3, "EASY", "Maroc", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "balanced"), "mediterranean", null,
            listOf(
                "Faire revenir oignon, ail, cumin et paprika dans l'huile d'olive.",
                "Ajouter patate douce en dés, pois chiches et coulis de tomate.",
                "Mijoter à couvert 25 min et parsemer de coriandre."
            ),
            listOf(IngUse("ing-53", 300.0), IngUse("ing-16", 360.0), IngUse("ing-52", 220.0), IngUse("ing-22", 1.0), IngUse("ing-112", 1.0), IngUse("ing-113", 1.0), IngUse("ing-50", 12.0))
        ),
        build(
            "rec-if-21", "Shakshuka Épicée aux Œufs",
            "Poêlée maghrébine de poivrons et tomates mijotées au cumin, surmontée d'œufs coulants.",
            10, 18, 2, "EASY", "Maghreb", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "balanced"), "omelette", Photos.SHAKSHUKA,
            listOf(
                "Sauter oignon et poivron rouge dans l'huile d'olive avec cumin et paprika.",
                "Verser tomates concassées et ail, mijoter 10 min.",
                "Creuser 4 puits, casser les œufs et couvrir 5 min."
            ),
            listOf(IngUse("ing-1", 4.0), IngUse("ing-20", 3.0), IngUse("ing-26", 1.0), IngUse("ing-22", 1.0), IngUse("ing-112", 1.0), IngUse("ing-113", 1.0), IngUse("ing-50", 12.0))
        ),
        build(
            "rec-if-22", "Bowl Falafel, Concombre & Sauce Citron",
            "Pois chiches croustillants aux herbes sur lit de crudités et pain pita.",
            15, 18, 2, "MEDIUM", "Liban", "INTERNATIONAL", "MODERN", "LOW",
            listOf("vegetarian", "balanced"), "bowl", Photos.FALAFEL,
            listOf(
                "Mixer pois chiches, oignon, ail, persil et cumin pour former des boulettes.",
                "Dorer au four 18 min à 200°C.",
                "Servir avec concombre, tomate, salade et yaourt au citron."
            ),
            listOf(IngUse("ing-53", 320.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-116", 15.0), IngUse("ing-112", 1.0), IngUse("ing-30", 1.0), IngUse("ing-42", 80.0), IngUse("ing-70", 2.0))
        ),
        build(
            "rec-if-23", "Pad Thaï Express aux Crevettes",
            "Nouilles de riz sautées avec crevettes, œuf, carottes et sauce soja citron vert.",
            12, 12, 2, "EASY", "Thaïlande", "INTERNATIONAL", "MODERN", "HIGH",
            listOf("balanced"), "bowl", Photos.PAD_THAI,
            listOf(
                "Réhydrater les nouilles de riz dans l'eau chaude 6 min.",
                "Sauter les crevettes, carottes et oignon à feu vif, pousser sur le côté et brouiller l'œuf.",
                "Mélanger les nouilles avec sauce soja, miel et citron vert."
            ),
            listOf(IngUse("ing-69", 150.0), IngUse("ing-8", 220.0), IngUse("ing-1", 2.0), IngUse("ing-24", 1.0), IngUse("ing-51", 25.0), IngUse("ing-101", 1.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-if-24", "Bibimbap Healthy au Bœuf",
            "Bol coréen complet avec riz, bœuf mariné, épinards, carottes et œuf mollet.",
            15, 18, 2, "MEDIUM", "Corée du Sud", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("balanced"), "bowl", Photos.BIBIMBAP,
            listOf(
                "Cuire le riz basmati.",
                "Sauter bœuf, carottes et épinards séparément avec ail et sauce soja.",
                "Dresser dans deux bols avec un œuf au plat et des graines de sésame."
            ),
            listOf(IngUse("ing-11", 150.0), IngUse("ing-3", 240.0), IngUse("ing-27", 120.0), IngUse("ing-24", 2.0), IngUse("ing-1", 2.0), IngUse("ing-51", 20.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-if-25", "Ramen Maison au Poulet & Œuf",
            "Bouillon aromatique gingembre-soja garni de nouilles, poulet et brocoli.",
            10, 20, 2, "EASY", "Japon", "INTERNATIONAL", "MODERN", "LOW",
            listOf("balanced"), "bowl", Photos.RAMEN,
            listOf(
                "Infuser 750 ml d'eau avec ail, gingembre, sauce soja et bouillon 10 min.",
                "Pocher le poulet et cuire le brocoli et les nouilles de riz.",
                "Servir chaud avec deux œufs mollets coupés en deux."
            ),
            listOf(IngUse("ing-69", 140.0), IngUse("ing-2", 240.0), IngUse("ing-1", 2.0), IngUse("ing-25", 150.0), IngUse("ing-95", 12.0), IngUse("ing-51", 30.0))
        ),
        build(
            "rec-if-26", "Poke Bowl Saumon, Mangue & Avocat",
            "Alliance fraîcheur de riz tiède, saumon fondant, mangue sucrée et avocat.",
            12, 12, 2, "EASY", "Hawaï", "INTERNATIONAL", "HEALTHY", "HIGH",
            listOf("balanced"), "bowl", null,
            listOf(
                "Cuire puis laisser tiédir le riz basmati.",
                "Détailler saumon, mangue, avocat et concombre en cubes réguliers.",
                "Dresser harmonieusement et arroser de sauce soja et citron vert."
            ),
            listOf(IngUse("ing-11", 150.0), IngUse("ing-4", 220.0), IngUse("ing-100", 1.0), IngUse("ing-29", 1.0), IngUse("ing-30", 1.0), IngUse("ing-51", 20.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-if-27", "Ratatouille Provençale & Poulet Rôti",
            "Légumes d'été fondants mijotés à l'huile d'olive avec blanc de poulet grillé.",
            15, 30, 3, "EASY", "France", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("balanced"), "mediterranean", Photos.RATATOUILLE,
            listOf(
                "Couper aubergine, courgettes, poivron et tomates en dés.",
                "Mijoter les légumes avec oignon, ail et huile d'olive 25 min.",
                "Servir avec le poulet doré à la poêle."
            ),
            listOf(IngUse("ing-2", 380.0), IngUse("ing-21", 2.0), IngUse("ing-90", 1.0), IngUse("ing-26", 1.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-if-28", "Paella Légère aux Fruits de Mer",
            "Riz doré au curcuma garni de crevettes, moules, poivron et tomates.",
            15, 25, 3, "MEDIUM", "Espagne", "INTERNATIONAL", "TRADITIONAL", "HIGH",
            listOf("balanced"), "bowl", Photos.PAELLA,
            listOf(
                "Faire revenir oignon, ail, poivron et tomate dans l'huile d'olive.",
                "Ajouter le riz, le curcuma et le paprika puis mouiller de bouillon.",
                "Disposer crevettes et moules 8 min avant la fin de cuisson."
            ),
            listOf(IngUse("ing-11", 220.0), IngUse("ing-8", 220.0), IngUse("ing-87", 200.0), IngUse("ing-26", 1.0), IngUse("ing-20", 2.0), IngUse("ing-114", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-if-29", "Risotto Crémeux aux Champignons",
            "Riz arborio nacré et mijoté progressivement avec champignons dorés et parmesan.",
            10, 25, 3, "MEDIUM", "Italie", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("vegetarian"), "bowl", null,
            listOf(
                "Poêler les champignons avec l'ail et réserver.",
                "Nacrer le riz arborio avec l'oignon puis ajouter le bouillon louche par louche.",
                "Incorporer champignons et parmesan râpé hors du feu."
            ),
            listOf(IngUse("ing-68", 240.0), IngUse("ing-28", 260.0), IngUse("ing-22", 1.0), IngUse("ing-44", 45.0), IngUse("ing-50", 15.0), IngUse("ing-117", 1.0, optional = true))
        ),
        build(
            "rec-if-30", "Tacos Fusion Alloco & Poulet Épicé",
            "Création afro-mexicaine : wraps garnis de poulet grillé, dés d'alloco, avocat et citron vert.",
            12, 15, 2, "EASY", "Fusion CI × Mexique", "FUSION", "MODERN", "MEDIUM",
            listOf("fusion", "balanced"), "bowl", Photos.ATTIEKE_ALLOCO_POULET,
            listOf(
                "Dorer le poulet au paprika et cumin et rôtir les dés de plantain au four.",
                "Écraser l'avocat avec citron vert et coriandre.",
                "Garnir les wraps chauds et déguster immédiatement."
            ),
            listOf(IngUse("ing-17", 2.0), IngUse("ing-2", 260.0), IngUse("ing-58", 1.5), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0), IngUse("ing-101", 1.0), IngUse("ing-113", 1.0))
        ),
        build(
            "rec-if-31", "Bowl Fusion Attiéké, Saumon & Mangue",
            "Rencontre gourmande entre la Côte d'Ivoire et le poke bowl japonais.",
            12, 12, 2, "EASY", "Fusion CI × Japon", "FUSION", "HEALTHY", "HIGH",
            listOf("fusion", "balanced"), "bowl", Photos.ATTIEKE,
            listOf(
                "Tiédir l'attiéké et assaisonner d'une touche de citron vert.",
                "Saisir le saumon en cubes 3 min à la sauce soja.",
                "Compléter avec dés de mangue, avocat et graines de sésame."
            ),
            listOf(IngUse("ing-57", 280.0), IngUse("ing-4", 240.0), IngUse("ing-100", 1.0), IngUse("ing-29", 0.5), IngUse("ing-51", 15.0), IngUse("ing-108", 1.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-if-32", "Burger Plantain, Steak 5% & Avocat",
            "Burger fusion moderne sans pain lourd, servi entre deux galettes de banane plantain.",
            12, 16, 2, "MEDIUM", "Fusion Afrique × USA", "FUSION", "MODERN", "MEDIUM",
            listOf("fusion", "balanced"), "omelette", Photos.ALLOCO,
            listOf(
                "Trancher la banane plantain verte en galettes, cuire au four ou poêle 10 min.",
                "Saisir les steaks hachés 5% 3 min par face.",
                "Monter avec salade, tomate, mozzarella et avocat."
            ),
            listOf(IngUse("ing-59", 2.0), IngUse("ing-3", 260.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0), IngUse("ing-41", 60.0), IngUse("ing-99", 50.0))
        ),
        build(
            "rec-if-33", "Curry de Cabillaud au Lait de Coco",
            "Poisson blanc fondant dans une sauce coco-curcuma légèrement citronnée.",
            10, 18, 2, "EASY", "Océan Indien", "INTERNATIONAL", "HEALTHY", "HIGH",
            listOf("balanced"), "mediterranean", null,
            listOf(
                "Faire revenir oignon, ail, gingembre et curry dans un filet d'huile.",
                "Verser lait de coco et coulis de tomate, mijoter 8 min.",
                "Ajouter le cabillaud en pavés et cuire 8 min à feu doux."
            ),
            listOf(IngUse("ing-85", 320.0), IngUse("ing-54", 200.0), IngUse("ing-52", 120.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-55", 1.0))
        ),
        build(
            "rec-if-34", "Sauté de Bœuf au Gingembre & Riz",
            "Wok parfumé prêt en 20 minutes avec bœuf tendre, poivrons et brocoli.",
            10, 12, 2, "EASY", "Asie × Afrique", "FUSION", "MODERN", "MEDIUM",
            listOf("fusion", "balanced"), "bowl", null,
            listOf(
                "Saisir les lamelles de bœuf avec gingembre frais et ail.",
                "Ajouter poivron et brocoli, faire sauter 5 min.",
                "Déglacer à la sauce soja et servir sur riz basmati."
            ),
            listOf(IngUse("ing-78", 280.0), IngUse("ing-11", 150.0), IngUse("ing-25", 150.0), IngUse("ing-26", 1.0), IngUse("ing-95", 15.0), IngUse("ing-51", 25.0))
        ),
        build(
            "rec-if-35", "Salade Niçoise Protéinée au Thon",
            "Grande salade méditerranéenne complète aux œufs durs, haricots verts et thon.",
            12, 10, 2, "EASY", "France", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("balanced"), "mediterranean", Photos.GREEK_SALAD,
            listOf(
                "Cuire œufs durs 9 min et haricots verts 6 min.",
                "Disposer salade, tomates, concombre, thon et œufs coupés.",
                "Arroser d'huile d'olive et jus de citron."
            ),
            listOf(IngUse("ing-5", 220.0), IngUse("ing-1", 2.0), IngUse("ing-31", 160.0), IngUse("ing-20", 2.0), IngUse("ing-99", 80.0), IngUse("ing-50", 12.0))
        ),
        build(
            "rec-if-36", "Chili Léger aux Haricots Rouges & Dinde",
            "Mijoté épicé au paprika et cumin, hyper protéiné et pauvre en matières grasses.",
            10, 25, 3, "EASY", "Mexique", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("balanced"), "mediterranean", null,
            listOf(
                "Dorer la dinde émincée avec oignon, ail, cumin et paprika.",
                "Ajouter haricots rouges, maïs, poivron et coulis de tomate.",
                "Mijoter 20 min à feu doux."
            ),
            listOf(IngUse("ing-7", 360.0), IngUse("ing-73", 320.0), IngUse("ing-74", 120.0), IngUse("ing-26", 1.0), IngUse("ing-52", 250.0), IngUse("ing-112", 1.0), IngUse("ing-113", 1.0))
        ),
        build(
            "rec-if-37", "Soupe de Lentilles Vertes & Carottes",
            "Velouté hivernal économique, riche en fibres et protéines végétales.",
            10, 30, 3, "EASY", "France", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "balanced"), "mediterranean", null,
            listOf(
                "Faire revenir oignon, ail et carottes en rondelles avec le cumin.",
                "Ajouter les lentilles vertes rincées et couvrir d'eau.",
                "Mijoter 25 min puis servir chaud avec un filet d'huile d'olive."
            ),
            listOf(IngUse("ing-75", 200.0), IngUse("ing-24", 3.0), IngUse("ing-22", 1.0), IngUse("ing-112", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-if-38", "Nouilles Sautées Poulet & Brocoli",
            "Classique street-food maison allégé, prêt en 18 minutes.",
            8, 10, 2, "EASY", "Asie", "INTERNATIONAL", "MODERN", "LOW",
            listOf("balanced"), "bowl", Photos.PAD_THAI,
            listOf(
                "Cuire les nouilles de riz selon l'emballage.",
                "Sauter le poulet, brocoli et carottes 6 min à feu vif.",
                "Ajouter les nouilles et la sauce soja, mélanger 2 min."
            ),
            listOf(IngUse("ing-69", 140.0), IngUse("ing-2", 280.0), IngUse("ing-25", 160.0), IngUse("ing-24", 1.0), IngUse("ing-51", 20.0), IngUse("ing-106", 10.0))
        ),
        build(
            "rec-if-39", "Bol Fusion Fonio, Crevettes & Avocat",
            "Bol nutritionnel sans gluten mêlant fonio ouest-africain et fraîcheur marine.",
            10, 12, 2, "EASY", "Fusion Afrique × Asie", "FUSION", "HEALTHY", "HIGH",
            listOf("fusion", "balanced"), "bowl", Photos.QUINOA_SALAD,
            listOf(
                "Cuire le fonio 5 min à couvert dans l'eau salée.",
                "Poêler les crevettes avec ail, gingembre et citron vert.",
                "Dresser avec avocat, concombre et graines de sésame."
            ),
            listOf(IngUse("ing-63", 130.0), IngUse("ing-8", 240.0), IngUse("ing-29", 1.0), IngUse("ing-30", 1.0), IngUse("ing-95", 8.0), IngUse("ing-101", 1.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-if-40", "Salade Tiède Quinoa & Igname Rôtie",
            "Fusion équilibrée mêlant igname rôtie aux épices douces, quinoa et feta.",
            12, 22, 2, "EASY", "Fusion Afrique × Méd.", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "balanced"), "mediterranean", Photos.QUINOA_SALAD,
            listOf(
                "Rôtir les cubes d'igname 20 min à 200°C avec huile d'olive et paprika.",
                "Cuire le quinoa 12 min et égoutter.",
                "Mélanger avec épinards frais, tomate et feta émiettée."
            ),
            listOf(IngUse("ing-13", 120.0), IngUse("ing-60", 260.0), IngUse("ing-27", 100.0), IngUse("ing-45", 60.0), IngUse("ing-20", 1.0), IngUse("ing-113", 1.0), IngUse("ing-50", 10.0))
        )
    )
}
