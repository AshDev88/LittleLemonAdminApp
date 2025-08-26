package com.example.littlelemonadminapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.littlelemonadminapp.ui.navigate.Screen

@Composable
fun MainScreen(caffeViewModel: CaffeViewModel,navController: NavController){
    var boxSize =180.dp

    Column(modifier = Modifier.fillMaxSize().padding(4.dp).background(color = Color.Green)) {
        Text("LittleLemon")
        LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.fillMaxSize().padding(top = 80.dp)) {
            item {
                Card (modifier = Modifier.size(boxSize).padding(4.dp), colors = CardDefaults.cardColors(Color.White)){
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center ){

                        Button(modifier = Modifier.fillMaxWidth().padding(4.dp), colors = ButtonDefaults.buttonColors(),
                            onClick = {navController.navigate(Screen.CategoryScreen.route)}) {
                            Text("Add Category", fontSize = 20.sp)
                        }

                    }
                }

            }
            item {
                Card (modifier = Modifier.size(boxSize).background(color = Color.Blue).padding(4.dp)){
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                        Button(modifier = Modifier.fillMaxWidth().padding(4.dp),
                            onClick = {caffeViewModel.loadCategoryList()
                                navController.navigate(Screen.ProductScreen.route)}) {
                            Text("Add Product", fontSize = 20.sp)
                        }

                    }
                }

            }
            item {
                Card (modifier = Modifier.size(boxSize).background(color = Color.Blue).padding(4.dp)){
                    Box(modifier = Modifier.fillMaxSize().padding(4.dp), contentAlignment = Alignment.Center){
                        Button(modifier = Modifier.fillMaxWidth().padding(4.dp), onClick = {}) {
                            Text("Update Category", fontSize = 16.sp)
                        }

                    }
                }

            }
            item {
                Card (modifier = Modifier.size(boxSize).background(color = Color.Blue).padding(4.dp)){
                    Box(modifier = Modifier.fillMaxSize().padding(4.dp), contentAlignment = Alignment.Center){
                        Button(modifier = Modifier.fillMaxWidth().padding(4.dp), onClick = {
                            caffeViewModel.loadCategoryList()
                            navController.navigate(Screen.UpdateProductScreen.route)
                        }) {
                            Text("Update Product", fontSize = 16.sp)
                        }

                    }
                }

            }
        }
    }

}