package com.example.littlelemonadminapp.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductSendDto(var name: String,
    var description: String,
    var imageUrl: String,
    var price: Double,
    var quantity: Int,
    var available: Boolean)
