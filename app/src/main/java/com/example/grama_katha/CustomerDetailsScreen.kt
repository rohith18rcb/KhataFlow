package com.example.grama_katha

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDetailsScreen(
    customer: Customer,
    onBackClick: () -> Unit

) {

    val context = LocalContext.current

    val database =
        KhataDatabase.getDatabase(context)

    val transactionDao =
        database.transactionDao()

    val scope = rememberCoroutineScope()

    val customerName = customer.name

    var totalDue by remember {

        mutableStateOf(0)
    }

    var showCreditDialog by remember {

        mutableStateOf(false)
    }

    var showPaymentDialog by remember {

        mutableStateOf(false)
    }

    var transactionList by remember {

        mutableStateOf(
            emptyList<TransactionEntity>()
        )
    }

    // LOAD TRANSACTIONS

    LaunchedEffect(Unit) {

        val transactions =
            transactionDao
                .getTransactionsForCustomer(
                    customerName
                )

        transactionList = transactions

        totalDue = transactions.sumOf {

            if (it.type == "credit") {

                it.amount.toInt()

            } else {

                -it.amount.toInt()
            }
        }

        if (totalDue < 0) {

            totalDue = 0
        }
    }

    // CREDIT DIALOG

    if (showCreditDialog) {

        AddTransactionDialog(

            title = "Add Credit",

            onDismiss = {

                showCreditDialog = false
            },

            onSave = { amount, note ->

                scope.launch {

                    val transaction =
                        TransactionEntity(

                            customerName =
                                customerName,

                            type = "credit",

                            amount = amount,

                            note = note,

                            date =
                                SimpleDateFormat(

                                    "dd MMM yyyy",

                                    Locale.getDefault()

                                ).format(Date())
                        )

                    transactionDao
                        .insertTransaction(
                            transaction
                        )

                    transactionList =
                        transactionDao
                            .getTransactionsForCustomer(
                                customerName
                            )

                    totalDue +=
                        amount.toIntOrNull() ?: 0
                }

                showCreditDialog = false
            }
        )
    }

    // PAYMENT DIALOG

    if (showPaymentDialog) {

        AddTransactionDialog(

            title = "Add Payment",

            onDismiss = {

                showPaymentDialog = false
            },

            onSave = { amount, note ->

                scope.launch {

                    val transaction =
                        TransactionEntity(

                            customerName =
                                customerName,

                            type = "payment",

                            amount = amount,

                            note = note,

                            date =
                                SimpleDateFormat(

                                    "dd MMM yyyy",

                                    Locale.getDefault()

                                ).format(Date())
                        )

                    transactionDao
                        .insertTransaction(
                            transaction
                        )

                    transactionList =
                        transactionDao
                            .getTransactionsForCustomer(
                                customerName
                            )

                    totalDue -=
                        amount.toIntOrNull() ?: 0

                    if (totalDue < 0) {

                        totalDue = 0
                    }
                }

                showPaymentDialog = false
            }
        )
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

                    text = customerName,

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

        // DUE CARD

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            shape = RoundedCornerShape(20.dp)

        ) {

            Column(

                modifier = Modifier.padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Text(

                    text = "Pending Balance",

                    color = Color.Gray,

                    fontSize = 16.sp
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(

                    text = "₹$totalDue",

                    fontSize = 36.sp,

                    fontWeight = FontWeight.Bold,

                    color =
                        if (totalDue == 0) {

                            Color(0xFF1B8F3A)

                        } else {

                            Color(0xFFD32F2F)
                        }
                )
            }
        }

        // BUTTONS

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            Button(

                onClick = {

                    showCreditDialog = true
                },

                colors = ButtonDefaults.buttonColors(

                    containerColor =
                        Color(0xFFD32F2F)
                )

            ) {

                Text("Add Credit")
            }

            Button(

                onClick = {

                    showPaymentDialog = true
                },

                colors = ButtonDefaults.buttonColors(

                    containerColor =
                        Color(0xFF1B8F3A)
                )

            ) {

                Text("Add Payment")
            }
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        // ACTIONS

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            OutlinedButton(

                onClick = {

                    val message =
                        "Namaskara $customerName, your due amount is ₹$totalDue"

                    val intent =
                        Intent(Intent.ACTION_VIEW)

                    intent.data = Uri.parse(

                        "https://wa.me/?text=${Uri.encode(message)}"
                    )

                    context.startActivity(intent)
                }

            ) {

                Icon(

                    imageVector =
                        Icons.Default.Send,

                    contentDescription = null
                )

                Spacer(
                    modifier = Modifier.width(6.dp)
                )

                Text("Reminder")
            }

            OutlinedButton(

                onClick = {

                    val uri = Uri.parse(

                        "upi://pay?pa=yourupi@oksbi&pn=KhataFlow&tn=Due Payment&am=$totalDue&cu=INR"
                    )

                    val intent =
                        Intent(
                            Intent.ACTION_VIEW,
                            uri
                        )

                    context.startActivity(intent)
                }

            ) {

                Icon(

                    imageVector =
                        Icons.Default.Send,

                    contentDescription = null
                )

                Spacer(
                    modifier = Modifier.width(6.dp)
                )

                Text("Collect")
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(

            text = "Transaction History",

            fontSize = 22.sp,

            fontWeight = FontWeight.Bold,

            modifier = Modifier.padding(
                horizontal = 16.dp
            )
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        // TRANSACTION LIST

        LazyColumn(

            modifier = Modifier.padding(
                horizontal = 14.dp
            )
        ) {

            items(transactionList) { item ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Column {

                            Text(

                                text = item.note,

                                fontWeight =
                                    FontWeight.Bold,

                                fontSize = 18.sp
                            )

                            Spacer(
                                modifier = Modifier.height(4.dp)
                            )

                            Text(

                                text = item.date,

                                color = Color.Gray
                            )
                        }

                        Text(

                            text =

                                if (item.type == "credit") {

                                    "+₹${item.amount}"

                                } else {

                                    "-₹${item.amount}"
                                },

                            fontWeight =
                                FontWeight.Bold,

                            fontSize = 20.sp,

                            color =

                                if (item.type == "credit") {

                                    Color(0xFFD32F2F)

                                } else {

                                    Color(0xFF1B8F3A)
                                }
                        )
                    }
                }
            }

            item {

                Spacer(
                    modifier = Modifier.height(80.dp)
                )
            }
        }
    }
}