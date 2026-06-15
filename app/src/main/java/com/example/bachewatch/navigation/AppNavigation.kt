package com.example.bachewatch.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.bachewatch.screens.HomeScreen
import com.example.bachewatch.screens.ListaReportesScreen
import com.example.bachewatch.screens.ReporteScreen
import com.example.bachewatch.viewmodel.ReporteViewModel

@Composable
fun AppNavigation(
    viewModel: ReporteViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Home.route
    ) {

        composable(
            Routes.Home.route
        ) {

            HomeScreen(

                onReportarClick = {
                    navController.navigate(
                        Routes.Reporte.route
                    )
                },

                onVerReportesClick = {
                    navController.navigate(
                        Routes.ListaReportes.route
                    )
                }
            )
        }

        composable(
            Routes.Reporte.route
        ) {

            ReporteScreen(
                viewModel = viewModel
            )
        }

        composable(
            Routes.ListaReportes.route
        ) {
            ListaReportesScreen(
                viewModel = viewModel
            )
        }
    }
}