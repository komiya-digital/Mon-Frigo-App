package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.ActivityLevel
import com.example.data.model.Gender
import com.example.data.model.GoalType
import com.example.data.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "mon_frigo_prefs")

class UserPreferencesDataStore(private val context: Context) {
    private object Keys {
        val USER_NAME = stringPreferencesKey("user_name")
        val GOAL = stringPreferencesKey("goal")
        val WEIGHT_KG = floatPreferencesKey("weight_kg")
        val HEIGHT_CM = floatPreferencesKey("height_cm")
        val AGE = intPreferencesKey("age")
        val GENDER = stringPreferencesKey("gender")
        val ACTIVITY_LEVEL = stringPreferencesKey("activity_level")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    }

    val userPreferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            userName = prefs[Keys.USER_NAME] ?: "Chef",
            goal = prefs[Keys.GOAL]?.let { runCatching { GoalType.valueOf(it) }.getOrNull() }
                ?: GoalType.MUSCLE_GAIN,
            weightKg = prefs[Keys.WEIGHT_KG] ?: 75f,
            heightCm = prefs[Keys.HEIGHT_CM] ?: 175f,
            age = prefs[Keys.AGE] ?: 28,
            gender = prefs[Keys.GENDER]?.let { runCatching { Gender.valueOf(it) }.getOrNull() }
                ?: Gender.MALE,
            activityLevel = prefs[Keys.ACTIVITY_LEVEL]?.let {
                runCatching { ActivityLevel.valueOf(it) }.getOrNull()
            } ?: ActivityLevel.MODERATE,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 18,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 0,
            darkMode = prefs[Keys.DARK_MODE] ?: false,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false
        )
    }

    suspend fun updateProfile(
        userName: String,
        goal: GoalType,
        weightKg: Float,
        heightCm: Float,
        age: Int,
        gender: Gender,
        activityLevel: ActivityLevel,
        onboardingCompleted: Boolean? = null
    ) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = userName.trim().ifEmpty { "Chef" }
            prefs[Keys.GOAL] = goal.name
            prefs[Keys.WEIGHT_KG] = weightKg.coerceIn(35f, 250f)
            prefs[Keys.HEIGHT_CM] = heightCm.coerceIn(120f, 230f)
            prefs[Keys.AGE] = age.coerceIn(14, 100)
            prefs[Keys.GENDER] = gender.name
            prefs[Keys.ACTIVITY_LEVEL] = activityLevel.name
            if (onboardingCompleted != null) {
                prefs[Keys.ONBOARDING_COMPLETED] = onboardingCompleted
            }
        }
    }

    suspend fun setGoal(goal: GoalType) {
        context.dataStore.edit { it[Keys.GOAL] = goal.name }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
    }

    suspend fun setNotifications(enabled: Boolean, hour: Int, minute: Int) {
        context.dataStore.edit {
            it[Keys.NOTIFICATIONS_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour.coerceIn(0, 23)
            it[Keys.REMINDER_MINUTE] = minute.coerceIn(0, 59)
        }
    }
}
