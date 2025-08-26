package com.example.littlelemonadminapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(var id: Long,
                   var name: String,
                   var description: String,
                   var imageUrl: String,
                   var price: Double,
                   var quantity: Int,
                   var available: Boolean)
