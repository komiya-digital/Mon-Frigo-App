package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 35 additional verified West & Central African recipes (rec-wa-31..rec-wa-65):
 * Senegal, Mali, Ghana, Nigeria, Benin, Togo, Cameroon, Guinea, Burkina Faso, Congo.
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogWestAfricanExtraRecipes {
    val all: List<BuiltRecipe> = listOf(
        build(
            "rec-wa-31", "Thieboudienne Rouge Express au Thon",
            "Version rapide du célèbre riz sénégalais au poisson, légumes fondants et concentré de tomate.",
            15, 35, 4, "EASY", "Sénégal", "WEST_AFRICAN", "MODERN", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.THIEBOUDIENNE,
            listOf(
                "Faire revenir oignon, ail, concentré de tomate et paprika dans l'huile.",
                "Ajouter carottes, chou, navet et eau chaude; mijoter 18 min.",
                "Déposer le thon frais 6 min puis retirer légumes et poisson.",
                "Cuire le riz cassé dans le bouillon tomaté et servir joliment dressé."
            ),
            listOf(IngUse("ing-66", 340.0), IngUse("ing-84", 440.0), IngUse("ing-24", 2.0), IngUse("ing-91", 180.0), IngUse("ing-97", 1.0), IngUse("ing-109", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-wa-32", "Thiebou Yapp (Riz au Bœuf Sénégalais)",
            "Riz parfumé cuit dans un bouillon doré d'oignons caramélisés et bœuf tendre.",
            20, 50, 4, "MEDIUM", "Sénégal", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.THIEBOUDIENNE_ALT,
            listOf(
                "Dorer longuement les morceaux de bœuf avec oignons, ail, moutarde et bouillon.",
                "Couvrir d'eau chaude avec les carottes et laisser mijoter 30 min.",
                "Retirer la viande et cuire le riz cassé 18 min dans le bouillon parfumé.",
                "Servir le riz garni du bœuf, des carottes et d'un trait de citron vert."
            ),
            listOf(IngUse("ing-66", 340.0), IngUse("ing-78", 520.0), IngUse("ing-22", 2.5), IngUse("ing-24", 2.0), IngUse("ing-110", 1.5), IngUse("ing-23", 2.0), IngUse("ing-106", 20.0), IngUse("ing-117", 1.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-wa-33", "Yassa de Poisson au Citron Vert",
            "Variante marine du yassa sénégalais : tilapia mariné aux oignons caramélisés et moutarde.",
            20, 25, 3, "EASY", "Sénégal", "WEST_AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "west_african", "healthy", "muscle_gain"), "bowl", Photos.YASSA_POULET_ALT,
            listOf(
                "Mariner le tilapia avec jus de citron vert, ail et moutarde 15 min.",
                "Dorer le poisson rapidement puis réserver.",
                "Faire compoter les oignons émincés avec la marinade 15 min.",
                "Napper le poisson de sauce et servir avec du riz basmati."
            ),
            listOf(IngUse("ing-81", 460.0), IngUse("ing-11", 210.0), IngUse("ing-22", 3.0), IngUse("ing-101", 2.0), IngUse("ing-110", 2.0), IngUse("ing-23", 2.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-34", "Soupou Kandia (Gombo Sénégalais au Poisson)",
            "Sauce épaisse au gombo, poisson fumé et légumes fondants servie sur riz cassé.",
            20, 40, 4, "MEDIUM", "Sénégal", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "bowl", Photos.SAUCE_GRAINE_GOMBO,
            listOf(
                "Faire bouillir le gombo coupé très fin avec eau, oignon et tomates jusqu'à texture veloutée.",
                "Ajouter l'huile de palme rouge, le maquereau fumé et les crevettes.",
                "Mijoter 20 min à feu doux en remuant souvent.",
                "Servir chaud avec du riz blanc cassé."
            ),
            listOf(IngUse("ing-88", 350.0), IngUse("ing-82", 240.0), IngUse("ing-8", 160.0), IngUse("ing-66", 300.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-105", 2.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-35", "Mafé Végétarien aux Pois Chiches & Patate Douce",
            "Ragoût sénégalo-malien onctueux à la pâte d'arachide, sans viande, riche en fibres.",
            15, 30, 4, "EASY", "Mali / Sénégal", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "curry", Photos.MAFE,
            listOf(
                "Faire revenir oignon, ail, gingembre et concentré de tomate.",
                "Ajouter carottes, patate douce en cubes, pois chiches et eau chaude.",
                "Incorporer la pâte d'arachide délayée et mijoter 20 min.",
                "Servir avec du riz ou du fonio chaud."
            ),
            listOf(IngUse("ing-53", 320.0), IngUse("ing-16", 380.0), IngUse("ing-24", 2.0), IngUse("ing-103", 3.5), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-63", 200.0))
        ),
        build(
            "rec-wa-36", "Mafé d'Agneau Traditionnel",
            "Épaule d'agneau fondante mijotée dans une sauce riche à l'arachide, patate douce et carottes.",
            20, 55, 4, "MEDIUM", "Mali", "WEST_AFRICAN", "TRADITIONAL", "HIGH",
            listOf("african", "west_african"), "curry", Photos.MAFE,
            listOf(
                "Saisir les morceaux d'agneau avec l'oignon émincé et l'ail.",
                "Ajouter le concentré de tomate et mouiller d'eau chaude; cuire 25 min.",
                "Incorporer la pâte d'arachide, la patate douce et les carottes.",
                "Mijoter 30 min à feu doux jusqu'à ce que la sauce nappe la cuillère."
            ),
            listOf(IngUse("ing-79", 600.0), IngUse("ing-103", 4.0), IngUse("ing-16", 300.0), IngUse("ing-24", 2.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.5), IngUse("ing-23", 2.0), IngUse("ing-66", 300.0))
        ),
        build(
            "rec-wa-37", "Fakoye Malien au Bœuf",
            "Ragoût malien aromatique servi sur du riz, parfumé au cumin et herbes vertes.",
            20, 45, 4, "MEDIUM", "Mali", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "bowl", Photos.CHOUKOUYA_BOEUF,
            listOf(
                "Faire dorer le bœuf en petits morceaux avec oignon et ail.",
                "Ajouter cumin, bouillon, coriandre hachée et épinards finement ciselés.",
                "Couvrir d'eau et laisser réduire 35 min jusqu'à sauce sombre et parfumée.",
                "Servir chaud avec du riz blanc cuit à la vapeur."
            ),
            listOf(IngUse("ing-78", 520.0), IngUse("ing-27", 200.0), IngUse("ing-115", 20.0), IngUse("ing-112", 1.5), IngUse("ing-22", 1.5), IngUse("ing-23", 2.0), IngUse("ing-66", 300.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-38", "Tiguadèguè Na (Sauce Arachide Malienne)",
            "Plat familial incontournable au poulet mijoté dans une sauce arachide tomate douce.",
            15, 40, 4, "EASY", "Mali", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "curry", Photos.SAUCE_ARACHIDE,
            listOf(
                "Dorer le poulet avec oignon, ail et concentré de tomate.",
                "Ajouter la pâte d'arachide diluée et les pommes de terre en dés.",
                "Laisser mijoter 30 min en remuant régulièrement pour ne pas accrocher.",
                "Servir sur du riz chaud."
            ),
            listOf(IngUse("ing-77", 580.0), IngUse("ing-103", 3.5), IngUse("ing-12", 300.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-66", 280.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-39", "Couscous de Fonio au Poulet & Légumes",
            "Plat léger et digeste de Guinée et du Mali mariant fonio vapeur et poulet rôti.",
            15, 25, 3, "EASY", "Guinée / Mali", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "healthy", "balanced"), "bowl", Photos.THIERE_MIL,
            listOf(
                "Cuire le fonio à la vapeur 12 min en l'égrenant à mi-cuisson.",
                "Saisir le poulet en dés avec ail, gingembre et curcuma.",
                "Ajouter carottes et courgettes en brunoise puis cuire 10 min.",
                "Servir le fonio garni du poulet et des légumes."
            ),
            listOf(IngUse("ing-63", 210.0), IngUse("ing-2", 360.0), IngUse("ing-24", 2.0), IngUse("ing-21", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-114", 1.0), IngUse("ing-50", 12.0))
        ),
        build(
            "rec-wa-40", "Dambou (Couscous de Mil aux Épinards)",
            "Recette sahélienne nutritive combinant mil vapeur, feuilles vertes et huile d'arachide.",
            15, 25, 3, "EASY", "Niger / Burkina", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "salad", Photos.THIERE_MIL,
            listOf(
                "Humidifier la semoule de mil et la cuire 15 min à la vapeur.",
                "Hacher finement les épinards frais et l'oignon, incorporer dans le couscous.",
                "Poursuivre la cuisson vapeur 10 min.",
                "Assaisonner d'huile végétale, jus de citron et piment doux."
            ),
            listOf(IngUse("ing-64", 240.0), IngUse("ing-27", 250.0), IngUse("ing-22", 1.0), IngUse("ing-36", 1.0), IngUse("ing-106", 18.0), IngUse("ing-117", 0.5))
        ),
        build(
            "rec-wa-41", "Riz Jollof Ghanéen au Poulet & Plantain",
            "Riz basmati cuit au bouillon tomate fumé accompagné de poulet épicé et alloco.",
            20, 40, 4, "MEDIUM", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "bowl", Photos.JOLLOF_GHANA,
            listOf(
                "Mixer tomates, poivron rouge, oignon, ail et gingembre puis réduire 15 min avec concentré.",
                "Faire dorer le poulet assaisonné au curry doux et paprika.",
                "Verser le riz basmati dans la sauce tomate, couvrir et cuire 20 min à feu très doux.",
                "Servir avec le poulet et des cubes de plantain dorés."
            ),
            listOf(IngUse("ing-11", 320.0), IngUse("ing-77", 520.0), IngUse("ing-58", 2.0), IngUse("ing-20", 3.0), IngUse("ing-26", 1.0), IngUse("ing-109", 2.0), IngUse("ing-22", 1.0), IngUse("ing-55", 1.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-wa-42", "Red-Red Ghanéen (Niébé & Plantain)",
            "Ragoût ghanéen économique de haricots niébé à l'huile rouge servi avec kelewele.",
            15, 25, 3, "EASY", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "bowl", Photos.KELEWELE,
            listOf(
                "Faire revenir oignon, ail, gingembre et tomates dans l'huile de palme rouge.",
                "Ajouter les haricots niébé cuits et écraser une petite portion pour épaissir la sauce.",
                "Dorer les cubes de banane plantain mûre épicés au gingembre.",
                "Servir le ragoût bien chaud avec le plantain."
            ),
            listOf(IngUse("ing-72", 450.0), IngUse("ing-58", 2.5), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-105", 1.5), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-43", "Waakye Express (Riz & Haricots Niébé)",
            "Classique ghanéen rassasiant mariant riz, niébé, œufs durs et sauce tomate épicée.",
            10, 25, 4, "EASY", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.WAAKYE,
            listOf(
                "Cuire le riz cassé avec les haricots niébé déjà cuits et un demi-cube bouillon.",
                "Préparer les œufs durs 9 min.",
                "Mijoter rapidement tomate, oignon, ail et concentré pour la sauce d'accompagnement.",
                "Servir le waakye avec les œufs coupés et la sauce."
            ),
            listOf(IngUse("ing-66", 280.0), IngUse("ing-72", 260.0), IngUse("ing-1", 4.0), IngUse("ing-20", 2.0), IngUse("ing-109", 1.0), IngUse("ing-22", 1.0), IngUse("ing-106", 12.0), IngUse("ing-117", 0.5))
        ),
        build(
            "rec-wa-44", "Kontomire aux Épinards, Egusi & Poisson",
            "Version rapide du ragoût ghanéen Kontomire préparé avec épinards frais et graines de courge.",
            15, 30, 4, "EASY", "Ghana", "WEST_AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "west_african", "healthy", "muscle_gain"), "curry", Photos.KONTOMIRE,
            listOf(
                "Faire revenir oignon, tomates et ail dans un filet d'huile de palme.",
                "Verser les graines de courge mixées avec un peu d'eau et cuire 10 min.",
                "Ajouter les épinards hachés et le maquereau fumé émietté.",
                "Mijoter 12 min et servir avec de l'igname bouillie."
            ),
            listOf(IngUse("ing-27", 350.0), IngUse("ing-107", 100.0), IngUse("ing-82", 220.0), IngUse("ing-60", 400.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-105", 1.5))
        ),
        build(
            "rec-wa-45", "Banku & Tilapia Grillé Pimenté",
            "Pâte de maïs fermentée inspirée du Ghana avec tilapia grillé et condiment tomate-oignon.",
            15, 30, 2, "MEDIUM", "Ghana", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.BANKU,
            listOf(
                "Mariner le tilapia avec gingembre, ail, citron vert et piment puis griller 20 min.",
                "Cuire la farine de maïs dans l'eau bouillante en travaillant vivement jusqu'à boule lisse.",
                "Préparer un condiment cru avec tomate, oignon et piment.",
                "Servir chaud le banku avec le poisson et la sauce."
            ),
            listOf(IngUse("ing-65", 200.0), IngUse("ing-81", 400.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-23", 2.0), IngUse("ing-101", 1.0), IngUse("ing-94", 1.0, optional = true))
        ),
        build(
            "rec-wa-46", "Kelewele Bowls (Plantain Épicé & Avocat)",
            "Bananes plantains épicées au gingembre rôties avec avocat, niébé et coriandre.",
            10, 20, 2, "EASY", "Ghana", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "salad", Photos.KELEWELE,
            listOf(
                "Enrober les cubes de plantain mûr de gingembre râpé, paprika, ail et huile.",
                "Rôtir 18 min au four à 210°C jusqu'à bords caramélisés.",
                "Tiédir les haricots niébé avec un trait de citron vert.",
                "Dresser dans deux bols avec avocat en tranches et tomates."
            ),
            listOf(IngUse("ing-58", 2.5), IngUse("ing-72", 220.0), IngUse("ing-29", 1.0), IngUse("ing-20", 2.0), IngUse("ing-95", 15.0), IngUse("ing-113", 1.0), IngUse("ing-106", 12.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-wa-47", "Soupe Egusi Nigériane au Poulet",
            "Soupe riche aux graines de courge moulues, épinards frais et poulet tendre.",
            20, 35, 4, "MEDIUM", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "muscle_gain"), "curry", Photos.EGUSI,
            listOf(
                "Faire cuire le poulet avec oignon, ail et cube bouillon 15 min.",
                "Incorporer la pâte de graines de courge et laisser coaguler en petits grumeaux 10 min.",
                "Ajouter l'huile de palme rouge, le poivron et les épinards hachés.",
                "Mijoter 10 min et servir avec du riz ou du foutou."
            ),
            listOf(IngUse("ing-107", 160.0), IngUse("ing-77", 540.0), IngUse("ing-27", 220.0), IngUse("ing-26", 1.0), IngUse("ing-22", 1.0), IngUse("ing-105", 1.5), IngUse("ing-117", 1.0), IngUse("ing-60", 350.0))
        ),
        build(
            "rec-wa-48", "Soupe Ogbono au Bœuf & Épinards",
            "Sauce traditionnelle nigériane liée aux graines de mangue sauvage (ogbono).",
            15, 35, 4, "MEDIUM", "Nigeria", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "bowl", Photos.OGBONO,
            listOf(
                "Mijoter les morceaux de bœuf avec oignon, ail et bouillon jusqu'à tendreté.",
                "Dissoudre les graines d'ogbono moulues dans l'huile de palme tiède.",
                "Verser dans le bouillon frémissant et laisser épaissir 10 min.",
                "Ajouter les épinards frais et le maquereau fumé pour 5 min supplémentaires."
            ),
            listOf(IngUse("ing-119", 90.0), IngUse("ing-78", 480.0), IngUse("ing-82", 120.0), IngUse("ing-27", 180.0), IngUse("ing-22", 1.0), IngUse("ing-105", 2.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-49", "Moi-Moi au Four (Flan de Niébé Protéiné)",
            "Terrine salée nigériane aux haricots niébé, poivron rouge et œufs durs.",
            20, 40, 4, "MEDIUM", "Nigeria", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "frittata", Photos.MOI_MOI,
            listOf(
                "Mixer les haricots niébé avec poivron rouge, oignon, tomate, huile et bouillon.",
                "Verser dans des ramequins légèrement huilés et insérer un quartier d'œuf dur.",
                "Couvrir de papier cuisson et cuire au bain-marie 35 min à 180°C.",
                "Démouler tiède et déguster en plat ou accompagnement."
            ),
            listOf(IngUse("ing-72", 520.0), IngUse("ing-26", 1.0), IngUse("ing-20", 1.0), IngUse("ing-22", 1.0), IngUse("ing-1", 3.0), IngUse("ing-106", 20.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-50", "Suya de Poulet aux Épices Arachide",
            "Brochettes nigérianes de poulet enrobées d'épices et poudre d'arachide, grillées à la poêle.",
            15, 15, 2, "EASY", "Nigeria", "WEST_AFRICAN", "MODERN", "LOW",
            listOf("african", "west_african", "muscle_gain", "quick"), "turkey", Photos.SUYA,
            listOf(
                "Couper le poulet en lanières et mélanger avec pâte d'arachide, paprika, gingembre et ail.",
                "Enfiler sur des piques ou cuire directement à la poêle très chaude 10 min.",
                "Servir avec rondelles d'oignon cru, tomate, concombre et citron vert."
            ),
            listOf(IngUse("ing-2", 360.0), IngUse("ing-103", 1.5), IngUse("ing-113", 1.0), IngUse("ing-95", 10.0), IngUse("ing-22", 1.0), IngUse("ing-20", 1.0), IngUse("ing-30", 0.5), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-wa-51", "Pepper Soup au Tilapia & Igname",
            "Bouillon léger et très parfumé du Nigeria relevé au gingembre, ail et piment frais.",
            10, 25, 3, "EASY", "Nigeria", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "healthy", "weight_loss"), "bowl", Photos.PEPPER_SOUP,
            listOf(
                "Porter à ébullition 1 L d'eau avec oignon, ail, gingembre, tomate et cube bouillon.",
                "Ajouter les cubes d'igname et cuire 12 min.",
                "Glisser les darnes de tilapia et mijoter 10 min sans briser le poisson.",
                "Servir brûlant avec coriandre et citron vert."
            ),
            listOf(IngUse("ing-81", 440.0), IngUse("ing-60", 280.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 20.0), IngUse("ing-115", 10.0), IngUse("ing-101", 1.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-52", "Akara Express (Galettes de Niébé)",
            "Galettes croustillantes aux haricots niébé, oignon et piment doux, parfaites au brunch.",
            15, 15, 3, "EASY", "Nigeria / Bénin", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "toast", Photos.AKARA,
            listOf(
                "Écraser les haricots niébé cuits avec oignon râpé, ail, œuf et farine de maïs.",
                "Former de petites galettes épaisses à la cuillère.",
                "Dorer 4 min par face dans une poêle légèrement huilée.",
                "Servir chaud avec une sauce tomate fraîche."
            ),
            listOf(IngUse("ing-72", 420.0), IngUse("ing-1", 2.0), IngUse("ing-65", 45.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-20", 2.0), IngUse("ing-106", 20.0))
        ),
        build(
            "rec-wa-53", "Atassi Béninois (Riz & Niébé)",
            "Plat populaire du Bénin servi avec friture de tomate épicée et thon ou œuf.",
            10, 25, 4, "EASY", "Bénin", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.WAAKYE,
            listOf(
                "Cuire ensemble le riz basmati et les haricots niébé cuits dans un bouillon léger.",
                "Préparer une friture de tomate concentrée, tomates fraîches, oignon et ail.",
                "Ajouter le thon en boîte égoutté dans la sauce 3 min.",
                "Servir l'atassi nappé de sauce tomate au thon."
            ),
            listOf(IngUse("ing-11", 280.0), IngUse("ing-72", 260.0), IngUse("ing-5", 260.0), IngUse("ing-20", 2.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-54", "Amiwo au Poulet Béninois",
            "Pâte de maïs rouge mijotée dans un bouillon de tomate épicé servie avec poulet doré.",
            20, 35, 4, "MEDIUM", "Bénin", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african"), "bowl", Photos.JOLLOF,
            listOf(
                "Cuire le poulet dans l'eau avec oignon, ail, gingembre, concentré et tomates.",
                "Retirer le poulet et le faire dorer rapidement à la poêle ou au four.",
                "Verser la farine de maïs en pluie dans le bouillon rouge et remuer vivement 10 min.",
                "Servir l'amiwo chaud accompagné du poulet."
            ),
            listOf(IngUse("ing-65", 240.0), IngUse("ing-77", 560.0), IngUse("ing-20", 3.0), IngUse("ing-109", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-95", 10.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-55", "Ayimolou Togolais Express",
            "Alliance économique togolaise de riz et niébé avec œuf dur et sauce pimentée.",
            10, 20, 3, "EASY", "Togo", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "vegetarian", "quick"), "bowl", Photos.WAAKYE,
            listOf(
                "Cuire le riz cassé et les haricots niébé ensemble dans l'eau salée.",
                "Cuire les œufs durs et préparer une sauce rapide tomate-oignon-gingembre.",
                "Servir chaud avec rondelles d'avocat si disponible."
            ),
            listOf(IngUse("ing-66", 240.0), IngUse("ing-72", 240.0), IngUse("ing-1", 3.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-wa-56", "Gboma Dessi (Épinards Togolais au Crabe)",
            "Sauce d'épinards mijotée avec tomate, huile rouge et crabe ou poisson fumé.",
            15, 30, 4, "EASY", "Togo", "WEST_AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "west_african", "healthy"), "bowl", Photos.NDOLE,
            listOf(
                "Faire revenir oignon, tomates, ail et gingembre dans l'huile de palme rouge.",
                "Ajouter le crabe cuit et le poisson séché, mouiller légèrement et cuire 12 min.",
                "Incorporer les épinards frais hachés et laisser mijoter 10 min.",
                "Servir avec du riz ou de la pâte de maïs."
            ),
            listOf(IngUse("ing-27", 380.0), IngUse("ing-86", 240.0), IngUse("ing-83", 30.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-105", 1.5), IngUse("ing-66", 260.0))
        ),
        build(
            "rec-wa-57", "Ndolé Léger aux Crevettes & Arachide",
            "Version rapide du plat national camerounais aux épinards, arachide douce et crevettes.",
            20, 30, 4, "MEDIUM", "Cameroun", "WEST_AFRICAN", "HEALTHY", "MEDIUM",
            listOf("african", "west_african", "healthy", "muscle_gain"), "bowl", Photos.NDOLE_ROYAL,
            listOf(
                "Mixer ail, gingembre et oignon puis cuire 8 min avec la pâte d'arachide délayée.",
                "Ajouter les épinards frais blanchis et essorés, mijoter 12 min.",
                "Saisir rapidement les crevettes et les disposer sur la sauce.",
                "Servir avec du plantain bouilli ou du riz."
            ),
            listOf(IngUse("ing-27", 380.0), IngUse("ing-8", 380.0), IngUse("ing-103", 3.0), IngUse("ing-58", 2.0), IngUse("ing-22", 1.5), IngUse("ing-23", 2.0), IngUse("ing-95", 15.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-wa-58", "Poulet DG Camerounais Léger",
            "Poulet doré aux poivrons, carottes, haricots verts et plantain mûr rôti.",
            20, 30, 4, "MEDIUM", "Cameroun", "WEST_AFRICAN", "MODERN", "MEDIUM",
            listOf("african", "west_african", "balanced"), "wok", Photos.POULET_DG,
            listOf(
                "Rôtir les rondelles de plantain mûr au four 18 min.",
                "Dorer le poulet avec ail, gingembre et oignon.",
                "Ajouter carottes, haricots verts, poivrons, tomate et un filet de bouillon.",
                "Incorporer le plantain rôti en fin de cuisson pour enrober de sauce."
            ),
            listOf(IngUse("ing-77", 580.0), IngUse("ing-58", 2.5), IngUse("ing-24", 2.0), IngUse("ing-31", 150.0), IngUse("ing-26", 1.0), IngUse("ing-98", 1.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-95", 15.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-59", "Eru Camerounais Revisité aux Épinards",
            "Ragoût parfumé d'épinards, bœuf tendre et poisson fumé à l'huile de palme modérée.",
            15, 35, 4, "EASY", "Cameroun", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african"), "bowl", Photos.PLACALI_GOMBO_ALT,
            listOf(
                "Cuire le bœuf en dés avec oignon, ail et bouillon jusqu'à tendreté.",
                "Ajouter les épinards hachés et le maquereau fumé émietté.",
                "Verser l'huile de palme rouge et laisser réduire jusqu'à absorption de l'eau.",
                "Servir avec du foutou ou du manioc bouilli."
            ),
            listOf(IngUse("ing-27", 400.0), IngUse("ing-78", 420.0), IngUse("ing-82", 150.0), IngUse("ing-61", 400.0), IngUse("ing-22", 1.0), IngUse("ing-105", 1.5), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-60", "Mbongo Tchobi Simplifié au Tilapia",
            "Poisson mijoté dans une sauce sombre aromatique aux épices douces, ail et gingembre.",
            15, 30, 3, "MEDIUM", "Cameroun", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.KEDJENOU_POISSON,
            listOf(
                "Mixer tomates, oignon, ail, gingembre, cumin et paprika.",
                "Cuire la sauce 15 min avec un filet d'huile jusqu'à parfum intense.",
                "Déposer les darnes de tilapia et mijoter 12 min à couvert.",
                "Servir avec de la banane plantain bouillie."
            ),
            listOf(IngUse("ing-81", 460.0), IngUse("ing-58", 2.0), IngUse("ing-20", 3.0), IngUse("ing-22", 1.0), IngUse("ing-23", 3.0), IngUse("ing-95", 20.0), IngUse("ing-112", 1.0), IngUse("ing-113", 1.0), IngUse("ing-106", 15.0))
        ),
        build(
            "rec-wa-61", "Riz au Gras Burkinabè au Bœuf",
            "Riz tomaté du Burkina aux carottes, chou et bœuf mijoté.",
            15, 40, 4, "EASY", "Burkina Faso", "WEST_AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "west_african", "balanced"), "bowl", Photos.JOLLOF_VEG,
            listOf(
                "Dorer le bœuf avec oignon, ail et concentré de tomate.",
                "Ajouter chou, carottes, tomates fraîches, eau et bouillon; cuire 20 min.",
                "Verser le riz cassé dans le bouillon et laisser absorber à feu très doux.",
                "Servir chaud avec persil frais."
            ),
            listOf(IngUse("ing-66", 320.0), IngUse("ing-78", 480.0), IngUse("ing-91", 180.0), IngUse("ing-24", 2.0), IngUse("ing-20", 2.0), IngUse("ing-109", 1.5), IngUse("ing-22", 1.0), IngUse("ing-106", 20.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-62", "Babenda Burkinabè aux Feuilles & Riz",
            "Plat nourrissant du Burkina associant riz cassé, feuilles vertes et pâte d'arachide.",
            15, 30, 4, "EASY", "Burkina Faso", "WEST_AFRICAN", "HEALTHY", "LOW",
            listOf("african", "west_african", "vegetarian", "healthy"), "bowl", Photos.KONTOMIRE,
            listOf(
                "Cuire le riz cassé dans l'eau bouillante 10 min.",
                "Ajouter les feuilles d'oseille et d'épinards hachées puis poursuivre 10 min.",
                "Incorporer la pâte d'arachide, le soumbala et l'oignon revenu.",
                "Bien écraser légèrement et servir chaud."
            ),
            listOf(IngUse("ing-66", 260.0), IngUse("ing-93", 180.0), IngUse("ing-27", 180.0), IngUse("ing-103", 2.5), IngUse("ing-111", 1.0), IngUse("ing-22", 1.0), IngUse("ing-106", 12.0))
        ),
        build(
            "rec-wa-63", "Poulet Moambe Congolais (Sauce Graine)",
            "Spécialité d'Afrique centrale : poulet mijoté longuement dans une sauce aux graines de palme.",
            15, 45, 4, "EASY", "Congo", "AFRICAN", "TRADITIONAL", "MEDIUM",
            listOf("african", "balanced"), "bowl", Photos.FOUTOU_GRAINE,
            listOf(
                "Dorer le poulet avec oignon, ail et concentré de tomate.",
                "Verser la pulpe de graines de palme diluée dans de l'eau chaude.",
                "Laisser mijoter 35 min jusqu'à sauce veloutée.",
                "Servir avec du riz ou du manioc bouilli."
            ),
            listOf(IngUse("ing-77", 600.0), IngUse("ing-104", 260.0), IngUse("ing-61", 400.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-109", 1.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-wa-64", "Saka-Saka Congolais aux Feuilles de Manioc",
            "Purée onctueuse de feuilles de manioc mijotées avec maquereau fumé et arachide.",
            20, 45, 4, "MEDIUM", "Congo", "AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "balanced"), "bowl", Photos.PLACALI_GOMBO,
            listOf(
                "Blanchir et hacher finement les feuilles de manioc.",
                "Faire revenir oignon, poivron, ail et aubergine dans l'huile rouge.",
                "Ajouter les feuilles, de l'eau chaude, le maquereau fumé et la pâte d'arachide.",
                "Mijoter 35 min à feu doux en remuant jusqu'à texture crémeuse."
            ),
            listOf(IngUse("ing-92", 380.0), IngUse("ing-82", 200.0), IngUse("ing-103", 2.0), IngUse("ing-98", 1.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-105", 1.5))
        ),
        build(
            "rec-wa-65", "Kanshi / Riz & Feuilles de Manioc Guinéen",
            "Assiette complète de Guinée associant sauce feuilles de manioc et riz cassé parfumé.",
            15, 40, 4, "EASY", "Guinée", "WEST_AFRICAN", "TRADITIONAL", "LOW",
            listOf("african", "west_african", "balanced"), "bowl", Photos.SAUCE_ARACHIDE_RIZ,
            listOf(
                "Cuire les feuilles de manioc hachées 25 min avec oignon, ail, tomate et poisson fumé.",
                "Ajouter la pâte d'arachide et laisser réduire 15 min à feu doux.",
                "Servir généreusement sur du riz cassé chaud."
            ),
            listOf(IngUse("ing-92", 340.0), IngUse("ing-82", 180.0), IngUse("ing-103", 2.0), IngUse("ing-66", 300.0), IngUse("ing-20", 2.0), IngUse("ing-22", 1.0), IngUse("ing-23", 2.0), IngUse("ing-105", 1.0))
        )
    )
}
