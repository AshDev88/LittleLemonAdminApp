package com.example.littlelemonadminapp.ui.screen

import android.R.id.message
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.littlelemonadminapp.data.dto.ProductSendDto
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.ui.component.ErrorScreen
import com.example.littlelemonadminapp.ui.component.LoadingScreen
import com.example.littlelemonadminapp.ui.navigate.Screen

@Composable
fun ProductCreateScreen(caffeViewModel: CaffeViewModel){
    when(val state = caffeViewModel.uiState){
        is CaffeViewModel.CategoryUiState.Loading-> LoadingScreen()
        is CaffeViewModel.CategoryUiState.Success->ProductAdd(state.Category,caffeViewModel)
        is CaffeViewModel.CategoryUiState.Error-> ErrorScreen(
            state.Message){
            caffeViewModel.loadCategoryList()}

    }



}

@Composable
fun ProductAdd(categoryList: List<Category>,caffeViewModel: CaffeViewModel){
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Select Category") }
    var productName by remember { mutableStateOf("") }
    var productImage by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productQuantity by remember { mutableStateOf("") }
    var id: Long? by remember { mutableStateOf(null) }
    val context = LocalContext.current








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

        TextField(value = productName, onValueChange = {productName=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductName")})
        TextField(value = productImage, onValueChange = {productImage=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductImage")})
        TextField(value = productDescription, onValueChange = {productDescription=it}, modifier = Modifier.fillMaxWidth(), label = {Text("ProductDescription")})
        TextField(value = productPrice, onValueChange = {productPrice=it}, modifier = Modifier.fillMaxWidth(), keyboardOptions= KeyboardOptions(keyboardType = KeyboardType.Number), label = {Text("ProductPrice")})
        TextField(value = productQuantity, onValueChange = {productQuantity=it}, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), label = {Text("ProductQuantity")})
        //Text("$id")
        Button(modifier = Modifier.fillMaxWidth().padding(4.dp), onClick = {
            if(productName.isNotBlank() && productImage.isNotBlank() && productDescription.isNotBlank()
                && !productPrice.isNullOrBlank()&& !productQuantity.isNullOrBlank()){

            val product =
            ProductSendDto(
                productName,
                productDescription,
                productImage,
                productPrice.toDouble(),
                productQuantity.toInt())
            id?.let {
                val errMsg = caffeViewModel.sendProduct(product, it) { message ->
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                }
                productImage=""
            }}
                else{
                   Toast.makeText(context, "Check input", Toast.LENGTH_SHORT).show()}



        }) {Text("Submit") }





    }



}