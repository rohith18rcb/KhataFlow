package com.example.grama_katha

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")

data class TransactionEntity(

    @PrimaryKey(autoGenerate = true)

    val id: Int = 0,

    val customerName: String,

    val type: String,

    val amount: String,

    val note: String,

    val date: String
)