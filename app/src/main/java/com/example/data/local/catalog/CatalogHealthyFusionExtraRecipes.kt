package com.example.data.local.catalog

import com.example.data.local.catalog.CatalogBuilder.BuiltRecipe
import com.example.data.local.catalog.CatalogBuilder.IngUse
import com.example.data.local.catalog.CatalogBuilder.Photos
import com.example.data.local.catalog.CatalogBuilder.build

/**
 * 30 additional verified Healthy, Express, High-Protein, Low-Budget & Afro-Fusion recipes (rec-hf-01..rec-hf-30).
 * Nutrition totals are computed mathematically from CatalogIngredients.
 */
object CatalogHealthyFusionExtraRecipes {
    val all: List<BuiltRecipe> = listOf(
        build(
            "rec-hf-01", "Wrap Afro-Fusion Poulet Yassa & Avocat",
            "Galette complète garnie de poulet mariné au citron vert, oignons fondants et avocat.",
            10, 12, 2, "EASY", "Fusion Afrique-Monde", "FUSION", "MODERN", "LOW",
            listOf("fusion", "quick", "balanced"), "wrap", Photos.YASSA_POULET,
            listOf(
                "Saisir le poulet émincé avec moutarde, citron vert et ail 7 min.",
                "Faire fondre l'oignon émincé 4 min dans la même poêle.",
                "Garnir les wraps avec laitue, avocat écrasé, poulet et oignons."
            ),
            listOf(IngUse("ing-17", 2.0), IngUse("ing-2", 260.0), IngUse("ing-29", 1.0), IngUse("ing-22", 1.0), IngUse("ing-110", 1.0), IngUse("ing-101", 1.0), IngUse("ing-99", 40.0))
        ),
        build(
            "rec-hf-02", "Poke Bowl Afro-Fusion Attiéké & Thon",
            "Bowl ultra frais associant semoule de manioc tiède, thon frais, avocat et mangue.",
            15, 0, 2, "EASY", "Fusion Ivoiro-Hawaïenne", "FUSION", "HEALTHY", "MEDIUM",
            listOf("fusion", "healthy", "quick", "weight_loss"), "salad", Photos.ATTIEKE_ALLOCO_POULET,
            listOf(
                "Couper le thon frais très frais en dés et mariner dans sauce soja, citron vert et gingembre.",
                "Dresser l'attiéké tiède au fond de deux bols.",
                "Ajouter thon, mangue, avocat, concombre et graines de sésame."
            ),
            listOf(IngUse("ing-57", 240.0), IngUse("ing-84", 260.0), IngUse("ing-100", 0.5), IngUse("ing-29", 0.5), IngUse("ing-30", 0.5), IngUse("ing-51", 15.0), IngUse("ing-101", 1.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-hf-03", "Buddha Bowl Fonio, Patate Douce & Pois Chiches",
            "Bowl complet 100% végétal aux saveurs d'Afrique de l'Ouest et épices douces.",
            15, 25, 2, "EASY", "Fusion Healthy", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "healthy"), "bowl", Photos.QUINOA_SALAD,
            listOf(
                "Rôtir cubes de patate douce et pois chiches au four avec paprika et cumin 22 min.",
                "Cuire le fonio à la vapeur 10 min.",
                "Assembler avec épinards frais, avocat et filet de citron."
            ),
            listOf(IngUse("ing-63", 130.0), IngUse("ing-16", 260.0), IngUse("ing-53", 180.0), IngUse("ing-27", 80.0), IngUse("ing-29", 0.5), IngUse("ing-50", 12.0), IngUse("ing-113", 1.0), IngUse("ing-112", 0.5), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-hf-04", "Salade Tiède Alloco, Poulet & Mangue",
            "Rencontre sucré-salé dynamique entre banane plantain rôtie et poulet citronné.",
            10, 20, 2, "EASY", "Fusion Ivoiro-Caribéenne", "FUSION", "HEALTHY", "MEDIUM",
            listOf("fusion", "healthy", "muscle_gain"), "salad", Photos.ALLOCO,
            listOf(
                "Rôtir le plantain mûr en cubes 18 min au four à 210°C.",
                "Saisir les blancs de poulet épicés au paprika et gingembre.",
                "Dresser sur la laitue avec mangue, tomate, concombre et citron vert."
            ),
            listOf(IngUse("ing-58", 1.5), IngUse("ing-2", 280.0), IngUse("ing-100", 0.5), IngUse("ing-20", 1.0), IngUse("ing-30", 0.5), IngUse("ing-99", 80.0), IngUse("ing-101", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-hf-05", "Tacos Poisson Braisé, Chou & Mangue",
            "Wraps croquants garnis de tilapia épicé, salade de chou croquante et dés de mangue.",
            15, 12, 2, "EASY", "Fusion Afro-Mexicaine", "FUSION", "MODERN", "LOW",
            listOf("fusion", "quick", "balanced"), "wrap", Photos.POISSON_BRAISE,
            listOf(
                "Saisir le tilapia assaisonné de cumin, paprika et citron vert 6 min.",
                "Mélanger chou vert râpé, mangue en dés et coriandre fraîche.",
                "Garnir les wraps tièdes et servir immédiatement."
            ),
            listOf(IngUse("ing-17", 2.0), IngUse("ing-81", 280.0), IngUse("ing-91", 120.0), IngUse("ing-100", 0.5), IngUse("ing-101", 1.0), IngUse("ing-112", 1.0), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-hf-06", "Pancakes Protéinés Banane & Avoine",
            "Petit-déjeuner express sans sucre raffiné pour bien démarrer ou après le sport.",
            5, 10, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "vegetarian", "quick", "breakfast"), "oats", Photos.AVOCADO_TOAST,
            listOf(
                "Mixer banane mûre, flocons d'avoine, œufs et fromage blanc.",
                "Cuire des petits pancakes 2 min par face dans une poêle antiadhésive.",
                "Servir avec un filet de miel."
            ),
            listOf(IngUse("ing-35", 1.5), IngUse("ing-14", 90.0), IngUse("ing-1", 3.0), IngUse("ing-42", 80.0), IngUse("ing-56", 1.0))
        ),
        build(
            "rec-hf-07", "Overnight Oats Mangue, Coco & Chia/Sésame",
            "Bol matinal frais à préparer la veille, crémeux et exotique.",
            5, 0, 2, "EASY", "Fusion Tropicale", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "healthy", "vegetarian", "quick", "breakfast"), "yogurt", Photos.AVOCADO_TOAST,
            listOf(
                "Mélanger flocons d'avoine, lait demi-écrémé, fromage blanc et miel dans deux bocaux.",
                "Réfrigérer toute la nuit.",
                "Au matin, garnir de dés de mangue et de noix de coco râpée."
            ),
            listOf(IngUse("ing-14", 90.0), IngUse("ing-46", 200.0), IngUse("ing-42", 120.0), IngUse("ing-100", 1.0), IngUse("ing-118", 15.0), IngUse("ing-56", 1.0))
        ),
        build(
            "rec-hf-08", "Smoothie Bowl Ananas, Banane & Fromage Blanc",
            "Collation ou petit-déjeuner hyper frais et protéiné aux fruits tropicaux.",
            5, 0, 2, "EASY", "Fusion Tropicale", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "healthy", "vegetarian", "quick", "weight_loss", "breakfast"), "yogurt", Photos.QUINOA_SALAD,
            listOf(
                "Mixer ananas frais, banane et fromage blanc 0% jusqu'à texture épaisse.",
                "Verser dans deux bols et parsemer de flocons d'avoine et sésame."
            ),
            listOf(IngUse("ing-102", 220.0), IngUse("ing-35", 1.5), IngUse("ing-42", 220.0), IngUse("ing-14", 50.0), IngUse("ing-108", 1.0))
        ),
        build(
            "rec-hf-09", "Omelette Protéinée Épinards, Thon & Tomate",
            "Dîner express de sèche ou récupération musculaire prêt en 10 minutes.",
            5, 6, 1, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "quick", "muscle_gain", "weight_loss"), "omelette", Photos.FRITTATA,
            listOf(
                "Faire tomber les épinards et la tomate en dés à la poêle 2 min.",
                "Ajouter le thon égoutté puis verser les œufs battus.",
                "Cuire 4 min à feu doux et plier en deux."
            ),
            listOf(IngUse("ing-1", 3.0), IngUse("ing-5", 100.0), IngUse("ing-27", 80.0), IngUse("ing-20", 1.0), IngUse("ing-50", 5.0))
        ),
        build(
            "rec-hf-10", "Bowl Poulet Peanut (Sauce Arachide Express)",
            "Alliance fitness afro-asiatique : poulet grillé, brocoli, riz et sauce arachide légère.",
            10, 15, 2, "EASY", "Fusion Afro-Asie", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "healthy", "quick", "muscle_gain"), "curry", Photos.SAUCE_ARACHIDE_RIZ,
            listOf(
                "Délayer pâte d'arachide avec sauce soja, gingembre, jus de citron vert et eau chaude.",
                "Saisir le poulet en dés et cuire le brocoli à la vapeur 6 min.",
                "Dresser sur le riz basmati chaud et napper de sauce."
            ),
            listOf(IngUse("ing-2", 320.0), IngUse("ing-11", 140.0), IngUse("ing-25", 200.0), IngUse("ing-103", 1.5), IngUse("ing-51", 15.0), IngUse("ing-95", 8.0), IngUse("ing-101", 1.0))
        ),
        build(
            "rec-hf-11", "Sauté de Tofu à la Pâte d'Arachide & Légumes",
            "Repas végétal très protéiné prêt en 20 minutes avec sauce épicée gingembre-arachide.",
            10, 12, 2, "EASY", "Fusion Afro-Asie", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "healthy", "quick"), "wok", Photos.MAFE,
            listOf(
                "Dorer les cubes de tofu ferme à la poêle 6 min.",
                "Ajouter poivron rouge, carotte en fines rondelles et épinards.",
                "Napper d'une sauce mixant pâte d'arachide, sauce soja, ail et gingembre."
            ),
            listOf(IngUse("ing-6", 280.0), IngUse("ing-26", 1.0), IngUse("ing-24", 1.0), IngUse("ing-27", 100.0), IngUse("ing-103", 1.5), IngUse("ing-51", 15.0), IngUse("ing-95", 8.0), IngUse("ing-11", 120.0))
        ),
        build(
            "rec-hf-12", "Tartines Complètes Sardine/Thon, Avocat & Citron",
            "Déjeuner sans cuisson en 5 minutes pour les journées chargées.",
            5, 0, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "quick", "muscle_gain", "weight_loss"), "toast", Photos.AVOCADO_TOAST,
            listOf(
                "Écraser l'avocat avec jus de citron, paprika et sel sur les tranches de pain complet.",
                "Répartir le thon émietté, les tomates en dés et un peu de persil frais."
            ),
            listOf(IngUse("ing-15", 120.0), IngUse("ing-5", 180.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.0), IngUse("ing-36", 0.5), IngUse("ing-113", 0.5))
        ),
        build(
            "rec-hf-13", "Salade Express Lentilles, Pomme & Feta",
            "Contraste croquant sucré-salé riche en fibres et sans cuisson longue.",
            10, 0, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "quick", "weight_loss"), "salad", Photos.GREEK_SALAD,
            listOf(
                "Rincer les lentilles vertes cuites ou cuire 18 min à l'eau.",
                "Mélanger avec dés de pomme, concombre, feta émiettée et laitue.",
                "Assaisonner d'huile d'olive, moutarde et jus de citron."
            ),
            listOf(IngUse("ing-75", 180.0), IngUse("ing-37", 1.0), IngUse("ing-30", 0.5), IngUse("ing-45", 60.0), IngUse("ing-99", 80.0), IngUse("ing-50", 10.0), IngUse("ing-110", 0.5), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-hf-14", "Wok de Dinde, Ananas & Poivrons",
            "Poêlée sucrée-salée dynamique prête en 15 min idéale en batch-cooking.",
            10, 10, 2, "EASY", "Fusion Tropicale", "FUSION", "MODERN", "MEDIUM",
            listOf("fusion", "quick", "muscle_gain", "weight_loss"), "wok", Photos.POULET_DG,
            listOf(
                "Saisir l'escalope de dinde en dés avec ail et gingembre 6 min.",
                "Ajouter poivrons, oignon et cubes d'ananas; sauter 4 min.",
                "Déglacer à la sauce soja et servir avec du riz basmati."
            ),
            listOf(IngUse("ing-7", 300.0), IngUse("ing-102", 160.0), IngUse("ing-26", 1.0), IngUse("ing-98", 1.0), IngUse("ing-22", 1.0), IngUse("ing-51", 15.0), IngUse("ing-11", 130.0))
        ),
        build(
            "rec-hf-15", "Poêlée de Patate Douce, Steak 5% & Épinards",
            "Assiette musculation équilibrée, sans sauce lourde, prête en 20 minutes.",
            10, 15, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "MEDIUM",
            listOf("healthy", "quick", "muscle_gain"), "bowl", Photos.BOLOGNESE,
            listOf(
                "Cuire les dés de patate douce 10 min à la vapeur ou poêle couverte.",
                "Saisir le steak haché 5% émietté avec oignon, ail et paprika.",
                "Incorporer les épinards frais 2 min avant de servir."
            ),
            listOf(IngUse("ing-16", 320.0), IngUse("ing-3", 280.0), IngUse("ing-27", 150.0), IngUse("ing-22", 1.0), IngUse("ing-23", 1.0), IngUse("ing-113", 1.0), IngUse("ing-50", 8.0))
        ),
        build(
            "rec-hf-16", "Crumble Salé de Légumes au Gruyère & Avoine",
            "Gratin anti-gaspi rapide permettant d'utiliser courgettes, carottes et champignons.",
            10, 25, 3, "EASY", "France", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "weight_loss"), "frittata", Photos.RATATOUILLE,
            listOf(
                "Faire revenir courgette, carotte et champignons avec ail 8 min.",
                "Verser dans un plat allant au four.",
                "Couvrir d'un mélange flocons d'avoine, gruyère râpé et un filet d'huile d'olive; cuire 18 min."
            ),
            listOf(IngUse("ing-21", 1.5), IngUse("ing-24", 2.0), IngUse("ing-28", 150.0), IngUse("ing-14", 70.0), IngUse("ing-40", 50.0), IngUse("ing-50", 12.0), IngUse("ing-23", 1.0))
        ),
        build(
            "rec-hf-17", "Velouté Protéiné de Lentilles Corail & Coco",
            "Soupe crémeuse express au curcuma et lait de coco, parfaite le soir.",
            5, 20, 3, "EASY", "Fusion Inde-Afrique", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "healthy", "quick", "weight_loss"), "curry", Photos.SHAKSHUKA,
            listOf(
                "Faire revenir oignon, ail, gingembre, curry doux et curcuma.",
                "Ajouter les lentilles corail, 750 ml d'eau et cuire 15 min.",
                "Incorporer le lait de coco et mixer finement."
            ),
            listOf(IngUse("ing-9", 220.0), IngUse("ing-54", 160.0), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-55", 1.0), IngUse("ing-114", 0.5), IngUse("ing-101", 0.5))
        ),
        build(
            "rec-hf-18", "Wrap Thon, Maïs, Concombre & Citron",
            "Pause déjeuner économique et croquante sans cuisson.",
            8, 0, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "quick", "muscle_gain", "weight_loss"), "wrap", Photos.FALAFEL,
            listOf(
                "Mélanger thon égoutté, fromage blanc, maïs, moutarde et jus de citron.",
                "Étaler sur les wraps avec rondelles de concombre et laitue.",
                "Rouler fermement et couper en deux."
            ),
            listOf(IngUse("ing-17", 2.0), IngUse("ing-5", 200.0), IngUse("ing-74", 100.0), IngUse("ing-30", 0.5), IngUse("ing-42", 80.0), IngUse("ing-110", 0.5), IngUse("ing-99", 40.0), IngUse("ing-36", 0.5))
        ),
        build(
            "rec-hf-19", "Salade Quinoa, Mangue, Avocat & Crevettes",
            "Salade tropicale chic et équilibrée, idéale pour les repas chauds ou à emporter.",
            15, 12, 2, "EASY", "Fusion Tropicale", "FUSION", "HEALTHY", "MEDIUM",
            listOf("fusion", "healthy", "muscle_gain"), "salad", Photos.QUINOA_SALAD,
            listOf(
                "Cuire le quinoa 12 min et laisser refroidir.",
                "Saisir les crevettes 3 min avec citron vert et ail.",
                "Assembler avec mangue, avocat, concombre et coriandre."
            ),
            listOf(IngUse("ing-13", 120.0), IngUse("ing-8", 240.0), IngUse("ing-100", 0.5), IngUse("ing-29", 0.5), IngUse("ing-30", 0.5), IngUse("ing-101", 1.0), IngUse("ing-115", 10.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-hf-20", "Dahl Express de Pois Chiches & Épinards",
            "Curry végétarien ultra simple prêt en 20 minutes avec les placards de base.",
            5, 15, 3, "EASY", "Inde", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "quick"), "curry", Photos.SHAKSHUKA,
            listOf(
                "Faire revenir oignon, ail, gingembre et curry dans l'huile végétale.",
                "Ajouter coulis de tomate, pois chiches et lait de coco; mijoter 10 min.",
                "Incorporer les épinards frais 2 min avant de servir avec du riz."
            ),
            listOf(IngUse("ing-53", 360.0), IngUse("ing-27", 180.0), IngUse("ing-52", 200.0), IngUse("ing-54", 140.0), IngUse("ing-55", 1.5), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-11", 180.0))
        ),
        build(
            "rec-hf-21", "Bowl de Riz Complet, Haricots Rouges & Avocat",
            "Inspiration tex-mex économique et riche en fibres et acides gras insaturés.",
            10, 15, 2, "EASY", "Fusion Amériques", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "healthy"), "bowl", Photos.WAAKYE,
            listOf(
                "Chauffer les haricots rouges avec cumin, paprika et tomates en dés.",
                "Dresser sur le riz chaud avec maïs, avocat et citron vert.",
                "Ajouter coriandre fraîche et piment selon le goût."
            ),
            listOf(IngUse("ing-11", 140.0), IngUse("ing-73", 240.0), IngUse("ing-74", 100.0), IngUse("ing-29", 1.0), IngUse("ing-20", 1.5), IngUse("ing-112", 1.0), IngUse("ing-113", 0.5), IngUse("ing-101", 1.0), IngUse("ing-115", 10.0))
        ),
        build(
            "rec-hf-22", "Brochettes de Tofu, Poivrons & Plantain",
            "Brochettes végétales colorées caramélisées au miel et sauce soja.",
            10, 15, 2, "EASY", "Fusion Afro-Asie", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "healthy", "quick"), "wok", Photos.ALLOCO,
            listOf(
                "Couper tofu ferme, plantain mûr et poivrons en gros cubes.",
                "Enrober d'un glaçage sauce soja, miel, gingembre et ail.",
                "Griller 12 min à la poêle ou au four à 210°C."
            ),
            listOf(IngUse("ing-6", 260.0), IngUse("ing-58", 1.5), IngUse("ing-26", 1.0), IngUse("ing-98", 1.0), IngUse("ing-51", 15.0), IngUse("ing-56", 1.0), IngUse("ing-95", 8.0))
        ),
        build(
            "rec-hf-23", "Galettes Express de Thon & Flocons d'Avoine",
            "Croquettes protéinées cuites sans friture idéales avec une salade verte.",
            10, 10, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("healthy", "quick", "muscle_gain", "weight_loss"), "toast", Photos.AKARA,
            listOf(
                "Mélanger thon égoutté, œufs, flocons d'avoine, oignon fin et persil.",
                "Former 6 galettes compactes.",
                "Dorer 4 min par face dans une poêle légèrement huilée."
            ),
            listOf(IngUse("ing-5", 240.0), IngUse("ing-1", 2.0), IngUse("ing-14", 60.0), IngUse("ing-22", 0.5), IngUse("ing-116", 10.0), IngUse("ing-50", 8.0), IngUse("ing-99", 80.0))
        ),
        build(
            "rec-hf-24", "Poulet Curry-Coco & Igname Fondante",
            "Fusion gourmande entre épices indiennes, lait de coco et igname ouest-africaine.",
            15, 25, 3, "EASY", "Fusion Afro-Indienne", "FUSION", "MODERN", "MEDIUM",
            listOf("fusion", "balanced"), "curry", Photos.MAFE,
            listOf(
                "Dorer le poulet en morceaux avec oignon, ail, gingembre et curry.",
                "Ajouter les cubes d'igname, couvrir de lait de coco et un peu d'eau.",
                "Mijoter 20 min jusqu'à igname tendre et sauce crémeuse."
            ),
            listOf(IngUse("ing-2", 420.0), IngUse("ing-60", 380.0), IngUse("ing-54", 200.0), IngUse("ing-55", 1.5), IngUse("ing-22", 1.0), IngUse("ing-95", 10.0), IngUse("ing-106", 10.0))
        ),
        build(
            "rec-hf-25", "Spaghetti Complets Ail, Huile d'Olive & Crevettes",
            "Grand classique italien express en 15 minutes, parfait avec un fond de frigo.",
            5, 12, 2, "EASY", "Italie", "INTERNATIONAL", "MODERN", "MEDIUM",
            listOf("quick", "muscle_gain"), "pasta", Photos.PAELLA,
            listOf(
                "Cuire les pâtes complètes al dente.",
                "Faire revenir l'ail émincé et le piment dans l'huile d'olive, ajouter les crevettes 3 min.",
                "Mélanger les pâtes avec jus de citron, persil et parmesan."
            ),
            listOf(IngUse("ing-10", 160.0), IngUse("ing-8", 240.0), IngUse("ing-23", 3.0), IngUse("ing-50", 15.0), IngUse("ing-36", 0.5), IngUse("ing-116", 10.0), IngUse("ing-44", 15.0))
        ),
        build(
            "rec-hf-26", "Soupe Énergisante Carotte, Gingembre & Lentilles",
            "Velouté doré économique riche en bêta-carotène et protéines végétales.",
            10, 22, 3, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "weight_loss"), "bowl", Photos.SHAKSHUKA,
            listOf(
                "Faire revenir oignon, ail et gingembre râpé dans l'huile d'olive.",
                "Ajouter carottes en rondelles, lentilles corail et curcuma; couvrir d'eau.",
                "Cuire 20 min puis mixer jusqu'à texture lisse."
            ),
            listOf(IngUse("ing-24", 4.0), IngUse("ing-9", 160.0), IngUse("ing-22", 1.0), IngUse("ing-95", 15.0), IngUse("ing-114", 1.0), IngUse("ing-50", 10.0))
        ),
        build(
            "rec-hf-27", "Bol Fusion Gari, Yaourt, Banane & Miel",
            "Collation ou petit-déjeuner rapide inspiré du gari délayé revisité façon bowl protéiné.",
            5, 0, 2, "EASY", "Fusion Ouest-Africaine", "FUSION", "HEALTHY", "LOW",
            listOf("fusion", "vegetarian", "healthy", "quick", "breakfast"), "yogurt", Photos.THIERE_MIL,
            listOf(
                "Réhydrater le gari dans un peu de lait demi-écrémé 3 min.",
                "Mélanger au fromage blanc 0% pour une texture crémeuse.",
                "Garnir de banane en rondelles, miel et noix de coco râpée."
            ),
            listOf(IngUse("ing-76", 70.0), IngUse("ing-42", 220.0), IngUse("ing-46", 120.0), IngUse("ing-35", 1.5), IngUse("ing-56", 1.0), IngUse("ing-118", 10.0))
        ),
        build(
            "rec-hf-28", "Poêlée de Haricots Verts, Champignons & Œufs",
            "Dîner express ultra léger et rassasiant avec les légumes frais à finir vite.",
            5, 12, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "LOW",
            listOf("vegetarian", "healthy", "quick", "weight_loss"), "omelette", Photos.FRITTATA,
            listOf(
                "Faire sauter haricots verts, champignons et ail 8 min à feu vif.",
                "Casser les œufs sur les légumes, couvrir 4 min.",
                "Parsemer de persil frais avant de servir."
            ),
            listOf(IngUse("ing-31", 220.0), IngUse("ing-28", 180.0), IngUse("ing-1", 4.0), IngUse("ing-23", 2.0), IngUse("ing-50", 10.0), IngUse("ing-116", 10.0))
        ),
        build(
            "rec-hf-29", "Riz Pilaf au Poulet, Maïs & Poivron Vert",
            "One-pot complet économique où tout cuit dans la même casserole en 25 min.",
            10, 20, 3, "EASY", "International", "INTERNATIONAL", "MODERN", "LOW",
            listOf("balanced", "muscle_gain"), "bowl", Photos.JOLLOF_VEG,
            listOf(
                "Faire dorer le poulet en dés avec oignon, ail et poivron vert.",
                "Ajouter le riz basmati, le maïs égoutté, le curcuma et 2 fois le volume d'eau.",
                "Cuire à couvert à feu doux 15 min jusqu'à absorption."
            ),
            listOf(IngUse("ing-11", 240.0), IngUse("ing-2", 380.0), IngUse("ing-74", 150.0), IngUse("ing-98", 1.0), IngUse("ing-22", 1.0), IngUse("ing-114", 1.0), IngUse("ing-106", 12.0), IngUse("ing-117", 1.0))
        ),
        build(
            "rec-hf-30", "Pavé de Saumon, Quinoa & Avocat Citronné",
            "Assiette anti-inflammatoire riche en oméga-3 et protéines complètes.",
            10, 15, 2, "EASY", "International", "INTERNATIONAL", "HEALTHY", "HIGH",
            listOf("healthy", "quick", "muscle_gain"), "salmon", Photos.QUINOA_SALAD,
            listOf(
                "Cuire le quinoa 12 min puis égoutter.",
                "Saisir le saumon 3 min par face à la poêle.",
                "Dresser avec dés d'avocat, concombre, tomates et filet de citron."
            ),
            listOf(IngUse("ing-4", 300.0), IngUse("ing-13", 120.0), IngUse("ing-29", 1.0), IngUse("ing-30", 0.5), IngUse("ing-20", 1.0), IngUse("ing-36", 1.0), IngUse("ing-50", 8.0))
        )
    )
}
