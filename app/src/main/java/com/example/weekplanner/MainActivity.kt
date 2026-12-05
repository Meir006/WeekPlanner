package com.example.weekplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.weekplanner.ui.screens.DaysScreen
import com.example.weekplanner.ui.screens.PomodoroScreen
import com.example.weekplanner.ui.screens.SavedPlansScreen
import com.example.weekplanner.ui.screens.TasksScreen
import com.example.weekplanner.ui.screens.TipsScreen
import com.example.weekplanner.ui.theme.WeekPlannerTheme
import com.example.weekplanner.viewmodel.PlanViewModel
import com.example.weekplanner.viewmodel.PomodoroViewModel
import com.example.weekplanner.viewmodel.TaskViewModel
import com.example.weekplanner.viewmodel.TipsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: TaskViewModel = viewModel(factory = TaskViewModel.Factory)
            val tipsViewModel: TipsViewModel = viewModel(factory = TipsViewModel.Factory)
            val pomodoroViewModel: PomodoroViewModel = viewModel()
            val planViewModel: PlanViewModel = viewModel(factory = PlanViewModel.Factory)
            val isDark by viewModel.isDark.collectAsState()

            WeekPlannerTheme(darkTheme = isDark, dynamicColor = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "days") {

                        composable("days") {
                            DaysScreen(
                                isDark = isDark,
                                onToggleTheme = { viewModel.setDark(it) },
                                onTipsClick = { navController.navigate("tips") },
                                onPomodoroClick = { navController.navigate("pomodoro") },
                                onSavedClick = { navController.navigate("saved") },
                                onDayClick = { index -> navController.navigate("tasks/$index") }
                            )
                        }

                        composable("saved") {
                            SavedPlansScreen(
                                viewModel = planViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("tips") {
                            TipsScreen(
                                viewModel = tipsViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("pomodoro") {
                            PomodoroScreen(
                                viewModel = pomodoroViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = "tasks/{dayIndex}",
                            arguments = listOf(
                                navArgument("dayIndex") { type = NavType.IntType }
                            )
                        ) { taskElement ->
                            val dayIndex = taskElement.arguments?.getInt("dayIndex") ?: 0
                            TasksScreen(
                                dayIndex = dayIndex,
                                viewModel = viewModel,
                                planViewModel = planViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}