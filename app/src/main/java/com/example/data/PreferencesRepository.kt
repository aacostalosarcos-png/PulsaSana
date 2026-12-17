package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.DifficultyLevel
import com.example.model.FitnessGoal
import com.example.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pulso_casa_prefs")

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val GOAL = stringPreferencesKey("selected_goal")
        val LEVEL = stringPreferencesKey("selected_level")
        val MINUTES = intPreferencesKey("selected_minutes")
        val REST_SECONDS = intPreferencesKey("rest_seconds")
        val HAPTICS = booleanPreferencesKey("haptics_enabled")
        val FAVORITES = stringSetPreferencesKey("favorite_exercise_ids")
        val COMPLETED_SESSIONS = intPreferencesKey("completed_sessions")
        val TOTAL_MINUTES = intPreferencesKey("total_minutes_trained")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val goal = prefs[Keys.GOAL]?.let { name ->
            FitnessGoal.entries.firstOrNull { it.name == name }
        } ?: FitnessGoal.STAY_FIT

        val level = prefs[Keys.LEVEL]?.let { name ->
            DifficultyLevel.entries.firstOrNull { it.name == name }
        } ?: DifficultyLevel.BEGINNER

        UserPreferences(
            selectedGoal = goal,
            selectedLevel = level,
            selectedMinutes = prefs[Keys.MINUTES] ?: 15,
            restSeconds = prefs[Keys.REST_SECONDS] ?: 15,
            hapticsEnabled = prefs[Keys.HAPTICS] ?: true,
            favoriteIds = prefs[Keys.FAVORITES] ?: emptySet(),
            completedSessions = prefs[Keys.COMPLETED_SESSIONS] ?: 0,
            totalMinutesTrained = prefs[Keys.TOTAL_MINUTES] ?: 0
        )
    }

    suspend fun updateGoal(goal: FitnessGoal) {
        context.dataStore.edit { it[Keys.GOAL] = goal.name }
    }

    suspend fun updateLevel(level: DifficultyLevel) {
        context.dataStore.edit { it[Keys.LEVEL] = level.name }
    }

    suspend fun updateMinutes(minutes: Int) {
        context.dataStore.edit { it[Keys.MINUTES] = minutes }
    }

    suspend fun updateRestSeconds(seconds: Int) {
        context.dataStore.edit { it[Keys.REST_SECONDS] = seconds }
    }

    suspend fun updateHaptics(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HAPTICS] = enabled }
    }

    suspend fun toggleFavorite(exerciseId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES] ?: emptySet()
            prefs[Keys.FAVORITES] = if (exerciseId in current) {
                current - exerciseId
            } else {
                current + exerciseId
            }
        }
    }

    suspend fun recordCompletedWorkout(minutes: Int) {
        context.dataStore.edit { prefs ->
            val currentSessions = prefs[Keys.COMPLETED_SESSIONS] ?: 0
            val currentMinutes = prefs[Keys.TOTAL_MINUTES] ?: 0
            prefs[Keys.COMPLETED_SESSIONS] = currentSessions + 1
            prefs[Keys.TOTAL_MINUTES] = currentMinutes + minutes.coerceAtLeast(1)
        }
    }
}
