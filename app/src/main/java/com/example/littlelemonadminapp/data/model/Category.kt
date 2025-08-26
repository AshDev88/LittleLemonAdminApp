package com.example.littlelemonadminapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Category(var id: Long,var name: String,var available: Boolean,var products:List<Product>){}
