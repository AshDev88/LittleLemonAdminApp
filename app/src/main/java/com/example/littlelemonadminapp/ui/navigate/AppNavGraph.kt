package com.example.littlelemonadminapp.ui.navigate

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.ui.screen.CaffeViewModel
import com.example.littlelemonadminapp.ui.screen.CategoryCreateScreen
import com.example.littlelemonadminapp.ui.screen.MainScreen
import com.example.littlelemonadminapp.ui.screen.ProductCreateScreen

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
        composable(Screen.CategeryScreen.route){
            CategoryCreateScreen(caffeViewModel)
        }
        composable(Screen.ProductScreen.route){
            ProductCreateScreen(caffeViewModel)
        }

    }

}