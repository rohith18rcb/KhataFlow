package com.example.grama_katha

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SplashScreen() {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1B8F3A)),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Icon(

            imageVector =
                Icons.Default.AccountBalanceWallet,

            contentDescription = null,

            tint = Color.White,

            modifier = Modifier
                .fillMaxSize(0.15f)
        )

        Text(

            text = "KhataFlow",

            color = Color.White,

            fontSize = 42.sp,

            fontWeight = FontWeight.Bold
        )

        Text(

            text = "Smart Rural Ledger",

            color = Color.White.copy(alpha = 0.9f),

            fontSize = 18.sp
        )
    }
}