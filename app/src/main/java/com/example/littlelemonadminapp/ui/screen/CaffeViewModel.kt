package com.example.littlelemonadminapp.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.littlelemonadminapp.data.dto.CategorySendDto
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.data.network.ApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CaffeViewModel: ViewModel() {

    private val _category = MutableStateFlow<Category?>(null)
    val categorysend: StateFlow<Category?> = _category

    var categoryPost: Category? = null


    fun sendCategory(category: CategorySendDto){
        viewModelScope.launch {
            _category.value =  ApiService.postCategory(category)
        }
    }


}