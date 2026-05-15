package com.example.grama_katha

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

@Composable
fun CustomerCard(

    customer: Customer,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(18.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),

            verticalAlignment =
                Alignment.CenterVertically,

            horizontalArrangement =
                Arrangement.SpaceBetween

        ) {

            // LEFT SIDE

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                // PROFILE IMAGE

                if (customer.imageUri.isNotEmpty()) {

                    Image(

                        painter =
                            rememberAsyncImagePainter(
                                customer.imageUri
                            ),

                        contentDescription = null,

                        modifier = Modifier
                            .size(55.dp)
                            .clip(CircleShape),

                        contentScale =
                            ContentScale.Crop
                    )

                } else {

                    Box(

                        modifier = Modifier
                            .size(55.dp)
                            .clip(CircleShape)
                            .background(
                                Color(0xFF1B8F3A)
                            ),

                        contentAlignment =
                            Alignment.Center

                    ) {

                        Text(

                            text =
                                customer.name
                                    .first()
                                    .toString(),

                            color = Color.White,

                            fontSize = 22.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.width(14.dp)
                )

                Column {

                    Text(

                        text = customer.name,

                        fontSize = 20.sp,

                        fontWeight =
                            FontWeight.Bold,

                        color = Color.Black
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(

                        text = customer.phone,

                        fontSize = 14.sp,

                        color = Color.Gray
                    )
                }
            }

            // RIGHT SIDE

            Column(
                horizontalAlignment =
                    Alignment.End
            ) {

                Text(

                    text = customer.due,

                    fontSize = 22.sp,

                    fontWeight =
                        FontWeight.Bold,

                    color =
                        if (customer.due == "₹0") {

                            Color(0xFF1B8F3A)

                        } else {

                            Color(0xFFD32F2F)
                        }
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(

                    text =
                        if (customer.due == "₹0") {

                            "Cleared"

                        } else {

                            "Due"
                        },

                    fontSize = 13.sp,

                    color =
                        if (customer.due == "₹0") {

                            Color(0xFF1B8F3A)

                        } else {

                            Color(0xFFD32F2F)
                        }
                )
            }
        }
    }
}