package com.example.test

import android.content.Context
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.test.ui.screens.LoginScreen
import com.example.test.ui.screens.HomeScreen
import com.example.test.ui.screens.SettingsScreen
import com.example.test.ui.screens.UserRepository
import com.example.test.ui.screens.SettingsRepository
import com.example.test.ui.screens.AddHabitScreen
import com.example.test.ui.screens.Habit
import androidx.compose.runtime.mutableStateOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph(navController: NavHostController, context: Context) {

    val userRepo = UserRepository(context)
    val settingsRepo = SettingsRepository(context)
    var habit by remember { mutableStateOf<Habit?>(null) }

    val startDestination = if (userRepo.isLoggedIn()) "home" else "login"

    NavHost(navController = navController, startDestination = startDestination) {

        composable("login") {
            LoginScreen(navController, userRepo)
        }

        composable("home") {
            HomeScreen(navController, userRepo, habit, onDeleteHabit = { habit = null })
        }

        composable("settings") {
            SettingsScreen(navController, settingsRepo)
        }

        composable("addHabit") {
            AddHabitScreen(navController) { name, goal ->
                habit = Habit(name, goal)
            }
        }
    }
}
