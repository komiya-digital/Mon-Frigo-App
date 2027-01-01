package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 30 structured Ivorian recipes (traditional, modern, and healthy).
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogIvorianRecipes {
    val all: List<BuiltRecipe> = listOf(
        build(
            "rec-iv-01", "Attiéké & Tilapia Braisé",
            "Incontournable ivoirien : semoule de manioc tiède, poisson grillé et condiments frais.",
            15, 25, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.POISSON_BRAISE,
            listOf(
                "Nettoyer et entailler le tilapia, puis mariner 15 min avec ail, gingembre, citron vert et piment.",
                "Griller le poisson au four ou sur braise 12 min par face.",
                "Couper tomate, oignon et piment en petits dés pour le condiment.",
                "Réchauffer l'attiéké à la vapeur 5 min et servir avec le poisson chaud et le condiment."
            ),
            listOf(IngUse("ing-57", 360.0), IngUse("ing-81", 400.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-101", 1.0), IngUse("ing-106", 15.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-02", "Garba Traditionnel d'Abidjan",
            "Attiéké populaire servi avec du thon croustillant, oignons, tomates et piment frais.",
            10, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "quick"), "bowl", Photos.GARBA,
            listOf(
                "Saler les morceaux de thon frais et les dorer rapidement à la poêle dans un filet d'huile.",
                "Émincer finement l'oignon, découper les tomates et le piment.",
                "Réchauffer l'attiéké à la vapeur et égrainer à la fourchette.",
                "Dresser l'attiéké avec le thon, les crudités et un filet de citron vert."
            ),
            listOf(IngUse("ing-57", 400.0), IngUse("ing-84", 260.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-94", 1.0, optional = true), IngUse("ing-106", 20.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-03", "Alloco & Œufs Durs Épicés",
            "Bananes plantains mûres dorées servies avec œufs durs et sauce tomate pimentée.",
            10, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian", "quick"), "omelette", Photos.ALLOCO,
            listOf(
                "Cuire les œufs 9 min dans l'eau bouillante puis écaler.",
                "Couper les plantains mûrs en cubes et les dorer dans l'huile bien chaude.",
                "Préparer une sauce rapide avec tomate, oignon, ail et piment.",
                "Servir l'alloco croustillant avec les œufs coupés et la sauce."
            ),
            listOf(IngUse("ing-58", 3.0), IngUse("ing-1", 4.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 25.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-04", "Kedjenou de Poulet à l'Étouffée",
            "Poulet mijoté sans eau dans ses sucs avec tomates, oignons, gingembre et piment doux.",
            15, 45, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "mediterranean", Photos.KEDJENOU_POULET,
            listOf(
                "Couper les cuisses de poulet en morceaux et mettre en cocotte avec tomate, oignon et aubergine.",
                "Ajouter ail, gingembre écrasé, bouillon et piment entier sans percer.",
                "Couvrir hermétiquement et cuire 45 min à feu doux en secouant régulièrement.",
                "Servir chaud avec du riz ou de l'attiéké."
            ),
            listOf(IngUse("ing-77", 700.0), IngUse("ing-20", 4.0), IngUse("ing-22", 2.0), IngUse("ing-89", 180.0), IngUse("ing-23", 3.0), IngUse("ing-95", 20.0), IngUse("ing-117", 1.0, optional = true), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-05", "Kedjenou de Bœuf au Gingembre",
            "Ragoût de bœuf baoulé tendre mijoté longuement aux épices fraîches.",
            15, 65, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.KEDJENOU,
            listOf(
                "Détailler le bœuf en gros dés et placer dans une marmite épaisse.",
                "Incorporer tomates, oignons émincés, ail, gingembre et aubergines africaines.",
                "Laisser mijoter à couvert à feu très doux pendant 60 min en remuant sans ouvrir souvent.",
                "Accompagner d'attiéké ou d'igname bouillie."
            ),
            listOf(IngUse("ing-78", 650.0), IngUse("ing-20", 4.0), IngUse("ing-22", 2.0), IngUse("ing-89", 150.0), IngUse("ing-23", 3.0), IngUse("ing-95", 20.0), IngUse("ing-117", 1.0, optional = true))
        ),
        build(
            "rec-iv-06", "Kedjenou de Tilapia aux Légumes",
            "Version marine et légère du kedjenou, parfumée au citron vert et poivron.",
            12, 25, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "mediterranean", Photos.KEDJENOU_POISSON,
            listOf(
                "Couper le tilapia en pavés et assaisonner avec citron vert, ail et gingembre.",
                "Disposer en cocotte sur un lit de tomates, poivron et oignons.",
                "Cuire à couvert 22 min à feu moyen-doux sans ajouter d'eau.",
                "Servir immédiatement avec de l'attiéké ou du riz."
            ),
            listOf(IngUse("ing-81", 400.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-26", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-07", "Foutou Banane & Sauce Graine",
            "Grand classique ivoirien : pâte de plantain et manioc nappée de sauce de noix de palme.",
            25, 50, 4, "HARD", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.FOUTOU_GRAINE,
            listOf(
                "Faire revenir bœuf, oignon, tomate et concentré puis diluer la pâte de graines de palme dans l'eau chaude.",
                "Mijoter la sauce 40 min avec le crabe, le poisson fumé et le piment.",
                "Cuire les plantains mûrs et le manioc à l'eau puis piler fermement pour former des boules.",
                "Servir chaud avec la sauce graine onctueuse."
            ),
            listOf(IngUse("ing-58", 4.0), IngUse("ing-61", 300.0), IngUse("ing-104", 220.0), IngUse("ing-78", 400.0), IngUse("ing-82", 150.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-08", "Foutou Igname & Sauce Claire",
            "Sauce légère parfumée aux aubergines africaines, tomates et poulet fermier.",
            25, 45, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.FOUTOU_IGNAME,
            listOf(
                "Faire mijoter le poulet avec tomates, oignon, aubergines africaines et gombos dans 800 ml d'eau.",
                "Écraser légèrement les légumes cuits pour velouter le bouillon.",
                "Cuire l'igname à l'eau salée jusqu'à tendreté puis écraser en pâte lisse.",
                "Dresser le foutou igname bien chaud avec la sauce claire."
            ),
            listOf(IngUse("ing-60", 700.0), IngUse("ing-77", 550.0), IngUse("ing-89", 250.0), IngUse("ing-88", 120.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-117", 1.0, optional = true))
        ),
        build(
            "rec-iv-09", "Placali & Sauce Gombo au Maquereau",
            "Pâte de manioc fermenté accompagnée d'une sauce gombo filante et savoureuse.",
            15, 35, 3, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian"), "mediterranean", Photos.PLACALI_GOMBO,
            listOf(
                "Hacher finement les gombos frais et les cuire dans l'eau bouillante avec le soumbala.",
                "Ajouter maquereau fumé émietté, oignon, tomate et huile de palme rouge.",
                "Délayer le placali dans l'eau froide puis épaissir à feu doux en remuant sans cesse.",
                "Servir le placali tiède nappé de sauce gombo."
            ),
            listOf(IngUse("ing-62", 450.0), IngUse("ing-88", 280.0), IngUse("ing-82", 240.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-105", 2.0), IngUse("ing-111", 1.0, optional = true))
        ),
        build(
            "rec-iv-10", "Sauce Arachide Ivoirienne au Poulet",
            "Sauce onctueuse aux cacahuètes grillées servie sur un riz parfumé fumant.",
            15, 45, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian"), "bowl", Photos.SAUCE_ARACHIDE_RIZ,
            listOf(
                "Faire revenir le poulet avec l'oignon, le concentré de tomate et les tomates fraîches.",
                "Délayer la pâte d'arachide dans de l'eau tiède et verser dans la marmite.",
                "Laisser mijoter 35 min à feu doux jusqu'à remontée d'une fine pellicule d'huile.",
                "Servir avec le riz cassé cuit à la vapeur."
            ),
            listOf(IngUse("ing-77", 600.0), IngUse("ing-103", 6.0), IngUse("ing-66", 280.0), IngUse("ing-20", 3.0), IngUse("ing-22", 2.0), IngUse("ing-109", 2.0), IngUse("ing-117", 1.0, optional = true))
        ),
        build(
            "rec-iv-11", "Sauce Aubergine (Ndrowa) au Poisson Fumé",
            "Spécialité végétale relevée aux aubergines africaines et maquereau fumé.",
            12, 30, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "balanced"), "mediterranean", Photos.SAUCE_GRAINE_GOMBO,
            listOf(
                "Faire bouillir les aubergines africaines, tomates, oignon et piment pendant 15 min.",
                "Mixer ou écraser au pilon pour obtenir une texture veloutée.",
                "Ajouter le poisson fumé émietté et mijoter 15 min avec un filet d'huile.",
                "Accompagner de riz ou d'igname bouillie."
            ),
            listOf(IngUse("ing-89", 400.0), IngUse("ing-82", 250.0), IngUse("ing-66", 220.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-iv-12", "Sauce Djoumblé (Gombo Sec) Légère",
            "Version épurée de la sauce djoumblé accompagnée de bœuf maigre et riz.",
            15, 40, 3, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "balanced"), "mediterranean", Photos.PLACALI_GOMBO_ALT,
            listOf(
                "Saisir les dés de bœuf avec oignon, ail et concentré de tomate.",
                "Couvrir d'eau et cuire 25 min jusqu'à ce que la viande s'attendrisse.",
                "Ajouter le gombo émincé et le poisson séché en poudre, fouetter 10 min.",
                "Servir chaud avec le riz ou le kabato."
            ),
            listOf(IngUse("ing-78", 380.0), IngUse("ing-88", 250.0), IngUse("ing-83", 40.0), IngUse("ing-66", 210.0), IngUse("ing-22", 1.0), IngUse("ing-109", 1.0), IngUse("ing-105", 1.0, optional = true))
        ),
        build(
            "rec-iv-13", "Kabato de Maïs & Sauce Arachide",
            "Pâte de maïs traditionnelle du nord ivoirien avec une sauce arachide parfumée.",
            15, 35, 3, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian"), "bowl", Photos.SAUCE_ARACHIDE,
            listOf(
                "Préparer la sauce arachide avec tomates, oignon, soumbala et pâte d'arachide diluée.",
                "Laisser épaissir à feu doux 25 min.",
                "Cuire la farine de maïs en pluie dans l'eau bouillante en remuant énergiquement.",
                "Former des boules de kabato et servir nappées de sauce."
            ),
            listOf(IngUse("ing-65", 260.0), IngUse("ing-103", 5.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-111", 1.0, optional = true), IngUse("ing-88", 120.0))
        ),
        build(
            "rec-iv-14", "Attiéké & Poulet Braisé Yopougon",
            "Attiéké moelleux, cuisses de poulet marinées au gingembre et légumes croquants.",
            15, 30, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.ATTIEKE_ALLOCO_POULET,
            listOf(
                "Mariner le poulet avec ail, gingembre, moutarde, citron vert et paprika.",
                "Rôtir au four à 210°C ou au grill 28 min en arrosant de jus.",
                "Réchauffer l'attiéké à la vapeur et préparer la garniture tomate-oignon.",
                "Dresser avec une touche de plantain grillé si souhaité."
            ),
            listOf(IngUse("ing-57", 360.0), IngUse("ing-77", 420.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 15.0), IngUse("ing-110", 1.0), IngUse("ing-101", 1.0), IngUse("ing-113", 1.0, optional = true))
        ),
        build(
            "rec-iv-15", "Choukouya de Poulet d'Abidjan",
            "Morceaux de poulet grillés aux épices, servis avec oignons sautés et attiéké.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.CHOUKOUYA_POULET,
            listOf(
                "Couper le poulet en petits morceaux et mariner avec ail, gingembre, paprika et huile.",
                "Griller à la poêle très chaude ou au four 20 min jusqu'à coloration dorée.",
                "Ajouter les oignons et poivrons émincés en fin de cuisson pour les caraméliser.",
                "Servir chaud avec attiéké ou pain pita."
            ),
            listOf(IngUse("ing-77", 550.0), IngUse("ing-22", 2.0), IngUse("ing-98", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-113", 1.0), IngUse("ing-106", 15.0), IngUse("ing-57", 280.0))
        ),
        build(
            "rec-iv-16", "Choukouya de Bœuf Grillé",
            "Spécialité de grillade ivoirienne fondante et parfumée au piment doux et oignon.",
            15, 28, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.CHOUKOUYA_BOEUF,
            listOf(
                "Couper le bœuf en lamelles, enrober d'huile, ail, gingembre et cube émietté.",
                "Saisir à feu vif puis cuire 20 min à couvert jusqu'à tendreté.",
                "Ajouter les oignons émincés et faire griller 5 min à découvert.",
                "Accompagner d'attiéké chaud."
            ),
            listOf(IngUse("ing-78", 520.0), IngUse("ing-22", 2.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-106", 15.0), IngUse("ing-117", 1.0, optional = true), IngUse("ing-57", 260.0))
        ),
        build(
            "rec-iv-17", "Riz Gras Ivoirien au Poulet",
            "Riz cuit directement dans un bouillon tomaté épicé aux carottes et chou vert.",
            15, 35, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.JOLLOF,
            listOf(
                "Faire dorer le poulet avec oignon, ail et concentré de tomate.",
                "Verser 750 ml d'eau, ajouter carottes en rondelles et chou vert émincé.",
                "Incorporer le riz rincé, couvrir et cuire 22 min à feu doux jusqu'à absorption.",
                "Mélanger délicatement et servir chaud."
            ),
            listOf(IngUse("ing-66", 300.0), IngUse("ing-77", 500.0), IngUse("ing-24", 2.0), IngUse("ing-91", 180.0), IngUse("ing-109", 2.0), IngUse("ing-22", 2.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-iv-18", "Cococha (Haricots Rouges Ivoiriens)",
            "Mijoté économique de haricots rouges crémeux relevés à la tomate et aux oignons.",
            10, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian"), "mediterranean", Photos.SAUCE_ARACHIDE,
            listOf(
                "Faire revenir l'oignon, l'ail et les tomates en dés dans l'huile de palme rouge ou olive.",
                "Ajouter les haricots rouges cuits et un fond d'eau.",
                "Mijoter 18 min en écrasant une petite partie des haricots pour lier la sauce.",
                "Servir avec du riz ou des cubes de plantain."
            ),
            listOf(IngUse("ing-73", 520.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-105", 1.5), IngUse("ing-66", 180.0))
        ),
        build(
            "rec-iv-19", "Alloco Healthy au Four, Avocat & Thon",
            "Version moderne sans friture : plantains rôtis au four avec thon naturel et avocat.",
            10, 20, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.ALLOCO_ALT,
            listOf(
                "Couper les plantains en dés, napper d'un filet d'huile d'olive et rôtir 20 min à 200°C.",
                "Égoutter le thon et l'assaisonner de citron vert et persil.",
                "Couper l'avocat et la tomate en dés.",
                "Assembler dans un bol équilibré."
            ),
            listOf(IngUse("ing-58", 2.0), IngUse("ing-5", 220.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0), IngUse("ing-101", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-iv-20", "Bowl Attiéké, Crevettes & Avocat",
            "Salade fraîche ivoirienne aux crevettes sautées à l'ail, attiéké et mangue.",
            12, 10, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "HIGH",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.ATTIEKE,
            listOf(
                "Réchauffer puis laisser tiédir l'attiéké avec un filet de citron vert.",
                "Saisir les crevettes 4 min à la poêle avec l'ail émincé et l'huile d'olive.",
                "Ajouter dés d'avocat, tomate et concombre dans deux bols.",
                "Garnir de crevettes tièdes et de coriandre."
            ),
            listOf(IngUse("ing-57", 280.0), IngUse("ing-8", 240.0), IngUse("ing-29", 1.0), IngUse("ing-30", 1.0), IngUse("ing-20", 1.0), IngUse("ing-23", 1.0), IngUse("ing-101", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-iv-21", "Bowl Attiéké, Thon & Crudités",
            "Déjeuner express inspiré du garba, revisité version protéinée et légère.",
            8, 5, 1, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "balanced", "quick"), "bowl", Photos.GARBA_ALT,
            listOf(
                "Tiédir l'attiéké 3 min à la vapeur.",
                "Mélanger avec thon égoutté, dés de tomate, concombre et oignon rouge.",
                "Assaisonner de citron vert et d'un filet d'huile d'olive."
            ),
            listOf(IngUse("ing-57", 180.0), IngUse("ing-5", 130.0), IngUse("ing-20", 1.0), IngUse("ing-30", 1.0), IngUse("ing-22", 0.5), IngUse("ing-101", 1.0), IngUse("ing-50", 8.0))
        ),
        build(
            "rec-iv-22", "Gratin d'Igname Léger au Poulet",
            "Version moderne de l'igname fondante, gratinée au four avec blanc de poulet et épinards.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "omelette", Photos.FOUTOU_IGNAME,
            listOf(
                "Cuire l'igname en rondelles 12 min à l'eau salée.",
                "Saisir les dés de poulet avec oignon et épinards 6 min.",
                "Alterner igname et garniture dans un plat, arroser de crème légère et gruyère.",
                "Gratiner 15 min à 190°C."
            ),
            listOf(IngUse("ing-60", 480.0), IngUse("ing-2", 320.0), IngUse("ing-27", 150.0), IngUse("ing-43", 80.0), IngUse("ing-40", 50.0), IngUse("ing-22", 1.0))
        ),
        build(
            "rec-iv-23", "Soupe de Gombo Allégée au Capitaine",
            "Bouillon réconfortant pauvre en lipides, riche en fibres et en protéines de poisson.",
            10, 22, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "mediterranean", Photos.PLACALI_GOMBO,
            listOf(
                "Porter à ébullition 600 ml d'eau avec tomate, oignon et gingembre râpé.",
                "Ajouter les gombos en rondelles et cuire 10 min.",
                "Déposer les pavés de capitaine (tilapia) et laisser pocher 10 min à feu doux.",
                "Terminer par un jus de citron vert."
            ),
            listOf(IngUse("ing-81", 340.0), IngUse("ing-88", 240.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-24", "Igname Bouillie & Sauce Tomate Pimentée",
            "Petit-déjeuner ou dîner simple, économique et rassasiant façon maquis.",
            10, 25, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian"), "mediterranean", Photos.FOUTOU_IGNAME,
            listOf(
                "Peler et couper l'igname en tranches épaisses, cuire 20 min à l'eau salée.",
                "Faire mijoter tomate, oignon, ail et concentré dans un filet d'huile.",
                "Servir l'igname fumante nappée de sauce tomate relevée."
            ),
            listOf(IngUse("ing-60", 420.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-109", 1.0), IngUse("ing-106", 12.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-25", "Purée de Patate Douce & Maquereau Fumé",
            "Mariage doux-fumé ultra-savoureux et riche en oméga-3 et bêta-carotène.",
            10, 20, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.FOUFOU_BANANE,
            listOf(
                "Cuire la patate douce à l'eau ou vapeur 18 min puis écraser avec un filet d'huile d'olive.",
                "Émietter le maquereau fumé tiédi et parsemer d'oignon finement émincé.",
                "Servir avec un quartier de citron vert."
            ),
            listOf(IngUse("ing-16", 420.0), IngUse("ing-82", 200.0), IngUse("ing-22", 0.5), IngUse("ing-50", 8.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-26", "Brochettes de Bœuf à l'Ivoirienne",
            "Brochettes marinées au gingembre, paprika et sésame, servies avec plantain rôti.",
            15, 12, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.SUYA,
            listOf(
                "Couper le bœuf en cubes et mariner 15 min avec gingembre, ail, paprika et huile.",
                "Enfiler sur pics en alternant poivron et oignon.",
                "Saisir 8 à 10 min au grill ou à la poêle.",
                "Servir avec des rondelles de plantain grillées."
            ),
            listOf(IngUse("ing-78", 340.0), IngUse("ing-58", 1.5), IngUse("ing-98", 1.0), IngUse("ing-22", 1.0), IngUse("ing-95", 12.0), IngUse("ing-113", 1.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-iv-27", "Poulet Braisé aux Légumes du Marché",
            "Poulet doré au four sur lit d'aubergines, carottes, courgettes et oignons doux.",
            15, 35, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "mediterranean", Photos.ATTIEKE_KEDJENOU,
            listOf(
                "Disposer carottes, courgettes, aubergine et oignons en morceaux dans un plat.",
                "Déposer les blancs ou cuisses de poulet marinés au gingembre et citron vert.",
                "Enfourner 35 min à 200°C en arrosant de jus."
            ),
            listOf(IngUse("ing-2", 420.0), IngUse("ing-24", 2.0), IngUse("ing-21", 2.0), IngUse("ing-90", 1.0), IngUse("ing-22", 1.0), IngUse("ing-95", 12.0), IngUse("ing-101", 1.0), IngUse("ing-50", 15.0))
        ),
        build(
            "rec-iv-28", "Foufou de Plantain & Poisson Braisé",
            "Bananes plantains écrasées avec un filet d'huile rouge, servies avec tilapia grillé.",
            15, 25, 2, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.FOUFOU_BANANE,
            listOf(
                "Cuire les plantains épluchés 20 min à l'eau puis écraser à chaud avec un filet d'huile de palme rouge.",
                "Griller le tilapia mariné à l'ail, gingembre et citron vert.",
                "Servir avec tomate et oignon émincés."
            ),
            listOf(IngUse("ing-58", 3.0), IngUse("ing-81", 340.0), IngUse("ing-105", 1.0), IngUse("ing-20", 1.0), IngUse("ing-22", 1.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-29", "Poêlée de Manioc, Épinards & Œufs",
            "Recette anti-gaspi nourrissante mêlant manioc fondant, verdure et protéines.",
            10, 20, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "vegetarian", "balanced"), "omelette", Photos.KONTOMIRE,
            listOf(
                "Cuire les dés de manioc 15 min à l'eau bouillante puis égoutter.",
                "Faire revenir oignon, ail et épinards 4 min à la poêle avec le manioc.",
                "Casser les œufs par-dessus et couvrir 4 min pour les cuire mollets."
            ),
            listOf(IngUse("ing-61", 280.0), IngUse("ing-27", 150.0), IngUse("ing-1", 4.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-iv-30", "Attiéké, Avocat & Poulet au Citron Vert",
            "Assiette ivoirienne moderne et protéinée, prête en 20 minutes pour les sportifs.",
            10, 12, 1, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "balanced", "quick"), "bowl", Photos.ATTIEKE_KEDJENOU,
            listOf(
                "Saisir le blanc de poulet émincé avec ail, gingembre et citron vert.",
                "Tiédir l'attiéké 3 min et disposer dans une assiette creuse.",
                "Ajouter poulet doré, dés d'avocat, tomate et coriandre fraîche."
            ),
            listOf(IngUse("ing-57", 170.0), IngUse("ing-2", 160.0), IngUse("ing-29", 0.5), IngUse("ing-20", 1.0), IngUse("ing-101", 1.0), IngUse("ing-95", 8.0), IngUse("ing-50", 8.0))
        )
    )
}
