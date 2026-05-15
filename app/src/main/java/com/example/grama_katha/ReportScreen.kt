package com.example.grama_katha

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(

    customerList: List<Customer>,

    onBackClick: () -> Unit

) {

    val totalDue = customerList.sumOf {

        it.due
            .replace("₹", "")
            .toIntOrNull() ?: 0
    }

    val clearedCustomers = customerList.count {

        it.due == "₹0"
    }

    val pendingCustomers = customerList.count {

        it.due != "₹0"
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
    ) {

        // TOP BAR

        TopAppBar(

            title = {

                Text(

                    text = "Daily Report",

                    color = Color.White,

                    fontWeight = FontWeight.Bold
                )
            },

            navigationIcon = {

                IconButton(

                    onClick = {

                        onBackClick()
                    }
                ) {

                    Icon(

                        imageVector =
                            Icons.Default.ArrowBack,

                        contentDescription = null,

                        tint = Color.White
                    )
                }
            },

            colors = TopAppBarDefaults.topAppBarColors(

                containerColor =
                    Color(0xFF1B8F3A)
            )
        )

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(20.dp)
        ) {

            // TOTAL DUE

            Card(

                modifier = Modifier.fillMaxWidth(),

                colors = CardDefaults.cardColors(

                    containerColor =
                        Color(0xFF1B8F3A)
                ),

                shape = RoundedCornerShape(20.dp)

            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(

                        text = "Total Pending Amount",

                        color = Color.White,

                        fontSize = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(

                        text = "₹$totalDue",

                        color = Color.White,

                        fontSize = 32.sp,

                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // TOTAL CUSTOMERS

            Card(

                modifier = Modifier.fillMaxWidth(),

                colors = CardDefaults.cardColors(

                    containerColor =
                        Color(0xFF1565C0)
                ),

                shape = RoundedCornerShape(20.dp)

            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(

                        text = "Total Customers",

                        color = Color.White,

                        fontSize = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(

                        text =
                            "${customerList.size}",

                        color = Color.White,

                        fontSize = 32.sp,

                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // CLEARED CUSTOMERS

            Card(

                modifier = Modifier.fillMaxWidth(),

                colors = CardDefaults.cardColors(

                    containerColor =
                        Color(0xFF4CAF50)
                ),

                shape = RoundedCornerShape(20.dp)

            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(

                        text = "Cleared Customers",

                        color = Color.White,

                        fontSize = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(

                        text =
                            "$clearedCustomers",

                        color = Color.White,

                        fontSize = 32.sp,

                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // PENDING CUSTOMERS

            Card(

                modifier = Modifier.fillMaxWidth(),

                colors = CardDefaults.cardColors(

                    containerColor =
                        Color(0xFFD32F2F)
                ),

                shape = RoundedCornerShape(20.dp)

            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(

                        text = "Pending Customers",

                        color = Color.White,

                        fontSize = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(

                        text =
                            "$pendingCustomers",

                        color = Color.White,

                        fontSize = 32.sp,

                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}