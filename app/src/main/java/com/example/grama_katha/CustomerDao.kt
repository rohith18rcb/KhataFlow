package com.example.grama_katha

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CustomerDao {

    @Insert(
        onConflict =
            OnConflictStrategy.REPLACE
    )

    suspend fun insertCustomer(

        customer: CustomerEntity
    )

    @Query(
        "SELECT * FROM customers"
    )

    suspend fun getAllCustomers():
            List<CustomerEntity>
}