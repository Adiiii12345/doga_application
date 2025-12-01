package com.example.doga_application.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.doga_application.screens.HomeScreen
import com.example.doga_application.screens.LoginScreen
import com.example.doga_application.screens.SettingsScreen
import com.example.doga_application.data.UserRepository
import com.example.doga_application.screens.SettingsRepository

@Composable
fun NavGraph(navController: NavHostController, context: Context) {

    val userRepo = UserRepository(context)
    val settingsRepo = SettingsRepository(context)

    val startDestination = if (userRepo.isLoggedIn()) "home" else "login"

    NavHost(navController = navController, startDestination = startDestination) {

        composable("login") {
            LoginScreen(navController, userRepo)
        }

        composable("home") {
            HomeScreen(navController, userRepo)
        }

         composable("settings") {
           SettingsScreen(navController, settingsRepo)
        }
    }
}