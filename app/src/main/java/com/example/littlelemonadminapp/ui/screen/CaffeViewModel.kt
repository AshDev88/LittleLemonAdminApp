package com.example.littlelemonadminapp.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.littlelemonadminapp.data.dto.CategorySendDto
import com.example.littlelemonadminapp.data.dto.ProductSendDto
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.data.model.Product
import com.example.littlelemonadminapp.data.network.ApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CaffeViewModel: ViewModel() {

    private val _category = MutableStateFlow<Category?>(null)
    val categorysend: StateFlow<Category?> = _category

    private val _categoryList = MutableStateFlow<List<Category>>(emptyList())
    val categoryList: StateFlow<List<Category>> = _categoryList

    private val _productList = MutableStateFlow<List<Product>>(emptyList())
    val productList: StateFlow<List<Product>> = _productList

    var categoryPost: Category? = null

    var uiState by mutableStateOf<CategoryUiState>(CategoryUiState.Loading)
        private set

    var product: Product? = null

    sealed class CategoryUiState{
        object Loading: CategoryUiState()
        data class Success(val Category: List<Category>): CategoryUiState()
        data class Error(val Message: String): CategoryUiState()
    }

    fun loadCategoryList(){
        viewModelScope.launch {
            try {
                _categoryList.value = ApiService.getCategoryList()
                uiState = CategoryUiState.Success(categoryList.value)

            }
            catch (e: Exception){
                uiState = CategoryUiState.Error("Failed to Load")
            }
        }
    }


    fun sendCategory(category: CategorySendDto){
        viewModelScope.launch {
            _category.value =  ApiService.postCategory(category)
        }
    }

    fun sendProduct(productSendDto: ProductSendDto,id: Long,onResult: (String)->Unit){
        viewModelScope.launch {
            val errMsg = ApiService.sendProduct(productSendDto,id)
            onResult(errMsg)


        }
    }


}