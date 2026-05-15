package com.example.grama_katha

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(

    entities = [

        CustomerEntity::class,

        TransactionEntity::class
    ],

    version = 2,

    exportSchema = false
)

abstract class KhataDatabase :
    RoomDatabase() {

    abstract fun customerDao():
            CustomerDao

    abstract fun transactionDao():
            TransactionDao

    companion object {

        @Volatile

        private var INSTANCE:
                KhataDatabase? = null

        fun getDatabase(
            context: Context
        ): KhataDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(

                    context.applicationContext,

                    KhataDatabase::class.java,

                    "khata_database"

                )

                    .fallbackToDestructiveMigration()

                    .build()

                INSTANCE = instance

                instance
            }
        }
    }
}