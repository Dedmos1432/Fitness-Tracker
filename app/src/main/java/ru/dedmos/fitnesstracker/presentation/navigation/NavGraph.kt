package ru.dedmos.fitnesstracker.presentation.navigation

import android.os.Bundle
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraph
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.data.DataStoreManager
import ru.dedmos.fitnesstracker.data.dataStore
import ru.dedmos.fitnesstracker.domain.UseCases.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.presentation.ActivityInfoScreen.InfoScreen
import ru.dedmos.fitnesstracker.presentation.LoginScreen
import ru.dedmos.fitnesstracker.presentation.MainScreen
import ru.dedmos.fitnesstracker.presentation.MapScreen
import ru.dedmos.fitnesstracker.presentation.RegistrationScreen
import ru.dedmos.fitnesstracker.presentation.StartScreen
import ru.dedmos.fitnesstracker.presentation.profile.ChangePasswordScreen
import ru.dedmos.fitnesstracker.presentation.profile.ProfileScreen
import javax.inject.Inject

@Composable
fun NavGraph(
    authViewModel: AuthViewModel = hiltViewModel()
){
    val navController = rememberNavController()


    val login by authViewModel.login.collectAsState()

    val startDestination =
        if (login.isEmpty()) {
            Screen.StartScreen.route
        } else {
            Screen.Main.route
        }
    NavHost(
        navController = navController,
        startDestination = startDestination
    ){


        composable(Screen.ChangePasswordScreen.route) {
            ChangePasswordScreen(
                onBack = {
                    navController.popBackStack()
                },
                apply = {
                    navController.popBackStack()
                }
            )

        }

        composable(Screen.ProfileScreen.route) {
            ProfileScreen(
                afterSave = {
                    navController.popBackStack()
                },
                logout = {
                    navController.popBackStack()
                },
                toMain = {
                    navController.popBackStack()
                },
                toChangePassword = {
                    navController.navigate(Screen.ChangePasswordScreen.route)
                }
            )
        }


        composable(Screen.StartScreen.route){
            StartScreen(
                onRegistration = {
                    navController.navigate(Screen.RegistrationScreen.route)
                },
                onLogIn = {
                    navController.navigate(Screen.LogIn.route)
                }
            )

        }

        composable(Screen.LogIn.route){
            LoginScreen(
                finish ={
                    navController.navigate(Screen.Main.route){
                        popUpTo(Screen.StartScreen.route){
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onBack = {
                    navController.popBackStack()

                }
            )
        }


        composable(Screen.Main.route){
            MainScreen(
                addActivity ={
                    navController.navigate(Screen.DoActivity.route)
                },
                openActivity = {navController.navigate(Screen.InfoActivity.createRoute(it))},
                toProfile = {navController.navigate(Screen.ProfileScreen.route)}
            )
        }
        composable(Screen.DoActivity.route){
            MapScreen(
                onBack = {navController.popBackStack()}
            )
        }
        composable(Screen.InfoActivity.route) {
            val activityId = Screen.InfoActivity.getActivityId(it.arguments)
            InfoScreen(
                activityId = activityId,
                back = {navController.popBackStack()}
            )
        }

        composable(Screen.RegistrationScreen.route){
            RegistrationScreen(
                successRegistration = {
                    navController.navigate(Screen.Main.route){
                        popUpTo(Screen.StartScreen.route){
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

sealed class Screen(val route: String){

    data object ChangePasswordScreen: Screen("change_password")

    data object ProfileScreen: Screen("profile")

    data object StartScreen: Screen("start")

    data object LogIn: Screen("login")

    data object Main: Screen("main")

    data object DoActivity: Screen("do_activity")

    data object InfoActivity: Screen("info_activity/{activity_id}"){

        fun createRoute(activityId: Int) : String{
            return "info_activity/$activityId"

        }

        fun getActivityId(arguments: Bundle?): Int{
            return arguments?.getString("activity_id")?.toInt() ?: 0
        }
    }

    data object RegistrationScreen : Screen("registration")


}