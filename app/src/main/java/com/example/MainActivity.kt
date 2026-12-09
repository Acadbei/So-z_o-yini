package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.WordCategory
import com.example.ui.game.GameScreen
import com.example.ui.game.HangmanViewModel
import com.example.ui.home.HomeScreen
import com.example.ui.stats.StatsScreen
import com.example.ui.theme.SozTopishTheme

object Routes {
    const val HOME = "home"
    const val STATS = "stats"
    const val GAME = "game/{categoryId}"

    fun gameRoute(categoryId: String): String = "game/$categoryId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: HangmanViewModel = viewModel()
            val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()

            LaunchedEffect(isDarkTheme) {
                val style = if (isDarkTheme) {
                    SystemBarStyle.dark(Color.TRANSPARENT)
                } else {
                    SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                }
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }

            SozTopishTheme(darkTheme = isDarkTheme) {
                SozTopishApp(
                    viewModel = viewModel,
                    isDarkTheme = isDarkTheme
                )
            }
        }
    }
}

@Composable
fun SozTopishApp(
    viewModel: HangmanViewModel,
    isDarkTheme: Boolean
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val gameState by viewModel.gameState.collectAsStateWithLifecycle()
    val statistics by viewModel.statistics.collectAsStateWithLifecycle()

    val showTopLevelNav = currentRoute == Routes.HOME || currentRoute == Routes.STATS

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = if (showTopLevelNav) {
                WindowInsets.safeDrawing
            } else {
                WindowInsets(0, 0, 0, 0)
            },
            bottomBar = {
                if (showTopLevelNav && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        NavigationBarItem(
                            selected = currentRoute == Routes.HOME,
                            onClick = {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == Routes.HOME) {
                                        Icons.Filled.Extension
                                    } else {
                                        Icons.Outlined.Extension
                                    },
                                    contentDescription = stringResource(R.string.nav_play)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_play)) },
                            modifier = Modifier.testTag("nav_play_tab")
                        )
                        NavigationBarItem(
                            selected = currentRoute == Routes.STATS,
                            onClick = {
                                navController.navigate(Routes.STATS) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == Routes.STATS) {
                                        Icons.Filled.BarChart
                                    } else {
                                        Icons.Outlined.BarChart
                                    },
                                    contentDescription = stringResource(R.string.nav_stats)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_stats)) },
                            modifier = Modifier.testTag("nav_stats_tab")
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        NavigationRailItem(
                            selected = currentRoute == Routes.HOME,
                            onClick = {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == Routes.HOME) {
                                        Icons.Filled.Extension
                                    } else {
                                        Icons.Outlined.Extension
                                    },
                                    contentDescription = stringResource(R.string.nav_play)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_play)) }
                        )
                        NavigationRailItem(
                            selected = currentRoute == Routes.STATS,
                            onClick = {
                                navController.navigate(Routes.STATS) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == Routes.STATS) {
                                        Icons.Filled.BarChart
                                    } else {
                                        Icons.Outlined.BarChart
                                    },
                                    contentDescription = stringResource(R.string.nav_stats)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_stats)) }
                        )
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    enterTransition = { fadeIn(tween(200)) },
                    exitTransition = { fadeOut(tween(180)) },
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            statistics = statistics,
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = viewModel::toggleTheme,
                            onCategorySelected = { category ->
                                viewModel.startNewGame(category)
                                navController.navigate(Routes.gameRoute(category.id))
                            },
                            onQuickPlay = {
                                val randomCategory = WordCategory.entries.random()
                                viewModel.startNewGame(randomCategory)
                                navController.navigate(Routes.gameRoute(randomCategory.id))
                            }
                        )
                    }

                    composable(Routes.STATS) {
                        StatsScreen(
                            statistics = statistics,
                            onClearStats = viewModel::clearAllStatistics
                        )
                    }

                    composable(
                        route = Routes.GAME,
                        arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                    ) {
                        GameScreen(
                            gameState = gameState,
                            currentStreak = statistics.currentStreak,
                            onKeyTap = viewModel::guessLetter,
                            onHintClick = viewModel::revealHint,
                            onNextWord = { viewModel.startNewGame(gameState.category) },
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
