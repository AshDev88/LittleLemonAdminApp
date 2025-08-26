package com.example.littlelemonadminapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Button
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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

    Column(modifier = Modifier.fillMaxSize().background(color=Color.Cyan),Arrangement.Center,Alignment.CenterHorizontally) {

        Box(){
            Button(onClick = {expanded=true}, modifier = Modifier.fillMaxWidth()) {
                Text(text = selectedText)
            }
        DropdownMenu(expanded = expanded, onDismissRequest = {expanded=false}) {
            categoryList.forEach { item->
                DropdownMenuItem(

                    onClick = {
                        selectedText = item.name
                        expanded=false
                    }

                ) {Text(text = item.name)}
            }

        }}

    }



}