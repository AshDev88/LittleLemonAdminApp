package com.example.littlelemonadminapp.data.model

data class Product(var id: Long,
                   var name: String,
                   var description: String,
                   var imageUrl: String,
                   var price: Double,
                   var quantity: Int,
                   var available: Boolean)
