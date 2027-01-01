package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 30 structured West & Central African recipes (Sénégal, Mali, Nigeria, Ghana, Cameroun, Burkina Faso, Guinée).
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogWestAfricanRecipes {
    val all: List<BuiltRecipe> = listOf(
        build(
            "rec-wa-01", "Thiéboudienne Rouge Sénégalais",
            "Riz cassé parfumé cuit dans le bouillon de poisson aux légumes fondants.",
            25, 50, 4, "MEDIUM", "Sénégal", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.THIEBOUDIENNE,
            listOf(
                "Farcir légèrement le poisson avec ail et persil puis faire revenir dans l'huile avec concentré de tomate.",
                "Ajouter eau, carottes, manioc, chou et aubergine, cuire 30 min.",
                "Retirer le poisson et les légumes, puis cuire le riz cassé dans le bouillon tomaté.",
                "Dresser le riz surmonté des légumes et du poisson."
            ),
            listOf(IngUse("ing-66", 320.0), IngUse("ing-81", 520.0), IngUse("ing-24", 2.0), IngUse("ing-91", 180.0), IngUse("ing-61", 200.0), IngUse("ing-90", 1.0), IngUse("ing-109", 2.5), IngUse("ing-22", 2.0), IngUse("ing-23", 3.0), IngUse("ing-106", 25.0))
        ),
        build(
            "rec-wa-02", "Thiéboudienne Blanc Léger",
            "Variante sans tomate du célèbre riz au poisson, riche en herbes et légumes vapeur.",
            20, 45, 4, "MEDIUM", "Sénégal", "WEST_AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.THIEBOUDIENNE_ALT,
            listOf(
                "Saisir le poisson avec oignon, ail et persil puis mouiller d'eau.",
                "Cuire carottes, navets, chou et patate douce dans ce bouillon clair.",
                "Cuire le riz cassé parfumé dans le bouillon filtré et dresser chaud."
            ),
            listOf(IngUse("ing-66", 300.0), IngUse("ing-81", 500.0), IngUse("ing-24", 2.0), IngUse("ing-97", 2.0), IngUse("ing-91", 160.0), IngUse("ing-16", 180.0), IngUse("ing-22", 2.0), IngUse("ing-116", 15.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-03", "Poulet Yassa Sénégalais",
            "Poulet mariné au citron vert et moutarde, mijoté dans un confit d'oignons caramélisés.",
            20, 35, 4, "EASY", "Sénégal", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.YASSA_POULET,
            listOf(
                "Mariner le poulet 30 min avec jus de citron vert, moutarde, ail et oignons émincés.",
                "Dorer les morceaux de poulet à la poêle puis réserver.",
                "Faire compoter les oignons 20 min, remettre le poulet et mijoter 15 min.",
                "Servir chaud avec du riz basmati."
            ),
            listOf(IngUse("ing-77", 650.0), IngUse("ing-22", 5.0), IngUse("ing-101", 3.0), IngUse("ing-110", 2.0), IngUse("ing-23", 3.0), IngUse("ing-11", 260.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-wa-04", "Yassa de Poisson aux Carottes",
            "Tilapia doré nappé d'oignons fondants au citron vert, moutarde et carottes croquantes.",
            15, 25, 2, "EASY", "Sénégal", "WEST_AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "west_african", "balanced"), "mediterranean", Photos.YASSA_POULET_ALT,
            listOf(
                "Mariner le poisson avec citron vert, moutarde et ail.",
                "Saisir le poisson 4 min par face et réserver.",
                "Compoter les oignons émincés avec les carottes en rondelles puis napper le poisson."
            ),
            listOf(IngUse("ing-81", 360.0), IngUse("ing-22", 3.0), IngUse("ing-24", 2.0), IngUse("ing-101", 2.0), IngUse("ing-110", 1.5), IngUse("ing-11", 130.0), IngUse("ing-50", 12.0))
        ),
        build(
            "rec-wa-05", "Mafé de Bœuf Malien",
            "Ragoût traditionnel fondant à la sauce d'arachide, carottes et patate douce.",
            15, 55, 4, "EASY", "Mali", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "bowl", Photos.MAFE,
            listOf(
                "Saisir le bœuf avec oignon, ail et concentré de tomate.",
                "Ajouter l'eau et la pâte d'arachide délayée, cuire 30 min.",
                "Incorporer carottes et patate douce en dés et mijoter encore 25 min.",
                "Servir avec du riz parfumé."
            ),
            listOf(IngUse("ing-78", 600.0), IngUse("ing-103", 5.5), IngUse("ing-16", 280.0), IngUse("ing-24", 2.0), IngUse("ing-22", 2.0), IngUse("ing-109", 2.0), IngUse("ing-66", 260.0))
        ),
        build(
            "rec-wa-06", "Mafé de Poulet Crémeux",
            "Version rapide et tendre du mafé au blanc de poulet, tomate et arachide.",
            12, 30, 3, "EASY", "Mali", "WEST_AFRICAN", "MODERN", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.SAUCE_ARACHIDE_RIZ,
            listOf(
                "Dorer le poulet en dés avec l'oignon et l'ail.",
                "Ajouter coulis de tomate, eau chaude et pâte d'arachide.",
                "Mijoter 20 min à feu doux et servir sur du riz basmati."
            ),
            listOf(IngUse("ing-2", 420.0), IngUse("ing-103", 4.0), IngUse("ing-52", 200.0), IngUse("ing-22", 1.0), IngUse("ing-24", 2.0), IngUse("ing-11", 210.0))
        ),
        build(
            "rec-wa-07", "Mafé Végétarien Patate Douce & Pois Chiches",
            "Délicieux ragoût végétal riche en fibres, protéines végétales et saveurs d'Afrique.",
            10, 25, 3, "EASY", "Mali", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "balanced"), "bowl", Photos.SAUCE_ARACHIDE,
            listOf(
                "Faire revenir oignon, ail et gingembre dans un filet d'huile.",
                "Ajouter patate douce en dés, pois chiches, tomate et pâte d'arachide diluée.",
                "Cuire 22 min puis incorporer les épinards frais en fin de cuisson."
            ),
            listOf(IngUse("ing-16", 360.0), IngUse("ing-53", 280.0), IngUse("ing-27", 120.0), IngUse("ing-103", 4.0), IngUse("ing-52", 200.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0))
        ),
        build(
            "rec-wa-08", "Jollof Rice Nigérian Fumé",
            "Riz long cuit dans une réduction rôtie de tomates, poivrons rouges et épices.",
            15, 40, 4, "MEDIUM", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian"), "bowl", Photos.JOLLOF,
            listOf(
                "Mixer tomates, poivron rouge, oignon et piment en purée lisse.",
                "Faire réduire la sauce avec concentré de tomate, thym et curry 15 min.",
                "Ajouter le riz rincé et un peu d'eau, couvrir et cuire 25 min à feu très doux."
            ),
            listOf(IngUse("ing-11", 320.0), IngUse("ing-20", 4.0), IngUse("ing-26", 2.0), IngUse("ing-22", 2.0), IngUse("ing-109", 2.0), IngUse("ing-55", 1.0), IngUse("ing-106", 25.0), IngUse("ing-94", 0.5, optional = true))
        ),
        build(
            "rec-wa-09", "Jollof Rice Ghanéen au Poulet",
            "Riz parfumé façon Accra cuit avec poulet doré, légumes croquants et épices douces.",
            15, 40, 4, "EASY", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.JOLLOF_GHANA,
            listOf(
                "Dorer le poulet assaisonné de gingembre et ail puis réserver.",
                "Préparer la base tomate-poivron-oignon réduite et verser le riz basmati.",
                "Cuire 25 min à couvert avec carottes et poivron vert, servir avec le poulet."
            ),
            listOf(IngUse("ing-11", 300.0), IngUse("ing-77", 520.0), IngUse("ing-20", 3.0), IngUse("ing-26", 1.0), IngUse("ing-24", 2.0), IngUse("ing-109", 2.0), IngUse("ing-22", 2.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-wa-10", "Waakye Ghanéen Riz & Haricots",
            "Plat complet économique combinant riz, haricots niébé, sauce tomate et œuf dur.",
            15, 35, 3, "EASY", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.WAAKYE,
            listOf(
                "Mijoter le riz avec les haricots niébé cuits dans un bouillon légèrement salé.",
                "Préparer une sauce rapide tomate-oignon-gingembre.",
                "Servir avec œufs durs et une portion de gari ou plantain."
            ),
            listOf(IngUse("ing-11", 220.0), IngUse("ing-72", 280.0), IngUse("ing-1", 3.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 12.0), IngUse("ing-58", 1.0, optional = true))
        ),
        build(
            "rec-wa-11", "Banku & Tilapia Grillé",
            "Pâte de maïs ghanéenne servie avec tilapia braisé et sauce pimentée aux tomates.",
            20, 30, 3, "MEDIUM", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.BANKU,
            listOf(
                "Griller le tilapia mariné au gingembre, ail et citron vert.",
                "Délayer la farine de maïs dans l'eau et cuire en remuant énergiquement jusqu'à consistance ferme.",
                "Servir avec une salsa crue de tomate, oignon et piment."
            ),
            listOf(IngUse("ing-65", 280.0), IngUse("ing-81", 480.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-95", 15.0), IngUse("ing-101", 1.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-wa-12", "Red-Red Ghanéen (Niébé & Plantain)",
            "Ragoût doré de haricots cornille à l'huile rouge accompagné de plantain mûr.",
            12, 25, 3, "EASY", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian"), "mediterranean", Photos.ALLOCO,
            listOf(
                "Faire revenir oignon, gingembre, tomate et concentré dans l'huile de palme rouge.",
                "Ajouter les haricots niébé cuits et mijoter 18 min jusqu'à texture crémeuse.",
                "Dorer les dés de plantain mûr et servir côte à côte."
            ),
            listOf(IngUse("ing-72", 480.0), IngUse("ing-58", 2.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-105", 2.0))
        ),
        build(
            "rec-wa-13", "Kelewele Épicé aux Arachides",
            "Dés de plantain caramélisés au gingembre et paprika, servis avec sauce yaourt ou salade.",
            10, 15, 2, "EASY", "Ghana", "WEST_AFRICAN", "MODERN", "LOW",
            listOf("african", "west_african", "vegetarian", "quick"), "omelette", Photos.KELEWELE,
            listOf(
                "Mélanger les dés de plantain mûr avec gingembre râpé, paprika, ail et filet d'huile.",
                "Dorer au four à 210°C pendant 15 min ou à la poêle chaude.",
                "Servir avec des crudités et un filet de citron vert."
            ),
            listOf(IngUse("ing-58", 3.0), IngUse("ing-95", 15.0), IngUse("ing-113", 1.0), IngUse("ing-23", 1.0), IngUse("ing-106", 15.0), IngUse("ing-103", 1.5, optional = true))
        ),
        build(
            "rec-wa-14", "Egusi Soup aux Épinards",
            "Ragoût nigérian riche en protéines grâce aux graines de courge moulues et épinards.",
            15, 35, 4, "MEDIUM", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "mediterranean", Photos.EGUSI,
            listOf(
                "Délayer les graines de courge moulues (egusi) avec un peu d'oignon mixé.",
                "Faire revenir la pâte dans l'huile de palme avec tomate et bouillon.",
                "Ajouter le bœuf précuit et le poisson fumé, mijoter 20 min.",
                "Terminer par les épinards frais 5 min avant de servir."
            ),
            listOf(IngUse("ing-107", 180.0), IngUse("ing-78", 400.0), IngUse("ing-82", 120.0), IngUse("ing-27", 200.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-105", 2.0))
        ),
        build(
            "rec-wa-15", "Ogbono Soup Légère au Poisson",
            "Soupe veloutée nigériane aux amandes de mangue sauvage et poisson maigre.",
            12, 30, 3, "MEDIUM", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "mediterranean", Photos.OGBONO,
            listOf(
                "Chauffer l'huile et dissoudre l'ogbono moulu à feu doux sans brûler.",
                "Verser progressivement le bouillon chaud avec tomate et oignon.",
                "Ajouter le tilapia et les épinards frais, mijoter 18 min."
            ),
            listOf(IngUse("ing-119", 60.0), IngUse("ing-81", 400.0), IngUse("ing-27", 160.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-105", 1.5))
        ),
        build(
            "rec-wa-16", "Moi-Moi Vapeur aux Haricots Niébé",
            "Flans salés nigérians cuits à la vapeur, ultra-riches en protéines végétales.",
            20, 35, 4, "MEDIUM", "Nigeria", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "balanced"), "omelette", Photos.MOI_MOI,
            listOf(
                "Mixer les haricots niébé avec poivron rouge, oignon, tomate et filet d'huile.",
                "Ajouter les œufs durs hachés ou le thon émietté.",
                "Verser dans des ramequins huilés et cuire 30 min à la vapeur."
            ),
            listOf(IngUse("ing-72", 480.0), IngUse("ing-26", 1.0), IngUse("ing-22", 1.0), IngUse("ing-20", 2.0), IngUse("ing-1", 4.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-17", "Brochettes Suya de Bœuf",
            "Brochettes épicées façon Lagos enrobées d'arachide, gingembre et paprika.",
            15, 12, 2, "EASY", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.SUYA,
            listOf(
                "Trancher finement le bœuf et enfiler sur pics.",
                "Badigeonner d'huile, pâte d'arachide détendue, gingembre, ail et paprika.",
                "Griller 5 min par face et servir avec oignons crus et tomates."
            ),
            listOf(IngUse("ing-78", 350.0), IngUse("ing-103", 1.5), IngUse("ing-95", 10.0), IngUse("ing-113", 1.5), IngUse("ing-22", 1.0), IngUse("ing-20", 1.0), IngUse("ing-106", 10.0))
        ),
        build(
            "rec-wa-18", "Pepper Soup de Tilapia",
            "Bouillon parfumé et léger au gingembre, ail et piment, idéal le soir.",
            10, 20, 2, "EASY", "Nigeria", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "balanced"), "mediterranean", Photos.PEPPER_SOUP,
            listOf(
                "Porter à ébullition 650 ml d'eau avec oignon, ail, gingembre, tomate et piment.",
                "Plonger les pavés de tilapia et cuire 14 min à feu moyen.",
                "Parsemer de coriandre fraîche et presser un citron vert."
            ),
            listOf(IngUse("ing-81", 360.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 20.0), IngUse("ing-94", 1.0, optional = true), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-wa-19", "Pepper Soup de Poulet Épicée",
            "Soupe claire réconfortante aux notes poivrées et herbacées.",
            10, 28, 3, "EASY", "Nigeria", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "balanced"), "mediterranean", Photos.PEPPER_SOUP,
            listOf(
                "Faire mijoter le poulet avec oignon, ail, gingembre et bouillon pendant 25 min.",
                "Ajouter les pommes de terre en dés 10 min avant la fin.",
                "Terminer avec coriandre et citron vert."
            ),
            listOf(IngUse("ing-77", 450.0), IngUse("ing-12", 250.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 18.0), IngUse("ing-115", 10.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-wa-20", "Ndolé Camerounais aux Crevettes",
            "Feuilles vertes cuisinées à la crème d'arachides, ail et crevettes sautées.",
            20, 35, 4, "MEDIUM", "Cameroun", "AFRICAN", "TRADITIONAL", "HIGH",
            listOf("african", "balanced"), "mediterranean", Photos.NDOLE,
            listOf(
                "Blanchir et égoutter les épinards (ou feuilles amères) puis hacher grossièrement.",
                "Cuire la pâte d'arachide avec oignon, ail et un peu d'eau.",
                "Incorporer les légumes verts et les crevettes sautées avec oignons émincés."
            ),
            listOf(IngUse("ing-27", 400.0), IngUse("ing-103", 5.0), IngUse("ing-8", 280.0), IngUse("ing-78", 200.0), IngUse("ing-22", 2.0), IngUse("ing-23", 3.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-21", "Poulet DG Camerounais Moderne",
            "Plat festif combinant poulet doré, bananes plantains, carottes et haricots verts.",
            15, 30, 4, "EASY", "Cameroun", "AFRICAN", "MODERN", "MEDIUM",
            listOf("african", "balanced"), "bowl", Photos.POULET_DG,
            listOf(
                "Faire dorer le poulet assaisonné de gingembre et ail puis réserver.",
                "Sauter carottes, haricots verts et poivrons 6 min.",
                "Incorporer le poulet et les dés de plantain mûr caramélisés, napper de sauce tomate."
            ),
            listOf(IngUse("ing-77", 600.0), IngUse("ing-58", 2.5), IngUse("ing-24", 2.0), IngUse("ing-31", 150.0), IngUse("ing-26", 1.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-wa-22", "Kontomire Stew Ghanéen aux Œufs",
            "Mijoté d'épinards, graines de courge (egusi) et œufs durs, plein de fer et fibres.",
            12, 22, 3, "EASY", "Ghana", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "balanced"), "mediterranean", Photos.KONTOMIRE,
            listOf(
                "Faire revenir oignon, tomate et gingembre dans un filet d'huile de palme.",
                "Ajouter l'egusi moulu et laisser prendre en flocon 8 min.",
                "Incorporer les épinards frais et les œufs durs coupés en deux."
            ),
            listOf(IngUse("ing-27", 350.0), IngUse("ing-107", 80.0), IngUse("ing-1", 4.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-105", 1.5))
        ),
        build(
            "rec-wa-23", "Fonio Sauté aux Légumes & Poulet",
            "Céréale sans gluten d'Afrique de l'Ouest sautée avec poulet maigre et légumes croquants.",
            10, 15, 2, "EASY", "Guinée", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "balanced", "quick"), "bowl", Photos.QUINOA_SALAD,
            listOf(
                "Cuire le fonio 5 min à la vapeur ou dans l'eau bouillante couverte.",
                "Saisir le poulet en dés avec carottes râpées, poivron et oignon.",
                "Mélanger le fonio au sauté, arroser de citron vert et sauce soja."
            ),
            listOf(IngUse("ing-63", 140.0), IngUse("ing-2", 260.0), IngUse("ing-24", 2.0), IngUse("ing-26", 1.0), IngUse("ing-22", 1.0), IngUse("ing-51", 10.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-wa-24", "Bol Fonio, Mangue & Lait de Coco",
            "Petit-déjeuner ou collation moderne inspiré de Guinée et du Mali.",
            8, 10, 2, "EASY", "Mali", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "quick"), "omelette", Photos.QUINOA_SALAD,
            listOf(
                "Cuire le fonio 8 min dans un mélange d'eau et de lait de coco.",
                "Sucrer légèrement au miel hors du feu.",
                "Garnir de dés de mangue fraîche et de noix de coco râpée."
            ),
            listOf(IngUse("ing-63", 120.0), IngUse("ing-54", 160.0), IngUse("ing-100", 1.0), IngUse("ing-56", 1.0), IngUse("ing-118", 15.0))
        ),
        build(
            "rec-wa-25", "Thiéré (Couscous de Mil) au Poulet",
            "Couscous traditionnel de mil servi avec une sauce tomate douce et légumes.",
            20, 35, 4, "MEDIUM", "Sénégal", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.THIERE_MIL,
            listOf(
                "Humidifier et cuire la semoule de mil à la vapeur 15 min.",
                "Mijoter le poulet avec carottes, navets, tomate, oignon et courge.",
                "Servir le thiéré bien aéré arrosé de sauce."
            ),
            listOf(IngUse("ing-64", 280.0), IngUse("ing-77", 520.0), IngUse("ing-24", 2.0), IngUse("ing-97", 2.0), IngUse("ing-96", 220.0), IngUse("ing-20", 3.0), IngUse("ing-22", 2.0))
        ),
        build(
            "rec-wa-26", "Akara (Galettes de Niébé) & Sauce",
            "Galettes de haricots cornille légères et protéinées dorées à la poêle.",
            15, 15, 3, "EASY", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian"), "omelette", Photos.AKARA,
            listOf(
                "Mixer grossièrement les haricots niébé avec oignon, ail et un filet d'eau.",
                "Former de petites galettes et dorer 4 min par face dans une poêle huilée.",
                "Servir chaud avec une sauce tomate fraîche."
            ),
            listOf(IngUse("ing-72", 420.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-106", 20.0), IngUse("ing-20", 2.0), IngUse("ing-94", 0.5, optional = true))
        ),
        build(
            "rec-wa-27", "Salade Tiède de Niébé, Avocat & Maïs",
            "Salade colorée ouest-africaine rassasiante et prête sans cuisson complexe.",
            10, 0, 2, "EASY", "Burkina Faso", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "quick", "balanced"), "bowl", Photos.QUINOA_SALAD,
            listOf(
                "Rincer les haricots niébé cuits et le maïs en grains.",
                "Ajouter avocat, tomate, concombre et oignon en petits dés.",
                "Assaisonner d'huile d'olive, citron vert et coriandre."
            ),
            listOf(IngUse("ing-72", 280.0), IngUse("ing-74", 120.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0), IngUse("ing-30", 1.0), IngUse("ing-101", 1.0), IngUse("ing-50", 12.0))
        ),
        build(
            "rec-wa-28", "Riz Gras du Burkina aux Haricots",
            "Version burkinabè économique et nourrissante du riz aux légumes et haricots rouges.",
            12, 30, 3, "EASY", "Burkina Faso", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian", "balanced"), "bowl", Photos.JOLLOF_VEG,
            listOf(
                "Faire revenir oignon, ail, tomate et concentré.",
                "Ajouter haricots rouges cuits, carottes et chou émincé.",
                "Verser le riz, mouiller et cuire 20 min à couvert."
            ),
            listOf(IngUse("ing-66", 220.0), IngUse("ing-73", 240.0), IngUse("ing-24", 2.0), IngUse("ing-91", 150.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-29", "Soupe d'Arachide Ghanéenne",
            "Velouté parfumé aux arachides, tomate, poulet et gingembre frais.",
            15, 35, 3, "EASY", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african"), "mediterranean", Photos.SAUCE_ARACHIDE,
            listOf(
                "Cuire le poulet avec tomate, oignon, ail et gingembre.",
                "Délayer la pâte d'arachide dans l'eau chaude et incorporer au bouillon.",
                "Mijoter 25 min à feu doux jusqu'à texture soyeuse."
            ),
            listOf(IngUse("ing-77", 450.0), IngUse("ing-103", 4.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-95", 15.0), IngUse("ing-109", 1.0))
        ),
        build(
            "rec-wa-30", "Ndolé Royal Végétarien aux Arachides",
            "Adaptation saine du ndolé camerounais aux épinards, champignons et tofu doré.",
            15, 25, 3, "EASY", "Cameroun", "AFRICAN", "HEALTHY", "LOW",
            listOf("african", "vegetarian", "balanced"), "mediterranean", Photos.NDOLE_ROYAL,
            listOf(
                "Dorer les dés de tofu et champignons à la poêle avec ail et oignon.",
                "Délayer la pâte d'arachide avec un verre d'eau chaude.",
                "Mijoter avec les épinards frais 10 min et servir chaud."
            ),
            listOf(IngUse("ing-27", 350.0), IngUse("ing-6", 250.0), IngUse("ing-28", 180.0), IngUse("ing-103", 3.5), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-50", 10.0))
        )
    )
}
