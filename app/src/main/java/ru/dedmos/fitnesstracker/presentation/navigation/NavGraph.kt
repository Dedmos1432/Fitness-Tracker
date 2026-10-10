package ru.dedmos.fitnesstracker.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.dedmos.fitnesstracker.presentation.activityinfo.InfoScreen
import ru.dedmos.fitnesstracker.presentation.activitylist.MainScreen
import ru.dedmos.fitnesstracker.presentation.auth.AuthViewModel
import ru.dedmos.fitnesstracker.presentation.auth.LoginScreen
import ru.dedmos.fitnesstracker.presentation.auth.RegistrationScreen
import ru.dedmos.fitnesstracker.presentation.auth.StartScreen
import ru.dedmos.fitnesstracker.presentation.map.MapScreen
import ru.dedmos.fitnesstracker.presentation.profile.ChangePasswordScreen
import ru.dedmos.fitnesstracker.presentation.profile.ProfileScreen

@Composable
fun NavGraph(authViewModel: AuthViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val currentLogin by authViewModel.currentLogin.collectAsState()

    NavHost(
        navController = navController,
        startDestination = if (currentLogin.isNullOrBlank()) Screen.Start.route else Screen.Main.route
    ) {
        composable(Screen.Start.route) {
            StartScreen(
                onRegistration = navController::navigateToRegistration,
                onLogin = navController::navigateToLogin
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onBack = navController::popBackStack,
                onLoggedIn = navController::navigateToMainClearingBackStack
            )
        }

        composable(Screen.Registration.route) {
            RegistrationScreen(
                onBack = navController::popBackStack,
                onRegistered = navController::navigateToMainClearingBackStack
            )
        }

        composable(Screen.Main.route) {
            MainScreen(
                onStartActivity = { navController.navigate(Screen.TrackActivity.route) },
                onActivityClick = { navController.navigate(Screen.ActivityInfo.createRoute(it)) },
                onOpenProfile = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(Screen.TrackActivity.route) {
            MapScreen(onBack = navController::popBackStack)
        }

        composable(
            route = Screen.ActivityInfo.route,
            arguments = listOf(navArgument(ARG_ACTIVITY_ID) { type = NavType.IntType })
        ) { backStackEntry ->
            InfoScreen(
                activityId = backStackEntry.arguments?.getInt(ARG_ACTIVITY_ID) ?: 0,
                onBack = navController::popBackStack
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onSaved = navController::popBackStack,
                onLoggedOut = navController::navigateToStartClearingBackStack,
                onOpenChangePassword = { navController.navigate(Screen.ChangePassword.route) },
                onOpenActivities = navController::popBackStack
            )
        }

        composable(Screen.ChangePassword.route) {
            ChangePasswordScreen(
                onBack = navController::popBackStack,
                onApplied = navController::popBackStack
            )
        }
    }
}

private const val ARG_ACTIVITY_ID = "activity_id"

private fun NavHostController.navigateToLogin() = navigate(Screen.Login.route)

private fun NavHostController.navigateToRegistration() = navigate(Screen.Registration.route)

/** Логин/регистрация завершены — заменяем весь стек на главный экран. */
private fun NavHostController.navigateToMainClearingBackStack() = navigate(Screen.Main.route) {
    popUpTo(Screen.Start.route) { inclusive = true }
    launchSingleTop = true
}

/** Выход из профиля — стек очищается, чтобы кнопкой «назад» нельзя было вернуться внутрь. */
private fun NavHostController.navigateToStartClearingBackStack() = navigate(Screen.Start.route) {
    popUpTo(0) { inclusive = true }
    launchSingleTop = true
}

sealed class Screen(val route: String) {
    data object Start : Screen("start")
    data object Login : Screen("login")
    data object Registration : Screen("registration")
    data object Main : Screen("main")
    data object TrackActivity : Screen("track_activity")
    data object Profile : Screen("profile")
    data object ChangePassword : Screen("change_password")

    data object ActivityInfo : Screen("activity_info/{$ARG_ACTIVITY_ID}") {
        fun createRoute(activityId: Int): String = "activity_info/$activityId"
    }
}
