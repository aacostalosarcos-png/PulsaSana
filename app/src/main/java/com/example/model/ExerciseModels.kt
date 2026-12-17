package com.example.model

enum class FitnessGoal(val label: String, val subtitle: String) {
    STAY_FIT("En forma", "Equilibrio entre fuerza, cardio y movilidad"),
    TONE_STRENGTH("Fuerza", "Tonifica músculos usando tu propio peso"),
    CARDIO_BURN("Cardio", "Activa tu pulso y quema energía rápido"),
    MOBILITY_POSTURE("Movilidad", "Libera tensión, cuida tu espalda y postura")
}

enum class DifficultyLevel(
    val label: String,
    val baseWorkSeconds: Int,
    val intensityFactor: Float
) {
    BEGINNER("Principiante", 30, 0.85f),
    INTERMEDIATE("Intermedio", 40, 1.0f),
    ADVANCED("Avanzado", 50, 1.2f)
}

enum class BodyFocus(val label: String) {
    FULL_BODY("Cuerpo completo"),
    LEGS_GLUTES("Piernas y glúteos"),
    UPPER_BODY("Tren superior"),
    CORE("Abdomen y core"),
    CARDIO("Cardio"),
    MOBILITY("Movilidad")
}

enum class EquipmentType(val label: String) {
    NONE("Sin equipo"),
    MAT("Colchoneta o toalla"),
    CHAIR("Silla firme")
}

enum class RoutineBanner {
    HERO,
    STRENGTH,
    CARDIO,
    MOBILITY
}

data class Exercise(
    val id: String,
    val name: String,
    val shortSummary: String,
    val focus: BodyFocus,
    val difficulty: DifficultyLevel,
    val equipment: EquipmentType,
    val defaultDurationSec: Int,
    val repsHint: String,
    val caloriesPerMinute: Double,
    val musclesWorked: List<String>,
    val steps: List<String>,
    val formTip: String,
    val easierAlternative: String,
    val goals: Set<FitnessGoal>
)

data class RoutineExerciseItem(
    val exercise: Exercise,
    val workSeconds: Int,
    val restSeconds: Int
)

data class SuggestedRoutine(
    val id: String,
    val title: String,
    val tagline: String,
    val goal: FitnessGoal,
    val level: DifficultyLevel,
    val targetMinutes: Int,
    val items: List<RoutineExerciseItem>,
    val estimatedCalories: Int,
    val banner: RoutineBanner
) {
    val totalSeconds: Int
        get() = items.sumOf { it.workSeconds + it.restSeconds } - (items.lastOrNull()?.restSeconds ?: 0)

    val actualMinutes: Int
        get() = (totalSeconds / 60).coerceAtLeast(1)
}

data class UserPreferences(
    val selectedGoal: FitnessGoal = FitnessGoal.STAY_FIT,
    val selectedLevel: DifficultyLevel = DifficultyLevel.BEGINNER,
    val selectedMinutes: Int = 15,
    val restSeconds: Int = 15,
    val hapticsEnabled: Boolean = true,
    val favoriteIds: Set<String> = emptySet(),
    val completedSessions: Int = 0,
    val totalMinutesTrained: Int = 0
)
