package com.example.grama_katha

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCustomerScreen(

    onBackClick: () -> Unit,

    onSaveCustomer: (Customer) -> Unit

) {

    var customerName by remember {

        mutableStateOf("")
    }

    var customerPhone by remember {

        mutableStateOf("")
    }

    var customerDue by remember {

        mutableStateOf("")
    }

    var successMessage by remember {

        mutableStateOf("")
    }

    var imageUri by remember {

        mutableStateOf<Uri?>(null)
    }

    // IMAGE PICKER

    val launcher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.GetContent()

        ) { uri ->

            imageUri = uri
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

                    text = "Add Customer",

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

                        contentDescription = "Back",

                        tint = Color.White
                    )
                }
            },

            colors = TopAppBarDefaults.topAppBarColors(

                containerColor =
                    Color(0xFF1B8F3A)
            )
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            // PROFILE IMAGE

            if (imageUri != null) {

                Image(

                    painter =
                        rememberAsyncImagePainter(
                            imageUri
                        ),

                    contentDescription = null,

                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape),

                    contentScale =
                        ContentScale.Crop
                )

            } else {

                Box(

                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(
                            Color.LightGray
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Icon(

                        imageVector =
                            Icons.Default.Person,

                        contentDescription = null,

                        tint = Color.White,

                        modifier = Modifier.size(60.dp)
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Button(

                onClick = {

                    launcher.launch("image/*")
                }

            ) {

                Text("Choose Photo")
            }

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            // CUSTOMER NAME

            OutlinedTextField(

                value = customerName,

                onValueChange = {

                    customerName = it
                },

                modifier =
                    Modifier.fillMaxWidth(),

                placeholder = {

                    Text("Customer Name")
                },

                singleLine = true,

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // PHONE

            OutlinedTextField(

                value = customerPhone,

                onValueChange = {

                    customerPhone = it
                },

                modifier =
                    Modifier.fillMaxWidth(),

                placeholder = {

                    Text("Phone Number")
                },

                singleLine = true,

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // DUE

            OutlinedTextField(

                value = customerDue,

                onValueChange = {

                    customerDue = it
                },

                modifier =
                    Modifier.fillMaxWidth(),

                placeholder = {

                    Text("Due Amount")
                },

                singleLine = true,

                shape = RoundedCornerShape(16.dp)
            )

            Spacer(
                modifier = Modifier.height(36.dp)
            )

            // SAVE BUTTON

            Button(

                onClick = {

                    if (

                        customerName.isNotEmpty() &&
                        customerPhone.isNotEmpty()

                    ) {

                        val customer = Customer(

                            name = customerName,

                            phone = customerPhone,

                            due = "₹$customerDue",

                            imageUri =
                                imageUri.toString()
                        )

                        onSaveCustomer(customer)

                        successMessage =
                            "Customer Added Successfully"

                    } else {

                        successMessage =
                            "Please Fill All Fields"
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(

                    containerColor =
                        Color(0xFF1B8F3A)
                )

            ) {

                Text(

                    text = "Save Customer",

                    fontSize = 18.sp,

                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(

                text = successMessage,

                color = Color(0xFF1B8F3A),

                fontSize = 16.sp
            )
        }
    }
}