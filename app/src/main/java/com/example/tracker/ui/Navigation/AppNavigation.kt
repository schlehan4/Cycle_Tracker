package com.example.tracker.ui.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tracker.ui.view.StartView
import com.example.tracker.ui.view.CalenderView
import com.example.tracker.ui.view.DailyDataView

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "start"
    ) {

        composable("start") {
            StartView(
                onNavigateToCalenderView = {
                    navController.navigate("CalenderView")
                }
            )
        }


        composable("CalenderView") {
            CalenderView(
                onNavigateToAnalysisView = {
                    navController.navigate("DailyDataView")
                }
            )
        }

        composable("DailyDataView"){
            DailyDataView(
                    onNavigateToDailyData = {
                        navController.navigate("start")
                    }
            )
        }
    }
}