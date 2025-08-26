package com.example.littlelemonadminapp.ui.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.littlelemonadminapp.data.dto.CategorySendDto
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.data.network.ApiService
import java.nio.file.WatchEvent

@Composable
fun CategoryCreateScreen(caffeViewModel: CaffeViewModel){
    var context = LocalContext.current

    var categoryName by remember { mutableStateOf("") }
    var isavailable by remember { mutableStateOf(false) }
    val category by caffeViewModel.categorysend.collectAsState()
    var nameError by remember { mutableStateOf(false) }

    Column (modifier = Modifier.fillMaxSize().background(color = Color.Yellow),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {


        Column (modifier = Modifier.fillMaxWidth().padding(4.dp),Arrangement.Center,Alignment.CenterHorizontally){

            OutlinedTextField(
                value = categoryName, onValueChange = { nameError=false
                    categoryName = it   }, label = {Text("CategoryName")},
                isError = nameError
            )

            Switch(
                checked = isavailable,
                onCheckedChange = { isavailable = it}, modifier = Modifier.padding(10.dp)
            )

            Text(if (isavailable) "Available" else "Not available")
            Button(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                onClick = {
                    nameError=false
                    if(!categoryName.isNullOrBlank()){
                    var ca: CategorySendDto = CategorySendDto(categoryName, isavailable)
                    caffeViewModel.sendCategory(ca)
                        Toast.makeText(context, "${categoryName} Added", Toast.LENGTH_SHORT).show()
                }
                    else{
                        nameError=true
                        Toast.makeText(context, "Check input", Toast.LENGTH_SHORT).show()


                }
                          },
            ) {
                Text("Add Category")
            }


        }
    }



}