package com.example.grama_katha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.lifecycleScope
import com.example.grama_katha.ui.theme.Grama_kathaTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        val database =
            KhataDatabase.getDatabase(this)

        val customerDao =
            database.customerDao()

        setContent {

            Grama_kathaTheme {

                // CURRENT SCREEN

                var currentScreen by remember {

                    mutableStateOf("splash")
                }

                // CUSTOMER LIST

                var customerList by remember {

                    mutableStateOf(
                        mutableListOf<Customer>()
                    )
                }

                // SELECTED CUSTOMER

                var selectedCustomer by remember {

                    mutableStateOf<Customer?>(null)
                }

                // SPLASH SCREEN

                LaunchedEffect(Unit) {

                    delay(2000)

                    currentScreen = "home"
                }

                // LOAD CUSTOMERS

                LaunchedEffect(Unit) {

                    val savedCustomers =
                        customerDao
                            .getAllCustomers()

                    customerList =

                        savedCustomers.map {

                            Customer(

                                name = it.name,

                                phone = it.phone,

                                due = it.due,

                                imageUri = it.imageUri
                            )

                        }.toMutableList()
                }

                when (currentScreen) {

                    // SPLASH SCREEN

                    "splash" -> {

                        SplashScreen()
                    }

                    // HOME PAGE

                    "home" -> {

                        HomePage(

                            customerList =
                                customerList,

                            onAddCustomerClick = {

                                currentScreen =
                                    "add_customer"
                            },

                            onCustomerClick = { customer ->

                                selectedCustomer =
                                    customer

                                currentScreen =
                                    "customer_details"
                            },

                            onReportClick = {

                                currentScreen =
                                    "report"
                            }
                        )
                    }

                    // ADD CUSTOMER

                    "add_customer" -> {

                        AddCustomerScreen(

                            onBackClick = {

                                currentScreen =
                                    "home"
                            },

                            onSaveCustomer = { customer ->

                                customerList = (

                                        customerList +
                                                customer

                                        ).toMutableList()

                                lifecycleScope.launch {

                                    customerDao
                                        .insertCustomer(

                                            CustomerEntity(

                                                name =
                                                    customer.name,

                                                phone =
                                                    customer.phone,

                                                due =
                                                    customer.due,

                                                imageUri =
                                                    customer.imageUri
                                            )
                                        )
                                }

                                currentScreen =
                                    "home"
                            }
                        )
                    }

                    // CUSTOMER DETAILS

                    "customer_details" -> {

                        selectedCustomer?.let {

                            CustomerDetailsScreen(

                                customer = it,

                                onBackClick = {

                                    currentScreen =
                                        "home"
                                }
                            )
                        }
                    }

                    // REPORT SCREEN

                    "report" -> {

                        ReportScreen(

                            customerList =
                                customerList,

                            onBackClick = {

                                currentScreen =
                                    "home"
                            }
                        )
                    }
                }
            }
        }
    }
}