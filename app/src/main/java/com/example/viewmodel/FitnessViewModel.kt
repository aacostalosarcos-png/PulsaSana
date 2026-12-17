package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ExerciseCatalog
import com.example.data.PreferencesRepository
import com.example.data.RoutineGenerator
import com.example.model.BodyFocus
import com.example.model.DifficultyLevel
import com.example.model.Exercise
import com.example.model.FitnessGoal
import com.example.model.SuggestedRoutine
import com.example.model.UserPreferences
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class WorkoutPhase {
    GET_READY,
    WORK,
    REST,
    COMPLETED
}

data class WorkoutSessionState(
    val routine: SuggestedRoutine? = null,
    val currentIndex: Int = 0,
    val phase: WorkoutPhase = WorkoutPhase.GET_READY,
    val remainingSeconds: Int = 5,
    val phaseTotalSeconds: Int = 5,
    val isPaused: Boolean = false,
    val phaseTransitionTick: Int = 0
) {
    val currentItem get() = routine?.items?.getOrNull(currentIndex)
    val nextItem get() = routine?.items?.getOrNull(currentIndex + 1)
    val progressFraction: Float
        get() = if (phaseTotalSeconds > 0) {
            (remainingSeconds.toFloat() / phaseTotalSeconds.toFloat()).coerceIn(0f, 1f)
        } else 0f
}

data class ExploreUiState(
    val query: String = "",
    val selectedFocus: BodyFocus? = null,
    val onlyFavorites: Boolean = false,
    val exercises: List<Exercise> = ExerciseCatalog.allExercises
)

class FitnessViewModel(application: Application) : AndroidViewModel(application) {

    private val preferencesRepository = PreferencesRepository(application.applicationContext)

    val preferences: StateFlow<UserPreferences> = preferencesRepository.preferencesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserPreferences()
        )

    private val _shuffleSeed = MutableStateFlow(0)

    val suggestedRoutine: StateFlow<SuggestedRoutine> = combine(
        preferences,
        _shuffleSeed
    ) { prefs, seed ->
        RoutineGenerator.generateSuggestedRoutine(
            goal = prefs.selectedGoal,
            level = prefs.selectedLevel,
            targetMinutes = prefs.selectedMinutes,
            restSeconds = prefs.restSeconds,
            seed = seed
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RoutineGenerator.generateSuggestedRoutine(
            goal = FitnessGoal.STAY_FIT,
            level = DifficultyLevel.BEGINNER,
            targetMinutes = 15,
            restSeconds = 15,
            seed = 0
        )
    )

    val quickCollections: StateFlow<List<SuggestedRoutine>> = combine(
        preferences,
        _shuffleSeed
    ) { prefs, _ ->
        RoutineGenerator.getQuickCollections(
            level = prefs.selectedLevel,
            restSeconds = prefs.restSeconds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RoutineGenerator.getQuickCollections(
            level = DifficultyLevel.BEGINNER,
            restSeconds = 15
        )
    )

    private val _searchQuery = MutableStateFlow("")
    private val _selectedFocus = MutableStateFlow<BodyFocus?>(null)
    private val _onlyFavorites = MutableStateFlow(false)

    val exploreState: StateFlow<ExploreUiState> = combine(
        _searchQuery,
        _selectedFocus,
        _onlyFavorites,
        preferences
    ) { query, focus, onlyFavs, prefs ->
        val normalized = query.trim().lowercase()
        val filtered = ExerciseCatalog.allExercises.filter { exercise ->
            val matchesFocus = focus == null || exercise.focus == focus
            val matchesFav = !onlyFavs || exercise.id in prefs.favoriteIds
            val matchesQuery = normalized.isEmpty() ||
                exercise.name.lowercase().contains(normalized) ||
                exercise.shortSummary.lowercase().contains(normalized) ||
                exercise.musclesWorked.any { it.lowercase().contains(normalized) } ||
                exercise.focus.label.lowercase().contains(normalized)
            matchesFocus && matchesFav && matchesQuery
        }
        ExploreUiState(
            query = query,
            selectedFocus = focus,
            onlyFavorites = onlyFavs,
            exercises = filtered
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ExploreUiState()
    )

    private val _workoutState = MutableStateFlow(WorkoutSessionState())
    val workoutState: StateFlow<WorkoutSessionState> = _workoutState.asStateFlow()

    private var timerJob: Job? = null
    private var recordedCompletionForSession = false

    fun updateGoal(goal: FitnessGoal) {
        viewModelScope.launch { preferencesRepository.updateGoal(goal) }
    }

    fun updateLevel(level: DifficultyLevel) {
        viewModelScope.launch { preferencesRepository.updateLevel(level) }
    }

    fun updateMinutes(minutes: Int) {
        viewModelScope.launch { preferencesRepository.updateMinutes(minutes) }
    }

    fun updateRestSeconds(seconds: Int) {
        viewModelScope.launch { preferencesRepository.updateRestSeconds(seconds) }
    }

    fun updateHaptics(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.updateHaptics(enabled) }
    }

    fun toggleFavorite(exerciseId: String) {
        viewModelScope.launch { preferencesRepository.toggleFavorite(exerciseId) }
    }

    fun shuffleSuggestion() {
        _shuffleSeed.value += 1
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectFocusFilter(focus: BodyFocus?) {
        _selectedFocus.value = focus
    }

    fun toggleOnlyFavorites() {
        _onlyFavorites.value = !_onlyFavorites.value
    }

    fun clearExploreFilters() {
        _searchQuery.value = ""
        _selectedFocus.value = null
        _onlyFavorites.value = false
    }

    fun startRoutine(routine: SuggestedRoutine) {
        timerJob?.cancel()
        recordedCompletionForSession = false
        _workoutState.value = WorkoutSessionState(
            routine = routine,
            currentIndex = 0,
            phase = WorkoutPhase.GET_READY,
            remainingSeconds = 5,
            phaseTotalSeconds = 5,
            isPaused = false,
            phaseTransitionTick = 1
        )
        startTimerLoop()
    }

    fun startSingleExercise(exercise: Exercise) {
        val prefs = preferences.value
        val routine = RoutineGenerator.buildSingleExerciseRoutine(
            exercise = exercise,
            level = prefs.selectedLevel,
            restSeconds = prefs.restSeconds
        )
        startRoutine(routine)
    }

    fun togglePause() {
        val current = _workoutState.value
        if (current.phase == WorkoutPhase.COMPLETED || current.routine == null) return
        _workoutState.value = current.copy(isPaused = !current.isPaused)
    }

    fun addExtraSeconds(extra: Int = 15) {
        val current = _workoutState.value
        if (current.phase == WorkoutPhase.COMPLETED || current.routine == null) return
        _workoutState.value = current.copy(
            remainingSeconds = current.remainingSeconds + extra,
            phaseTotalSeconds = maxOf(current.phaseTotalSeconds, current.remainingSeconds + extra)
        )
    }

    fun skipNext() {
        advancePhase(manualSkip = true)
    }

    fun skipPrevious() {
        val current = _workoutState.value
        val routine = current.routine ?: return
        val targetIndex = (current.currentIndex - 1).coerceAtLeast(0)
        val item = routine.items[targetIndex]
        _workoutState.value = current.copy(
            currentIndex = targetIndex,
            phase = WorkoutPhase.WORK,
            remainingSeconds = item.workSeconds,
            phaseTotalSeconds = item.workSeconds,
            isPaused = false,
            phaseTransitionTick = current.phaseTransitionTick + 1
        )
    }

    fun repeatCurrentRoutine() {
        val routine = _workoutState.value.routine ?: return
        startRoutine(routine)
    }

    fun stopWorkout() {
        timerJob?.cancel()
        timerJob = null
        _workoutState.value = WorkoutSessionState()
    }

    private fun startTimerLoop() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1_000L)
                val current = _workoutState.value
                if (current.routine == null || current.phase == WorkoutPhase.COMPLETED) {
                    break
                }
                if (current.isPaused) continue

                if (current.remainingSeconds > 1) {
                    _workoutState.value = current.copy(
                        remainingSeconds = current.remainingSeconds - 1
                    )
                } else {
                    advancePhase(manualSkip = false)
                }
            }
        }
    }

    private fun advancePhase(manualSkip: Boolean) {
        val current = _workoutState.value
        val routine = current.routine ?: return
        val items = routine.items
        if (items.isEmpty()) return

        when (current.phase) {
            WorkoutPhase.GET_READY -> {
                val first = items[0]
                _workoutState.value = current.copy(
                    currentIndex = 0,
                    phase = WorkoutPhase.WORK,
                    remainingSeconds = first.workSeconds,
                    phaseTotalSeconds = first.workSeconds,
                    phaseTransitionTick = current.phaseTransitionTick + 1
                )
            }
            WorkoutPhase.WORK -> {
                val currentItem = items[current.currentIndex]
                val isLast = current.currentIndex >= items.lastIndex
                if (isLast) {
                    completeRoutine(routine, current)
                } else if (!manualSkip && currentItem.restSeconds > 0) {
                    _workoutState.value = current.copy(
                        phase = WorkoutPhase.REST,
                        remainingSeconds = currentItem.restSeconds,
                        phaseTotalSeconds = currentItem.restSeconds,
                        phaseTransitionTick = current.phaseTransitionTick + 1
                    )
                } else {
                    val nextIdx = current.currentIndex + 1
                    val nextItem = items[nextIdx]
                    _workoutState.value = current.copy(
                        currentIndex = nextIdx,
                        phase = WorkoutPhase.WORK,
                        remainingSeconds = nextItem.workSeconds,
                        phaseTotalSeconds = nextItem.workSeconds,
                        phaseTransitionTick = current.phaseTransitionTick + 1
                    )
                }
            }
            WorkoutPhase.REST -> {
                val nextIdx = (current.currentIndex + 1).coerceAtMost(items.lastIndex)
                val nextItem = items[nextIdx]
                _workoutState.value = current.copy(
                    currentIndex = nextIdx,
                    phase = WorkoutPhase.WORK,
                    remainingSeconds = nextItem.workSeconds,
                    phaseTotalSeconds = nextItem.workSeconds,
                    phaseTransitionTick = current.phaseTransitionTick + 1
                )
            }
            WorkoutPhase.COMPLETED -> Unit
        }
    }

    private fun completeRoutine(routine: SuggestedRoutine, current: WorkoutSessionState) {
        timerJob?.cancel()
        _workoutState.value = current.copy(
            phase = WorkoutPhase.COMPLETED,
            remainingSeconds = 0,
            isPaused = false,
            phaseTransitionTick = current.phaseTransitionTick + 1
        )
        if (!recordedCompletionForSession) {
            recordedCompletionForSession = true
            viewModelScope.launch {
                preferencesRepository.recordCompletedWorkout(routine.actualMinutes)
            }
        }
    }
}
