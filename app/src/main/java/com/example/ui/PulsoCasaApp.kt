package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.ExerciseCatalog
import com.example.ui.screens.ExerciseDetailScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.WorkoutPlayerScreen
import com.example.viewmodel.FitnessViewModel

const val ROUTE_HOME = "home"
const val ROUTE_EXPLORE = "explore"
const val ROUTE_PROFILE = "profile"
const val ROUTE_EXERCISE_DETAIL = "exercise_detail/{exerciseId}"
const val ROUTE_WORKOUT_PLAYER = "workout_player"

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TOP_LEVEL_DESTINATIONS = listOf(
    TopLevelDestination(
        route = ROUTE_HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_item_home"
    ),
    TopLevelDestination(
        route = ROUTE_EXPLORE,
        labelRes = R.string.nav_explore,
        selectedIcon = Icons.Filled.FitnessCenter,
        unselectedIcon = Icons.Outlined.FitnessCenter,
        testTag = "nav_item_explore"
    ),
    TopLevelDestination(
        route = ROUTE_PROFILE,
        labelRes = R.string.nav_profile,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        testTag = "nav_item_profile"
    )
)

@Composable
fun PulsoCasaApp(
    viewModel: FitnessViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val suggestedRoutine by viewModel.suggestedRoutine.collectAsStateWithLifecycle()
    val quickCollections by viewModel.quickCollections.collectAsStateWithLifecycle()
    val exploreState by viewModel.exploreState.collectAsStateWithLifecycle()
    val workoutState by viewModel.workoutState.collectAsStateWithLifecycle()

    val isTopLevel = currentRoute in listOf(ROUTE_HOME, ROUTE_EXPLORE, ROUTE_PROFILE)

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openExerciseDetail(exerciseId: String) {
        navController.navigate("exercise_detail/$exerciseId")
    }

    fun launchWorkout() {
        navController.navigate(ROUTE_WORKOUT_PLAYER) {
            launchSingleTop = true
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavRail && isTopLevel) {
                NavigationRail(
                    modifier = Modifier
                        .fillMaxHeight()
                        .statusBarsPadding(),
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    TOP_LEVEL_DESTINATIONS.forEach { dest ->
                        val selected = currentRoute == dest.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(dest.route) },
                            modifier = Modifier.testTag(dest.testTag),
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = stringResource(dest.labelRes)
                                )
                            },
                            label = { Text(stringResource(dest.labelRes)) }
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = if (currentRoute == ROUTE_WORKOUT_PLAYER) {
                    WindowInsets(0, 0, 0, 0)
                } else {
                    WindowInsets.safeDrawing
                },
                bottomBar = {
                    if (!useNavRail && isTopLevel) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ) {
                            TOP_LEVEL_DESTINATIONS.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    modifier = Modifier.testTag(dest.testTag),
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = stringResource(dest.labelRes)
                                        )
                                    },
                                    label = { Text(stringResource(dest.labelRes)) }
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    composable(ROUTE_HOME) {
                        HomeScreen(
                            preferences = preferences,
                            suggestedRoutine = suggestedRoutine,
                            quickCollections = quickCollections,
                            onSelectGoal = viewModel::updateGoal,
                            onSelectLevel = viewModel::updateLevel,
                            onSelectMinutes = viewModel::updateMinutes,
                            onShuffleSuggestion = viewModel::shuffleSuggestion,
                            onStartRoutine = { routine ->
                                viewModel.startRoutine(routine)
                                launchWorkout()
                            },
                            onOpenExerciseDetail = ::openExerciseDetail,
                            onToggleFavorite = viewModel::toggleFavorite
                        )
                    }

                    composable(ROUTE_EXPLORE) {
                        ExploreScreen(
                            state = exploreState,
                            favoriteIds = preferences.favoriteIds,
                            onQueryChange = viewModel::updateSearchQuery,
                            onSelectFocus = viewModel::selectFocusFilter,
                            onToggleOnlyFavorites = viewModel::toggleOnlyFavorites,
                            onClearFilters = viewModel::clearExploreFilters,
                            onOpenExerciseDetail = ::openExerciseDetail,
                            onToggleFavorite = viewModel::toggleFavorite
                        )
                    }

                    composable(ROUTE_PROFILE) {
                        ProfileScreen(
                            preferences = preferences,
                            onSelectGoal = viewModel::updateGoal,
                            onSelectLevel = viewModel::updateLevel,
                            onSelectRestSeconds = viewModel::updateRestSeconds,
                            onToggleHaptics = viewModel::updateHaptics,
                            onOpenExerciseDetail = ::openExerciseDetail,
                            onToggleFavorite = viewModel::toggleFavorite
                        )
                    }

                    composable(
                        route = ROUTE_EXERCISE_DETAIL,
                        arguments = listOf(navArgument("exerciseId") { type = NavType.StringType })
                    ) { entry ->
                        val id = entry.arguments?.getString("exerciseId") ?: ""
                        val exercise = ExerciseCatalog.findById(id) ?: ExerciseCatalog.allExercises.first()
                        ExerciseDetailScreen(
                            exercise = exercise,
                            isFavorite = exercise.id in preferences.favoriteIds,
                            onBack = { navController.popBackStack() },
                            onToggleFavorite = { viewModel.toggleFavorite(exercise.id) },
                            onPracticeSingle = {
                                viewModel.startSingleExercise(exercise)
                                launchWorkout()
                            }
                        )
                    }

                    composable(ROUTE_WORKOUT_PLAYER) {
                        WorkoutPlayerScreen(
                            state = workoutState,
                            hapticsEnabled = preferences.hapticsEnabled,
                            onTogglePause = viewModel::togglePause,
                            onSkipNext = viewModel::skipNext,
                            onSkipPrevious = viewModel::skipPrevious,
                            onAddSeconds = { viewModel.addExtraSeconds(15) },
                            onRepeatRoutine = viewModel::repeatCurrentRoutine,
                            onExit = {
                                viewModel.stopWorkout()
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
