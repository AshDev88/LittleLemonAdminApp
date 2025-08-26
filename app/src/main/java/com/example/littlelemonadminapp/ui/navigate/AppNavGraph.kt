package com.example.littlelemonadminapp.ui.navigate

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.littlelemonadminapp.ui.screen.CaffeViewModel
import com.example.littlelemonadminapp.ui.screen.CategoryCreateScreen
import com.example.littlelemonadminapp.ui.screen.MainScreen
import com.example.littlelemonadminapp.ui.screen.ProductCreateScreen
import com.example.littlelemonadminapp.ui.screen.UpdateProduct

@Composable
fun AppNavGraph(navController: NavHostController) {
    var caffeViewModel: CaffeViewModel= viewModel()
    NavHost(
        navController=navController,
        startDestination = Screen.Menu.route

    ){
        composable(Screen.Menu.route){
            MainScreen(caffeViewModel,navController=navController)

        }
        composable(Screen.CategoryScreen.route){
            CategoryCreateScreen(caffeViewModel)
        }
        composable(Screen.ProductScreen.route){
            ProductCreateScreen(caffeViewModel)
        }
        composable (Screen.UpdateProductScreen.route){
            UpdateProduct(caffeViewModel)
        }

    }

}