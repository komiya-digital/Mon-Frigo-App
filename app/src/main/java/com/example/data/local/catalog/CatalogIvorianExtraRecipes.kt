package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 35 additional verified Ivorian recipes (rec-iv-31..rec-iv-65):
 * regional sauces, grills, soups, breakfasts, healthy twists, and budget meals.
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogIvorianExtraRecipes {
    val all: List<BuiltRecipe> = listOf(
        build(
            "rec-iv-31", "Foutou Banane & Sauce N'tro",
            "Purée de plantain pilé servie avec une sauce onctueuse aux aubergines africaines et poisson fumé.",
            20, 40, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.FOUTOU_GRAINE,
            listOf(
                "Cuire les aubergines africaines, tomates, oignon et piment dans l'eau bouillante 15 min puis mixer.",
                "Mijoter la purée avec le maquereau fumé émietté, l'ail et un filet d'huile de palme 20 min.",
                "Cuire les bananes plantains et le manioc à l'eau puis piler jusqu'à obtenir une pâte lisse.",
                "Former des boules de foutou et servir nappées de sauce N'tro bien chaude."
            ),
            listOf(IngUse("ing-58", 2.0), IngUse("ing-59", 2.0), IngUse("ing-61", 250.0), IngUse("ing-89", 300.0), IngUse("ing-82", 240.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-105", 1.5), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-32", "Placali & Sauce Kplala (Feuilles)",
            "Placali tiède accompagné d'une sauce gluante aux feuilles vertes, gombo et crabe.",
            20, 40, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.PLACALI_GOMBO,
            listOf(
                "Ciseler finement les feuilles de manioc et le gombo frais.",
                "Faire revenir oignon, ail, tomates et crabe avec le poisson séché 10 min.",
                "Ajouter les feuilles, le gombo, le bouillon et laisser mijoter 25 min à feu doux.",
                "Délayer le placali dans de l'eau chaude à feu doux jusqu'à texture souple et servir avec la sauce."
            ),
            listOf(IngUse("ing-62", 500.0), IngUse("ing-92", 220.0), IngUse("ing-88", 180.0), IngUse("ing-86", 200.0), IngUse("ing-83", 40.0), IngUse("ing-22", 1.0), IngUse("ing-20", 2.0), IngUse("ing-105", 1.5), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-iv-33", "Sauce Djoumblé au Maquereau Fumé",
            "Sauce traditionnelle au gombo sec et frais, tomatée et parfumée au poisson fumé.",
            15, 35, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.SAUCE_GRAINE_GOMBO,
            listOf(
                "Faire fondre oignon et tomates avec le concentré et une cuillère d'huile rouge.",
                "Ajouter le maquereau fumé nettoyé, le cube bouillon et de l'eau chaude.",
                "Incorporer le gombo émincé finement et laisser épaissir 20 min sans couvrir.",
                "Servir chaud avec du riz cassé cuit à la vapeur."
            ),
            listOf(IngUse("ing-88", 280.0), IngUse("ing-82", 280.0), IngUse("ing-66", 300.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-109", 1.5), IngUse("ing-105", 1.5), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-iv-34", "Sauce Pistache Ivoirienne au Poulet",
            "Ragoût parfumé aux graines de courge moulues (pistache africaine) et morceaux de poulet.",
            20, 40, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "muscle_gain"), "curry", Photos.EGUSI,
            listOf(
                "Dorer le poulet avec oignon, ail et gingembre dans un peu d'huile végétale.",
                "Ajouter tomates concassées et concentré, couvrir d'eau et mijoter 15 min.",
                "Former une pâte avec les graines de courge et un peu d'eau, puis verser par cuillerées dans la sauce.",
                "Laisser mijoter 20 min à feu doux sans trop remuer et servir avec du riz."
            ),
            listOf(IngUse("ing-77", 600.0), IngUse("ing-107", 150.0), IngUse("ing-66", 280.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-109", 1.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-iv-35", "Sauce Graine au Crabe & Poisson Fumé",
            "Version maritime de la sauce graine ivoirienne, riche en goût et réconfortante.",
            20, 45, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.SAUCE_GRAINE_GOMBO,
            listOf(
                "Diluer la pulpe de graines de palme dans de l'eau tiède et filtrer.",
                "Faire bouillir la sauce avec oignon, tomate, ail, bouillon et piment entier.",
                "Ajouter le crabe nettoyé et le maquereau fumé puis mijoter 25 min jusqu'à réduction.",
                "Servir brûlant avec du riz blanc ou du foutou."
            ),
            listOf(IngUse("ing-104", 280.0), IngUse("ing-86", 280.0), IngUse("ing-82", 200.0), IngUse("ing-66", 300.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-117", 1.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-36", "Sauce Feuilles d'Oseille (Dah) au Bœuf",
            "Sauce acidulée typique du nord de la Côte d'Ivoire aux feuilles de dah et pâte d'arachide.",
            20, 45, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.PLACALI_GOMBO_ALT,
            listOf(
                "Faire dorer le bœuf en dés avec oignon, ail et gingembre puis couvrir d'eau.",
                "Blanchir brièvement les feuilles d'oseille pour adoucir leur acidité, puis égoutter.",
                "Ajouter les feuilles, le soumbala et la pâte d'arachide délayée dans la marmite.",
                "Mijoter 25 min jusqu'à séparation légère de l'huile et servir avec du riz ou du kabato."
            ),
            listOf(IngUse("ing-78", 500.0), IngUse("ing-93", 250.0), IngUse("ing-103", 3.0), IngUse("ing-111", 1.0), IngUse("ing-66", 280.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-iv-37", "Sauce Gouagouassou Ivoirienne",
            "Spécialité baoulé associant sauce graine et sauce aubergine avec poulet et poisson.",
            25, 50, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian"), "bowl", Photos.FOUTOU_GRAINE,
            listOf(
                "Cuire les aubergines africaines, tomates et piment puis écraser grossièrement.",
                "Dorer le poulet avec oignon et ail, ajouter la purée d'aubergines et les graines de palme.",
                "Incorporer le maquereau fumé et couvrir d'eau chaude.",
                "Laisser réduire 35 min à feu doux jusqu'à sauce épaisse et nappante."
            ),
            listOf(IngUse("ing-77", 450.0), IngUse("ing-82", 160.0), IngUse("ing-104", 200.0), IngUse("ing-89", 250.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-66", 280.0))
        ),
        build(
            "rec-iv-38", "Tchep Rouge Ivoirien au Poulet",
            "Riz cassé parfumé mijoté dans un bouillon tomaté aux légumes et cuisses de poulet.",
            20, 45, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "MODERN", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.JOLLOF,
            listOf(
                "Faire dorer le poulet puis le réserver. Faire revenir oignon, concentré et tomates dans l'huile.",
                "Ajouter carottes, chou, navet, aubergine, ail et eau chaude; mijoter 20 min.",
                "Retirer les légumes cuits et verser le riz cassé rincé dans le bouillon rouge.",
                "Cuire à couvert à feu très doux 20 min et dresser avec le poulet et les légumes."
            ),
            listOf(IngUse("ing-66", 340.0), IngUse("ing-77", 550.0), IngUse("ing-24", 2.0), IngUse("ing-91", 180.0), IngUse("ing-97", 1.0), IngUse("ing-90", 0.5), IngUse("ing-109", 2.0), IngUse("ing-22", 1.0), IngUse("ing-106", 25.0))
        ),
        build(
            "rec-iv-39", "Attiéké & Maquereau Fumé Express",
            "Assiette rapide et protéinée d'Abidjan : attiéké chaud, maquereau effiloché et crudités croquantes.",
            10, 10, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "quick"), "bowl", Photos.ATTIEKE,
            listOf(
                "Émietter le maquereau fumé en retirant soigneusement les arêtes.",
                "Réchauffer l'attiéké 4 min à la vapeur ou au micro-ondes avec un filet d'eau.",
                "Couper tomates, concombre et oignon en petits dés, arroser de citron vert.",
                "Assembler dans deux bols et parsemer de persil frais et piment selon le goût."
            ),
            listOf(IngUse("ing-57", 340.0), IngUse("ing-82", 200.0), IngUse("ing-20", 2.0), IngUse("ing-30", 0.5), IngUse("ing-22", 0.5), IngUse("ing-101", 1.0), IngUse("ing-116", 10.0))
        ),
        build(
            "rec-iv-40", "Riz à la Sauce Tomate & Sardine/Thon",
            "Plat étudiant économique et savoureux prêt en 20 minutes avec les indispensables du placard.",
            10, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "quick"), "pasta", Photos.JOLLOF_VEG,
            listOf(
                "Cuire le riz basmati dans une casserole d'eau salée 12 min.",
                "Faire revenir l'oignon émincé, l'ail et le concentré de tomate dans un filet d'huile.",
                "Ajouter les tomates concassées, un demi-cube bouillon et le thon égoutté.",
                "Laisser mijoter 6 min et napper généreusement le riz chaud."
            ),
            listOf(IngUse("ing-11", 160.0), IngUse("ing-5", 200.0), IngUse("ing-20", 2.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-106", 15.0), IngUse("ing-117", 0.5))
        ),
        build(
            "rec-iv-41", "Ragoût d'Igname au Bœuf",
            "Mijoté réconfortant de cubes d'igname fondants dans une sauce tomate épicée au bœuf.",
            15, 40, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.FOUTOU_IGNAME,
            listOf(
                "Faire dorer le bœuf en morceaux avec l'oignon, l'ail et le gingembre.",
                "Ajouter le concentré, les tomates mixées, le paprika et de l'eau à hauteur.",
                "Cuire 20 min puis ajouter l'igname pelée et coupée en gros cubes.",
                "Poursuivre 20 min jusqu'à ce que l'igname soit tendre et lie naturellement la sauce."
            ),
            listOf(IngUse("ing-60", 600.0), IngUse("ing-78", 480.0), IngUse("ing-20", 3.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-113", 1.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-iv-42", "Frites d'Igname & Sauce Tomate Épicée",
            "Bâtonnets d'igname croustillants dorés au four ou à la poêle avec condiment frais.",
            15, 25, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "vegetarian"), "toast", Photos.ALLOCO_ALT,
            listOf(
                "Peler et couper l'igname en bâtonnets réguliers, rincer et sécher.",
                "Mélanger avec huile végétale, paprika et sel, puis rôtir 22 min à 210°C.",
                "Préparer une sauce tomate rapide avec oignon, tomate, ail et piment frais.",
                "Servir les frites d'igname bien chaudes avec le condiment."
            ),
            listOf(IngUse("ing-60", 480.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-106", 20.0), IngUse("ing-113", 1.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-43", "Ragoût de Manioc aux Crevettes & Gombo",
            "Mijoté côtier délicat mariant manioc fondant, crevettes et gombo parfumé au citron vert.",
            15, 30, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy"), "shrimp", Photos.PLACALI_GOMBO,
            listOf(
                "Cuire le manioc en dés dans un bouillon léger parfumé à l'ail et au gingembre 15 min.",
                "Ajouter tomates, oignon et gombo tranché, puis mijoter 10 min.",
                "Incorporer les crevettes décortiquées et cuire encore 5 min.",
                "Finir avec un jus de citron vert et de la coriandre fraîche."
            ),
            listOf(IngUse("ing-61", 400.0), IngUse("ing-8", 320.0), IngUse("ing-88", 180.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-101", 1.0), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-iv-44", "Tô de Maïs & Sauce Gombo Légère",
            "Pâte de farine de maïs douce accompagnée d'une sauce gombo allégée au tilapia.",
            15, 30, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "healthy"), "bowl", Photos.SAUCE_GRAINE_GOMBO,
            listOf(
                "Faire cuire le gombo émincé avec tomate, oignon et soumbala 12 min.",
                "Ajouter les morceaux de tilapia et laisser pocher 10 min à feu doux.",
                "Délayer la farine de maïs dans de l'eau froide puis verser dans de l'eau bouillante en remuant.",
                "Cuire 8 min jusqu'à consistance ferme et servir avec la sauce chaude."
            ),
            listOf(IngUse("ing-65", 220.0), IngUse("ing-88", 250.0), IngUse("ing-81", 320.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-111", 1.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-iv-45", "Soupe du Pêcheur de Grand-Bassam",
            "Bouillon clair épicé au gingembre, poisson capitaine et légumes frais.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy", "weight_loss"), "bowl", Photos.PEPPER_SOUP,
            listOf(
                "Faire infuser ail, gingembre, oignon et tomates concassées dans 1 litre d'eau.",
                "Ajouter les carottes en rondelles et le gombo entier, cuire 10 min.",
                "Déposer les darnes de tilapia et laisser mijoter 12 min sans remuer brutalement.",
                "Relever avec jus de citron vert, persil et piment selon envie."
            ),
            listOf(IngUse("ing-81", 450.0), IngUse("ing-20", 3.0), IngUse("ing-24", 2.0), IngUse("ing-88", 120.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 20.0), IngUse("ing-101", 1.0), IngUse("ing-116", 10.0))
        ),
        build(
            "rec-iv-46", "Kedjenou de Légumes & Pois Chiches",
            "Version végétale et healthy du célèbre kedjenou, mijotée à l'étouffée sans huile ajoutée.",
            15, 30, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "vegetarian", "healthy", "weight_loss"), "mediterranean", Photos.KEDJENOU,
            listOf(
                "Couper aubergine africaine, carotte, courgette, tomates et oignon en morceaux.",
                "Déposer en cocotte avec les pois chiches, l'ail, le gingembre râpé et le curcuma.",
                "Couvrir hermétiquement et laisser cuire 28 min à feu moyen en secouant la cocotte.",
                "Servir chaud avec du fonio ou de l'attiéké."
            ),
            listOf(IngUse("ing-53", 300.0), IngUse("ing-89", 220.0), IngUse("ing-21", 1.0), IngUse("ing-24", 2.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-114", 1.0))
        ),
        build(
            "rec-iv-47", "Kedjenou de Lapin aux Épices Douces",
            "Plat de fête ivoirien : lapin fondant mijoté dans son jus aromatique.",
            20, 50, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "HIGH",
            listOf("african", "ivorian", "muscle_gain"), "mediterranean", Photos.KEDJENOU_POULET,
            listOf(
                "Couper le lapin en morceaux et mélanger avec ail, gingembre, oignon et tomates.",
                "Ajouter aubergines africaines, bouillon et piment entier dans une cocotte lourde.",
                "Cuire à couvert à feu doux 50 min en secouant régulièrement sans ajouter d'eau.",
                "Servir bien chaud avec de l'attiéké vapeur."
            ),
            listOf(IngUse("ing-80", 700.0), IngUse("ing-57", 360.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.5), IngUse("ing-89", 200.0), IngUse("ing-23", 3.0), IngUse("ing-95", 20.0), IngUse("ing-117", 1.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-iv-48", "Bouillie de Mil au Lait & Banane",
            "Petit-déjeuner traditionnel énergétique et réconfortant pour démarrer la journée.",
            5, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian", "quick", "breakfast"), "oats", Photos.THIERE_MIL,
            listOf(
                "Délayer la semoule de mil dans un peu d'eau froide pour éviter les grumeaux.",
                "Verser dans le lait tiède avec une pincée de gingembre râpé et cuire 10 min en remuant.",
                "Sucrer légèrement au miel hors du feu.",
                "Garnir de rondelles de banane fraîche avant de servir."
            ),
            listOf(IngUse("ing-64", 100.0), IngUse("ing-46", 400.0), IngUse("ing-35", 1.0), IngUse("ing-56", 1.5), IngUse("ing-95", 5.0))
        ),
        build(
            "rec-iv-49", "Bouillie de Maïs & Pâte d'Arachide",
            "Petit-déjeuner local crémeux riche en glucides complexes et lipides sains.",
            5, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian", "quick", "breakfast"), "oats", Photos.THIERE_MIL,
            listOf(
                "Délayer la farine de maïs dans de l'eau froide puis verser dans 500 ml d'eau frémissante.",
                "Remuer constamment 10 min à feu doux jusqu'à épaississement.",
                "Incorporer la pâte d'arachide et le miel, bien lisser.",
                "Servir chaud dans deux bols."
            ),
            listOf(IngUse("ing-65", 100.0), IngUse("ing-103", 2.0), IngUse("ing-56", 1.5), IngUse("ing-46", 150.0))
        ),
        build(
            "rec-iv-50", "Salade d'Attiéké, Mangue & Crevettes",
            "Assiette fraîcheur d'Abidjan : sucré-salé équilibré et riche en protéines maigres.",
            15, 5, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy", "quick", "weight_loss"), "salad", Photos.ATTIEKE_ALLOCO_POULET,
            listOf(
                "Saisir les crevettes 3 min à la poêle avec ail et zeste de citron vert.",
                "Tiédir l'attiéké et laisser refroidir 5 min dans un grand saladier.",
                "Ajouter mangue en dés, concombre, avocat et coriandre ciselée.",
                "Arroser de jus de citron vert et d'un filet d'huile d'olive avant de servir."
            ),
            listOf(IngUse("ing-57", 220.0), IngUse("ing-8", 240.0), IngUse("ing-100", 1.0), IngUse("ing-29", 0.5), IngUse("ing-30", 0.5), IngUse("ing-101", 1.0), IngUse("ing-50", 10.0), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-iv-51", "Beignets de Plantain & Œufs Brouillés",
            "Brunch ivoirien salé-sucré rapide, sans friture lourde, prêt en 20 minutes.",
            10, 10, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "vegetarian", "quick", "breakfast"), "frittata", Photos.ALLOCO,
            listOf(
                "Écraser une banane plantain bien mûre avec un œuf et un peu de farine de maïs.",
                "Cuire des petites galettes dorées 3 min par face à la poêle légèrement huilée.",
                "Brouiller les œufs restants avec oignon émincé et tomate en dés.",
                "Servir les galettes tièdes avec les œufs brouillés."
            ),
            listOf(IngUse("ing-58", 2.0), IngUse("ing-1", 4.0), IngUse("ing-65", 40.0), IngUse("ing-20", 1.0), IngUse("ing-22", 0.5), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-iv-52", "Poulet Yassa Revisité à l'Ivoirienne",
            "Cuisses de poulet marinées au citron vert et moutarde, servies sur attiéké tiède.",
            20, 30, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.YASSA_POULET,
            listOf(
                "Mariner le poulet avec moutarde, jus de citron vert, ail et gingembre 20 min.",
                "Saisir les morceaux puis faire fondre les oignons émincés avec la marinade.",
                "Couvrir et laisser mijoter 20 min à feu doux.",
                "Servir nappé de sauce aux oignons sur de l'attiéké vapeur."
            ),
            listOf(IngUse("ing-77", 600.0), IngUse("ing-57", 360.0), IngUse("ing-22", 3.0), IngUse("ing-101", 2.0), IngUse("ing-110", 2.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-iv-53", "Cococha Épicé au Maquereau Fumé",
            "Haricots rouges mijotés à l'huile de palme légère, tomates et maquereau fumé.",
            10, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "balanced"), "bowl", Photos.WAAKYE,
            listOf(
                "Faire revenir l'oignon, l'ail et les tomates concassées dans l'huile de palme.",
                "Ajouter les haricots rouges égouttés, le paprika et un verre d'eau.",
                "Incorporer le maquereau fumé émietté et mijoter 15 min à feu doux.",
                "Servir avec du riz ou de l'alloco."
            ),
            listOf(IngUse("ing-73", 450.0), IngUse("ing-82", 180.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-105", 1.0), IngUse("ing-113", 1.0))
        ),
        build(
            "rec-iv-54", "Kédjénou de Thon Frais & Patate Douce",
            "Variante iodée et healthy du kédjénou accompagnée de cubes de patate douce fondante.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy", "muscle_gain"), "mediterranean", Photos.KEDJENOU_POISSON,
            listOf(
                "Déposer tomates, oignon, aubergine, ail, gingembre et patate douce en cocotte.",
                "Assaisonner de paprika et bouillon puis cuire 15 min à couvert.",
                "Ajouter les dés de thon frais et poursuivre 10 min à feu doux.",
                "Finir avec un filet de citron vert et du persil frais."
            ),
            listOf(IngUse("ing-84", 420.0), IngUse("ing-16", 350.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-89", 150.0), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-101", 1.0), IngUse("ing-116", 10.0))
        ),
        build(
            "rec-iv-55", "Porridge de Fonio Ivoirien à l'Ananas",
            "Bol matinal léger sans gluten mêlant fonio chaud, lait de coco et ananas frais.",
            5, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "healthy", "vegetarian", "quick", "breakfast"), "oats", Photos.THIERE_MIL,
            listOf(
                "Rincer le fonio puis le cuire 10 min dans l'eau et le lait de coco en remuant.",
                "Ajouter une pointe de miel et laisser gonfler 3 min hors du feu.",
                "Couper l'ananas frais en petits cubes.",
                "Dresser tiède avec l'ananas et la noix de coco râpée."
            ),
            listOf(IngUse("ing-63", 110.0), IngUse("ing-54", 150.0), IngUse("ing-102", 160.0), IngUse("ing-56", 1.0), IngUse("ing-118", 15.0))
        ),
        build(
            "rec-iv-56", "Brochettes de Poulet Choukouya Express",
            "Aiguillettes de poulet marinées aux épices grillées, prêtes à la poêle en 20 min.",
            10, 12, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "quick", "muscle_gain", "weight_loss"), "turkey", Photos.CHOUKOUYA_POULET,
            listOf(
                "Couper le blanc de poulet en lanières et enrober de paprika, cumin, ail et gingembre.",
                "Ajouter un filet d'huile et saisir à feu vif 6 min jusqu'à belle coloration.",
                "Faire fondre l'oignon émincé et le poivron en lamelles dans la même poêle 4 min.",
                "Servir avec un quartier de citron vert."
            ),
            listOf(IngUse("ing-2", 340.0), IngUse("ing-22", 1.0), IngUse("ing-98", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-113", 1.0), IngUse("ing-112", 1.0), IngUse("ing-106", 10.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-57", "Foutou d'Igname & Sauce Arachide Légère",
            "Classique du centre ivoirien allégé en matières grasses, riche en protéines végétales et poulet.",
            20, 40, 4, "MEDIUM", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "curry", Photos.SAUCE_ARACHIDE_RIZ,
            listOf(
                "Faire cuire l'igname à l'eau puis piler ou écraser finement.",
                "Dorer le poulet avec oignon, ail et concentré de tomate.",
                "Ajouter la pâte d'arachide délayée dans l'eau chaude et mijoter 25 min.",
                "Servir le foutou avec la sauce onctueuse."
            ),
            listOf(IngUse("ing-60", 600.0), IngUse("ing-2", 420.0), IngUse("ing-103", 3.5), IngUse("ing-20", 2.0), IngUse("ing-109", 1.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-iv-58", "Riz Gras aux Haricots Niébé & Légumes",
            "Riz tomaté économique enrichi aux niébé et légumes du marché pour un repas complet.",
            15, 30, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "vegetarian", "healthy"), "bowl", Photos.WAAKYE,
            listOf(
                "Faire revenir oignon, ail, poivron et concentré de tomate dans l'huile végétale.",
                "Ajouter tomates fraîches, carottes en dés, paprika et eau chaude.",
                "Verser le riz cassé et les haricots niébé, couvrir et cuire 20 min à feu doux.",
                "Servir chaud parsemé de coriandre fraîche."
            ),
            listOf(IngUse("ing-66", 280.0), IngUse("ing-72", 260.0), IngUse("ing-24", 2.0), IngUse("ing-26", 1.0), IngUse("ing-20", 2.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-106", 15.0), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-iv-59", "Poisson Braisé Sauce Oignon & Plantain Rôti",
            "Tilapia entier grillé accompagné d'oignons caramélisés et plantains rôtis au four.",
            15, 30, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy", "muscle_gain"), "bowl", Photos.POISSON_BRAISE,
            listOf(
                "Entailler et mariner le tilapia avec ail, gingembre, citron vert et paprika.",
                "Disposer sur plaque avec des rondelles de plantain mûr légèrement huilées et rôtir 25 min à 200°C.",
                "Faire fondre l'oignon émincé avec un filet d'huile et la tomate en dés.",
                "Servir le poisson nappé de sauce oignon avec le plantain doré."
            ),
            listOf(IngUse("ing-81", 440.0), IngUse("ing-58", 2.0), IngUse("ing-22", 2.0), IngUse("ing-20", 2.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-101", 1.0), IngUse("ing-106", 15.0), IngUse("ing-113", 1.0))
        ),
        build(
            "rec-iv-60", "Gari Foto Ivoirien aux Œufs & Tomates",
            "Classique express des petits budgets : semoule de manioc réhydratée dans une sauce tomate œufs.",
            10, 12, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "TRADITIONAL", "LOW",
            listOf("african", "ivorian", "vegetarian", "quick"), "omelette", Photos.ATTIEKE,
            listOf(
                "Faire revenir oignon, tomate fraîche, poivron vert et concentré de tomate.",
                "Casser les œufs dans la sauce et remuer pour les brouiller légèrement.",
                "Humidifier le gari avec quelques cuillères d'eau puis l'incorporer hors du feu.",
                "Mélanger vivement 2 min pour bien enrober les grains et servir tiède."
            ),
            listOf(IngUse("ing-76", 160.0), IngUse("ing-1", 4.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-98", 1.0), IngUse("ing-109", 1.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-iv-61", "Sauce Tomate Fraîche au Capitaine & Riz",
            "Mijoté léger quotidien : darnes de capitaine dans une sauce tomate maison parfumée.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy", "balanced"), "bowl", Photos.KEDJENOU_POISSON,
            listOf(
                "Cuire le riz basmati à la vapeur 12 min.",
                "Mixer tomates fraîches, oignon, ail et gingembre puis réduire 12 min à la poêle.",
                "Déposer le tilapia dans la sauce et mijoter à couvert 10 min.",
                "Parsemer de persil frais et servir sur le riz."
            ),
            listOf(IngUse("ing-81", 450.0), IngUse("ing-11", 210.0), IngUse("ing-20", 4.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-106", 15.0), IngUse("ing-116", 10.0))
        ),
        build(
            "rec-iv-62", "Poêlée de Banane Plantain Verte & Bœuf",
            "Plat rustique savoureux mêlant plantain vert fondant, lamelles de bœuf et poivrons.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "MEDIUM",
            listOf("african", "ivorian", "balanced"), "wok", Photos.POULET_DG,
            listOf(
                "Saisir le bœuf émincé avec ail, gingembre et sauce soja puis réserver.",
                "Précuire les rondelles de plantain vert 8 min à la vapeur.",
                "Dorer plantain, oignon et poivrons à la poêle 8 min.",
                "Remettre le bœuf, mélanger avec une touche de paprika et servir chaud."
            ),
            listOf(IngUse("ing-59", 3.0), IngUse("ing-78", 380.0), IngUse("ing-26", 1.0), IngUse("ing-98", 1.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-51", 15.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-iv-63", "Gratin de Patate Douce & Thon Épicé",
            "Version moderne et protéinée avec des ingrédients courants du placard et du marché.",
            15, 25, 3, "EASY", "Côte d'Ivoire", "IVORIAN", "MODERN", "LOW",
            listOf("african", "ivorian", "healthy", "muscle_gain"), "frittata", Photos.FRITTATA,
            listOf(
                "Cuire les patates douces en rondelles à la vapeur 12 min puis écraser grossièrement.",
                "Mélanger le thon égoutté avec tomate en dés, oignon, œuf battu et cumin.",
                "Monter dans un plat : base thon épicé, purée de patate douce et peu de gruyère.",
                "Gratiner 15 min à 195°C jusqu'à coloration dorée."
            ),
            listOf(IngUse("ing-16", 480.0), IngUse("ing-5", 260.0), IngUse("ing-1", 2.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-40", 40.0), IngUse("ing-112", 1.0))
        ),
        build(
            "rec-iv-64", "Salade Tiède d'Igname, Avocat & Œufs",
            "Déjeuner végétarien rassasiant combinant igname tiède, avocat crémeux et vinaigrette citronnée.",
            15, 15, 2, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "LOW",
            listOf("african", "ivorian", "vegetarian", "healthy"), "salad", Photos.QUINOA_SALAD,
            listOf(
                "Cuire l'igname en cubes à la vapeur 15 min et les œufs durs 9 min.",
                "Couper l'avocat, les tomates et le concombre en cubes.",
                "Disposer sur un lit de laitue avec l'igname tiède et les œufs coupés en deux.",
                "Arroser d'huile d'olive, jus de citron vert et persil ciselé."
            ),
            listOf(IngUse("ing-60", 280.0), IngUse("ing-1", 3.0), IngUse("ing-29", 1.0), IngUse("ing-20", 2.0), IngUse("ing-30", 0.5), IngUse("ing-99", 80.0), IngUse("ing-50", 12.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-iv-65", "Soupe Épinards (Feuilles), Arachide & Poulet",
            "Sauce épaisse parfumée à l'arachide et aux épinards frais inspirée des foyers ivoiriens.",
            15, 30, 4, "EASY", "Côte d'Ivoire", "IVORIAN", "HEALTHY", "MEDIUM",
            listOf("african", "ivorian", "healthy", "muscle_gain"), "curry", Photos.NDOLE,
            listOf(
                "Saisir le blanc de poulet coupé en morceaux avec oignon, ail et gingembre.",
                "Ajouter la tomate concassée, un peu d'eau et la pâte d'arachide délayée.",
                "Mijoter 15 min puis incorporer les épinards frais hachés.",
                "Cuire encore 6 min et servir chaud avec du riz complet ou de l'igname."
            ),
            listOf(IngUse("ing-2", 520.0), IngUse("ing-27", 300.0), IngUse("ing-103", 3.0), IngUse("ing-11", 260.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0))
        )
    )
}
