package com.example.bachewatch.navigation

sealed class Routes(val route: String) {

    object Home : Routes("home")

    object Reporte : Routes("reporte")

    object ListaReportes : Routes("lista_reportes")

    object Mapa : Routes("mapa")
}