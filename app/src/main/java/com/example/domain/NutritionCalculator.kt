package com.example.domain

import com.example.data.model.Gender
import com.example.data.model.GoalType
import com.example.data.model.NutritionTargets
import com.example.data.model.UserPreferences
import kotlin.math.max
import kotlin.math.roundToInt

object NutritionCalculator {
    /**
     * Mifflin-St Jeor BMR + TDEE + macro breakdown from persisted user metrics.
     */
    fun calculate(prefs: UserPreferences): NutritionTargets {
        val weight = prefs.weightKg.toDouble().coerceAtLeast(40.0)
        val height = prefs.heightCm.toDouble().coerceAtLeast(120.0)
        val age = prefs.age.coerceAtLeast(14)

        val genderOffset = if (prefs.gender == Gender.MALE) 5.0 else -161.0
        val bmr = 10.0 * weight + 6.25 * height - 5.0 * age + genderOffset
        val tdee = (bmr * prefs.activityLevel.multiplier).roundToInt()

        val (targetCalories, proteinRatio) = when (prefs.goal) {
            GoalType.MUSCLE_GAIN -> (tdee + 350) to 2.0
            GoalType.WEIGHT_LOSS -> max(tdee - 450, 1300) to 2.0
            GoalType.MAINTENANCE -> tdee to 1.6
        }

        val proteinsG = (weight * proteinRatio).roundToInt()
        val proteinKcal = proteinsG * 4.0
        val fatCalories = targetCalories * 0.28
        val fatsG = (fatCalories / 9.0).roundToInt()
        val carbCalories = max(targetCalories - proteinKcal - fatCalories, 0.0)
        val carbsG = (carbCalories / 4.0).roundToInt()

        return NutritionTargets(
            calories = targetCalories,
            proteinsG = proteinsG,
            carbsG = carbsG,
            fatsG = fatsG
        )
    }
}
