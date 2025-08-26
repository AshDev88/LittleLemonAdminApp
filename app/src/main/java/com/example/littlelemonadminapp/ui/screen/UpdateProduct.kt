package com.example.littlelemonadminapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.example.littlelemonadminapp.R
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.data.model.Product
import com.example.littlelemonadminapp.ui.component.ErrorScreen
import com.example.littlelemonadminapp.ui.component.LoadingScreen

@Composable
fun UpdateProduct(caffeViewModel: CaffeViewModel) {

    when (val state = caffeViewModel.uiState) {
        is CaffeViewModel.CategoryUiState.Loading -> LoadingScreen()
        is CaffeViewModel.CategoryUiState.Success -> UpdateScreen(state.Category, caffeViewModel)
        is CaffeViewModel.CategoryUiState.Error -> ErrorScreen(
            state.Message
        ) {
            caffeViewModel.loadCategoryList()
        }

    }
}



@Composable
fun UpdateScreen(categoryList: List<Category>, caffeViewModel: CaffeViewModel){
var expanded by remember { mutableStateOf(false) }
    var expanded2 by remember { mutableStateOf(false) }
    var selectedCategory  by remember { mutableStateOf("Select Category") }
    var selectedProduct by remember {mutableStateOf("Select Product")}
    //var categoryList: List<Category> = caffeViewModel.categoryList.collectAsState() as List<Category>
    var productList: List<Product> by remember { mutableStateOf(emptyList()) }
    var product: Product? by remember { mutableStateOf(null) }
    var imageUrl by remember { mutableStateOf("") }



    Column(modifier = Modifier.fillMaxSize().padding(4.dp).padding(top = 100.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {

        Box() {
            Button(onClick = {expanded = true}, modifier = Modifier.fillMaxWidth()) {
                Text(selectedCategory)
            }
            DropdownMenu(expanded=expanded, onDismissRequest = {expanded=false}) {
                categoryList.forEach { item->
                    DropdownMenuItem(
                        onClick = {
                            selectedCategory = item.name
                            productList = item.products

                            expanded=false}
                    ) {
                        Text(item.name)
                    }
                }
            }
        }

        Box(){
            Button(onClick = {expanded2 = true}, modifier = Modifier.fillMaxWidth()) {
                Text(selectedProduct)
            }
            DropdownMenu(expanded =expanded2, onDismissRequest = {expanded2=false}) {
                productList.forEach {item->
                  DropdownMenuItem(onClick = {
                      selectedProduct=item.name
                      product=item
                      imageUrl=item.imageUrl
                      expanded2=false
                  }) { Text(item.name)}
                }
            }
        }

        AsyncImage(
            model = product?.imageUrl ,
            contentDescription = "ProductImage",
            placeholder = rememberAsyncImagePainter(R.drawable.loadbunny),
            error = rememberAsyncImagePainter(R.drawable.loadbunny),
            modifier = Modifier.size(300.dp)
        )


    }}

