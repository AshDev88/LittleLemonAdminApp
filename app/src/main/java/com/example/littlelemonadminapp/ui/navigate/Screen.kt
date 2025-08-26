package com.example.littlelemonadminapp.ui.navigate

sealed class Screen (val route: String){
    object Home: Screen("home")
    object Menu: Screen("menu")
    object CategoryScreen: Screen("category")
    object ProductScreen: Screen("product")
    object UpdateProductScreen: Screen("updateProduct")
}