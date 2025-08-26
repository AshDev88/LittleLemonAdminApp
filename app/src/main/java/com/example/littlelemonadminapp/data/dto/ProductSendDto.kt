package com.example.littlelemonadminapp.data.dto

data class ProductSendDto(var name: String,
    var description: String,
    var imageUrl: String,
    var price: Double,
    var quantity: Int,
    var available: Boolean)
