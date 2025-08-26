package com.example.littlelemonadminapp.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CategorySendDto(var name: String,var available: Boolean)
