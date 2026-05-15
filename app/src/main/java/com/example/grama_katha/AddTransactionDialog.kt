package com.example.grama_katha

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddTransactionDialog(

    title: String,

    onDismiss: () -> Unit,

    onSave: (
        amount: String,
        note: String
    ) -> Unit
) {

    var amount by remember {

        mutableStateOf("")
    }

    var note by remember {

        mutableStateOf("")
    }

    AlertDialog(

        onDismissRequest = {

            onDismiss()
        },

        title = {

            Text(text = title)
        },

        text = {

            Column(

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                OutlinedTextField(

                    value = amount,

                    onValueChange = {

                        amount = it
                    },

                    label = {

                        Text("Amount")
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                )

                OutlinedTextField(

                    value = note,

                    onValueChange = {

                        note = it
                    },

                    label = {

                        Text("Note")
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                )
            }
        },

        confirmButton = {

            Button(

                onClick = {

                    onSave(
                        amount,
                        note
                    )
                }

            ) {

                Text("Save")
            }
        },

        dismissButton = {

            TextButton(

                onClick = {

                    onDismiss()
                }

            ) {

                Text("Cancel")
            }
        }
    )
}