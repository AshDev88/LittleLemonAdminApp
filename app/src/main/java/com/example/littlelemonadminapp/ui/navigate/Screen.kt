package com.example.littlelemonadminapp.ui.navigate

sealed class Screen (val route: String){
    object Home: Screen("home")
    object Menu: Screen("menu")
    object CategeryScreen: Screen("category")
    object ProductScreen: Screen("product")
}