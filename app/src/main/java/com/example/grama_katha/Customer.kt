package com.example.grama_katha

data class Customer(

    val name: String,

    val phone: String,

    val due: String = "₹0",

    val imageUri: String = ""
)