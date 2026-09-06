package ru.dedmos.fitnesstracker.presentation.navigation

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.dedmos.fitnesstracker.presentation.ActivityInfoScreen.InfoScreen
import ru.dedmos.fitnesstracker.presentation.MainScreen
import ru.dedmos.fitnesstracker.presentation.MapScreen

@Composable
fun NavGraph(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ){
        composable(Screen.Main.route){
            MainScreen(
                addActivity ={
                    navController.navigate(Screen.DoActivity.route)
                },
                openActivity = {navController.navigate(Screen.InfoActivity.createRoute(it))}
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
    }
}

sealed class Screen(val route: String){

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


}