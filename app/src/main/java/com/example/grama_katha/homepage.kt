package com.example.grama_katha

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun HomePage(

    customerList: List<Customer>,

    onAddCustomerClick: () -> Unit,

    onCustomerClick: (Customer) -> Unit,

    onReportClick: () -> Unit
) {

    val context = LocalContext.current

    var spokenText by remember {

        mutableStateOf("")
    }

    var searchText by remember {

        mutableStateOf("")
    }

    // SPEECH RECOGNIZER

    val speechLauncher = rememberLauncherForActivityResult(

        contract =
            ActivityResultContracts.StartActivityForResult()

    ) { result ->

        if (result.resultCode == Activity.RESULT_OK) {

            val data = result.data

            val results =
                data?.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS
                )

            spokenText =
                results?.get(0).toString()
        }
    }

    // TOTAL DUE

    val totalDue = customerList.sumOf {

        it.due
            .replace("₹", "")
            .toIntOrNull() ?: 0
    }

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
    ) {

        Column {

            // HEADER

            Column(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Color(0xFF1B8F3A))
                    .padding(20.dp)
            ) {

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(

                    text = "KhataFlow",

                    color = Color.White,

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(

                    text = "Smart Rural Ledger",

                    color =
                        Color.White.copy(alpha = 0.9f),

                    fontSize = 16.sp
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(

                    text = "Welcome Rohith 👋",

                    color = Color.White,

                    fontSize = 18.sp
                )
            }

            // BALANCE CARD

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .offset(y = (-30).dp),

                colors = CardDefaults.cardColors(

                    containerColor = Color.White
                ),

                shape = RoundedCornerShape(22.dp),

                elevation =
                    CardDefaults.cardElevation(
                        defaultElevation = 8.dp
                    )

            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(

                        text = "Total Pending Amount",

                        fontSize = 17.sp,

                        color = Color.Gray
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(

                        text = "₹$totalDue",

                        fontSize = 34.sp,

                        fontWeight = FontWeight.Bold,

                        color = Color(0xFF1B8F3A)
                    )
                }
            }

            // TITLE ROW

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Text(

                    text = "Customers",

                    fontSize = 24.sp,

                    fontWeight = FontWeight.Bold
                )

                Text(

                    text =
                        "${customerList.size} Customers",

                    color = Color.Gray,

                    fontSize = 15.sp
                )
            }

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            // REPORT BUTTON

            Button(

                onClick = {

                    onReportClick()
                },

                modifier = Modifier
                    .padding(horizontal = 16.dp),

                colors = ButtonDefaults.buttonColors(

                    containerColor =
                        Color(0xFF1565C0)
                )

            ) {

                Text("View Daily Report")
            }

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            // SEARCH BAR

            OutlinedTextField(

                value = searchText,

                onValueChange = {

                    searchText = it
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                placeholder = {

                    Text("Search Customer")
                },

                singleLine = true,

                shape = RoundedCornerShape(16.dp)
            )

            // VOICE TEXT

            if (spokenText.isNotEmpty()) {

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(

                    text =
                        "Voice Input: $spokenText",

                    color = Color(0xFF1565C0),

                    fontSize = 16.sp,

                    modifier = Modifier.padding(
                        horizontal = 16.dp
                    )
                )
            }

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            // EMPTY STATE

            if (customerList.isEmpty()) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 60.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(

                        text =
                            "No customers added yet",

                        fontSize = 22.sp,

                        fontWeight =
                            FontWeight.Bold,

                        color = Color.Gray
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(

                        text =
                            "Tap + button to add customer",

                        color = Color.LightGray,

                        fontSize = 16.sp
                    )
                }

            } else {

                // CUSTOMER LIST

                LazyColumn(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp)
                ) {

                    items(

                        customerList

                            .filter {

                                it.name.contains(
                                    searchText,
                                    ignoreCase = true
                                )
                            }

                            .sortedByDescending {

                                it.due
                                    .replace("₹", "")
                                    .toIntOrNull() ?: 0
                            }

                    ) { customer ->

                        CustomerCard(

                            customer = customer,

                            onClick = {

                                onCustomerClick(customer)
                            }
                        )
                    }

                    item {

                        Spacer(
                            modifier = Modifier.height(100.dp)
                        )
                    }
                }
            }
        }

        // ADD BUTTON

        FloatingActionButton(

            onClick = {

                onAddCustomerClick()
            },

            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp),

            containerColor =
                Color(0xFF1B8F3A)

        ) {

            Icon(

                imageVector = Icons.Default.Add,

                contentDescription =
                    "Add Customer",

                tint = Color.White
            )
        }

        // MIC BUTTON

        FloatingActionButton(

            onClick = {

                val intent = Intent(
                    RecognizerIntent
                        .ACTION_RECOGNIZE_SPEECH
                )

                intent.putExtra(

                    RecognizerIntent
                        .EXTRA_LANGUAGE_MODEL,

                    RecognizerIntent
                        .LANGUAGE_MODEL_FREE_FORM
                )

                intent.putExtra(

                    RecognizerIntent
                        .EXTRA_LANGUAGE,

                    Locale.getDefault()
                )

                speechLauncher.launch(intent)
            },

            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp),

            containerColor =
                Color(0xFF1565C0)

        ) {

            Icon(

                imageVector = Icons.Default.Mic,

                contentDescription =
                    "Voice Input",

                tint = Color.White
            )
        }
    }
}