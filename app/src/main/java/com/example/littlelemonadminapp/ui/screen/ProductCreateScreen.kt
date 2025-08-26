package com.example.littlelemonadminapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.ui.component.ErrorScreen
import com.example.littlelemonadminapp.ui.component.LoadingScreen
import com.example.littlelemonadminapp.ui.navigate.Screen

@Composable
fun ProductCreateScreen(caffeViewModel: CaffeViewModel){
    when(val state = caffeViewModel.uiState){
        is CaffeViewModel.CategoryUiState.Loading-> LoadingScreen()
        is CaffeViewModel.CategoryUiState.Success->ProductAdd(state.Category)
        is CaffeViewModel.CategoryUiState.Error-> ErrorScreen(
            state.Message){
            caffeViewModel.loadCategoryList()}

    }



}

@Composable
fun ProductAdd(categoryList: List<Category>){
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Select Category") }
    var productName by remember { mutableStateOf("") }
    var productImage by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productQuantity by remember { mutableStateOf("") }
    var id by remember { mutableStateOf<Long?>(null)}







    Column(modifier = Modifier.fillMaxSize().background(color=Color.Cyan).padding(top = 100.dp),Arrangement.spacedBy(10.dp),Alignment.CenterHorizontally) {

        Box(){
            Button(onClick = {expanded=true}, modifier = Modifier.fillMaxWidth()) {
                Text(text = selectedText)
            }
        DropdownMenu(expanded = expanded, onDismissRequest = {expanded=false}) {
            categoryList.forEach { item->
                DropdownMenuItem(

                    onClick = {
                        selectedText = item.name
                        id=item.id
                        expanded=false
                    }

                ) {Text(text = item.name)}
            }

        }}

        TextField(value = productName, onValueChange = {productName=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductNAme")})
        TextField(value = productImage, onValueChange = {productImage=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductImage")})
        TextField(value = productDescription, onValueChange = {productDescription=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductDescription")})
        TextField(value = productPrice, onValueChange = {productPrice=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductPrice")})
        TextField(value = productQuantity, onValueChange = {productQuantity=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductQuantity")})
        Text("$id")





    }



}