package com.example.data

import com.example.model.BodyFocus
import com.example.model.DifficultyLevel
import com.example.model.Exercise
import com.example.model.FitnessGoal
import com.example.model.RoutineBanner
import com.example.model.RoutineExerciseItem
import com.example.model.SuggestedRoutine
import kotlin.math.roundToInt
import kotlin.random.Random

object RoutineGenerator {

    fun generateSuggestedRoutine(
        goal: FitnessGoal,
        level: DifficultyLevel,
        targetMinutes: Int,
        restSeconds: Int,
        seed: Int = 0
    ): SuggestedRoutine {
        val workDuration = level.baseWorkSeconds
        val cycleSeconds = (workDuration + restSeconds).coerceAtLeast(30)
        val desiredExerciseCount = ((targetMinutes * 60) / cycleSeconds).coerceIn(5, 16)

        val eligibleByLevel = ExerciseCatalog.allExercises.filter { exercise ->
            when (level) {
                DifficultyLevel.BEGINNER -> exercise.difficulty == DifficultyLevel.BEGINNER ||
                    (exercise.difficulty == DifficultyLevel.INTERMEDIATE && exercise.focus != BodyFocus.FULL_BODY)
                DifficultyLevel.INTERMEDIATE -> true
                DifficultyLevel.ADVANCED -> true
            }
        }

        val goalMatches = eligibleByLevel.filter { goal in it.goals }
        val pool = if (goalMatches.size >= 5) goalMatches else eligibleByLevel

        val random = Random(seed * 31 + goal.ordinal * 17 + level.ordinal * 7 + targetMinutes)

        val warmupPool = eligibleByLevel.filter {
            it.focus == BodyFocus.MOBILITY || it.id == "jumping_jacks" || it.id == "lateral_shuffles"
        }.shuffled(random)

        val cooldownPool = eligibleByLevel.filter {
            it.focus == BodyFocus.MOBILITY
        }.shuffled(random)

        val mainPool = pool.filter {
            if (goal == FitnessGoal.MOBILITY_POSTURE) true else it.focus != BodyFocus.MOBILITY
        }.sortedByDescending { ex ->
            val levelBoost = if (ex.difficulty == level) 2 else 0
            val goalBoost = if (goal in ex.goals) 2 else 0
            levelBoost + goalBoost
        }.chunked(4).flatMap { it.shuffled(random) }

        val selected = mutableListOf<Exercise>()

        // 1. Opening activation exercise
        if (goal != FitnessGoal.MOBILITY_POSTURE) {
            warmupPool.firstOrNull { it.focus == BodyFocus.CARDIO }?.let { selected.add(it) }
        } else {
            warmupPool.firstOrNull { it.focus == BodyFocus.MOBILITY }?.let { selected.add(it) }
        }

        // 2. Main alternating body-focus exercises
        val coreSlots = (desiredExerciseCount - selected.size - 1).coerceAtLeast(3)
        var mainIdx = 0
        while (selected.size < coreSlots + 1 && mainPool.isNotEmpty()) {
            val candidate = mainPool[mainIdx % mainPool.size]
            mainIdx++
            if (selected.none { it.id == candidate.id } || selected.size >= mainPool.size) {
                if (selected.lastOrNull()?.id != candidate.id) {
                    selected.add(candidate)
                }
            }
            if (mainIdx > mainPool.size * 3) break
        }

        // 3. Closing mobility / decompression stretch
        val closing = cooldownPool.firstOrNull { ex -> selected.none { it.id == ex.id } }
            ?: cooldownPool.firstOrNull()
        if (closing != null && selected.size < desiredExerciseCount) {
            selected.add(closing)
        }

        val items = selected.mapIndexed { index, exercise ->
            val adjustedWork = when {
                exercise.focus == BodyFocus.MOBILITY -> 45
                index == 0 && goal != FitnessGoal.MOBILITY_POSTURE -> (workDuration - 5).coerceAtLeast(25)
                else -> workDuration
            }
            RoutineExerciseItem(
                exercise = exercise,
                workSeconds = adjustedWork,
                restSeconds = if (index == selected.lastIndex) 0 else restSeconds
            )
        }

        val estimatedKcal = items.sumOf { item ->
            (item.exercise.caloriesPerMinute * (item.workSeconds / 60.0) * level.intensityFactor)
        }.roundToInt().coerceAtLeast(25)

        val (title, tagline, banner) = when (goal) {
            FitnessGoal.STAY_FIT -> Triple(
                "Circuito Integral en Casa",
                "Equilibrio inteligente de piernas, core, torso y pulso sin equipo.",
                RoutineBanner.HERO
            )
            FitnessGoal.TONE_STRENGTH -> Triple(
                "Fuerza Funcional sin Pesas",
                "Tonifica todo el cuerpo con control muscular y cero máquinas.",
                RoutineBanner.STRENGTH
            )
            FitnessGoal.CARDIO_BURN -> Triple(
                "Cardio Activo en Casa",
                "Intervalos dinámicos para elevar energía y quemar calorías.",
                RoutineBanner.CARDIO
            )
            FitnessGoal.MOBILITY_POSTURE -> Triple(
                "Movilidad y Espalda Sana",
                "Secuencia fluida para liberar tensión, abrir caderas y cuidar tu postura.",
                RoutineBanner.MOBILITY
            )
        }

        return SuggestedRoutine(
            id = "suggested_${goal.name}_${level.name}_${targetMinutes}_$seed",
            title = title,
            tagline = tagline,
            goal = goal,
            level = level,
            targetMinutes = targetMinutes,
            items = items,
            estimatedCalories = estimatedKcal,
            banner = banner
        )
    }

    fun getQuickCollections(level: DifficultyLevel, restSeconds: Int): List<SuggestedRoutine> {
        return listOf(
            buildCustomRoutine(
                id = "col_strength_express",
                title = "Fuerza sin equipo",
                tagline = "Piernas, empuje y espalda en 12 min",
                goal = FitnessGoal.TONE_STRENGTH,
                level = level,
                targetMinutes = 12,
                banner = RoutineBanner.STRENGTH,
                restSeconds = restSeconds,
                exerciseIds = listOf(
                    "sq_classic",
                    "pushups",
                    "glute_bridge",
                    "superman_hold",
                    "lunge_alt",
                    "plank_forearm",
                    "chair_dips"
                )
            ),
            buildCustomRoutine(
                id = "col_cardio_spark",
                title = "Cardio exprés",
                tagline = "Activa tu metabolismo en 10 min",
                goal = FitnessGoal.CARDIO_BURN,
                level = level,
                targetMinutes = 10,
                banner = RoutineBanner.CARDIO,
                restSeconds = restSeconds,
                exerciseIds = listOf(
                    "jumping_jacks",
                    "lateral_shuffles",
                    "high_knees",
                    "mountain_climbers",
                    "sq_classic",
                    "bicycle_crunch"
                )
            ),
            buildCustomRoutine(
                id = "col_mobility_reset",
                title = "Pausa activa y postura",
                tagline = "Ideal tras horas frente a pantallas",
                goal = FitnessGoal.MOBILITY_POSTURE,
                level = DifficultyLevel.BEGINNER,
                targetMinutes = 10,
                banner = RoutineBanner.MOBILITY,
                restSeconds = 10,
                exerciseIds = listOf(
                    "cat_cow",
                    "thoracic_open",
                    "hip_flexor_stretch",
                    "glute_bridge",
                    "dead_bug",
                    "child_pose_reach"
                )
            )
        )
    }

    fun buildSingleExerciseRoutine(exercise: Exercise, level: DifficultyLevel, restSeconds: Int): SuggestedRoutine {
        val work = if (exercise.focus == BodyFocus.MOBILITY) 45 else level.baseWorkSeconds
        val rounds = 3
        val items = (1..rounds).map { round ->
            RoutineExerciseItem(
                exercise = exercise,
                workSeconds = work,
                restSeconds = if (round == rounds) 0 else restSeconds
            )
        }
        val kcal = (exercise.caloriesPerMinute * (work * rounds / 60.0) * level.intensityFactor)
            .roundToInt()
            .coerceAtLeast(10)

        return SuggestedRoutine(
            id = "single_${exercise.id}",
            title = "Práctica: ${exercise.name}",
            tagline = "3 series enfocadas en dominar la técnica",
            goal = exercise.goals.firstOrNull() ?: FitnessGoal.STAY_FIT,
            level = level,
            targetMinutes = ((work * rounds + restSeconds * (rounds - 1)) / 60).coerceAtLeast(2),
            items = items,
            estimatedCalories = kcal,
            banner = when (exercise.focus) {
                BodyFocus.CARDIO -> RoutineBanner.CARDIO
                BodyFocus.MOBILITY -> RoutineBanner.MOBILITY
                else -> RoutineBanner.STRENGTH
            }
        )
    }

    private fun buildCustomRoutine(
        id: String,
        title: String,
        tagline: String,
        goal: FitnessGoal,
        level: DifficultyLevel,
        targetMinutes: Int,
        banner: RoutineBanner,
        restSeconds: Int,
        exerciseIds: List<String>
    ): SuggestedRoutine {
        val exercises = exerciseIds.mapNotNull { ExerciseCatalog.findById(it) }
        val items = exercises.mapIndexed { index, exercise ->
            val work = if (exercise.focus == BodyFocus.MOBILITY) 45 else level.baseWorkSeconds
            RoutineExerciseItem(
                exercise = exercise,
                workSeconds = work,
                restSeconds = if (index == exercises.lastIndex) 0 else restSeconds
            )
        }
        val kcal = items.sumOf {
            it.exercise.caloriesPerMinute * (it.workSeconds / 60.0) * level.intensityFactor
        }.roundToInt().coerceAtLeast(20)

        return SuggestedRoutine(
            id = id,
            title = title,
            tagline = tagline,
            goal = goal,
            level = level,
            targetMinutes = targetMinutes,
            items = items,
            estimatedCalories = kcal,
            banner = banner
        )
    }
}
