package com.example.grama_katha

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TransactionDao {

    @Insert

    suspend fun insertTransaction(
        transaction: TransactionEntity
    )

    @Query(
        "SELECT * FROM transactions ORDER BY id DESC"
    )

    suspend fun getAllTransactions():
            List<TransactionEntity>

    @Query(
        "SELECT * FROM transactions WHERE customerName = :name ORDER BY id DESC"
    )

    suspend fun getTransactionsForCustomer(
        name: String
    ): List<TransactionEntity>
}