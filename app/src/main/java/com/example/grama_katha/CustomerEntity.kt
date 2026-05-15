package com.example.grama_katha

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
data class CustomerEntity(

    @PrimaryKey(autoGenerate = true)

    val id: Int = 0,

    val name: String,

    val phone: String,

    val due: String,

    val imageUri: String
)