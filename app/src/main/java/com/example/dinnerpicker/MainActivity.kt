package com.example.dinnerpicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dinnerpicker.ui.theme.DinnerPickerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DinnerPickerTheme {
                DinnerPickerHome()
            }
        }
    }
}

@Composable
fun DinnerPickerHome() {
    var inputText by remember { mutableStateOf("") }                 // ← Fixed
    val dinnerOptions = remember { mutableStateListOf("Pizza", "Burger", "Sushi", "Tacos") }
    var pickedDinner by remember { mutableStateOf("Click the button!") } // ← Fixed

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo + Title
        Image(
            painter = painterResource(R.drawable.burger),
            contentDescription = "Logo",
            modifier = Modifier.size(120.dp)
        )
        Text("DinnerPicker", fontSize = 36.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Can't decide? Let me help!", fontSize = 18.sp)
        Spacer(Modifier.height(32.dp))

        // Input + Add button
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Add dinner idea") },
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = {
                    if (inputText.isNotBlank()) {
                        dinnerOptions.add(inputText.trim())
                        inputText = ""
                    }
                }
            ) {
                Text("Add")
            }
        }

        Spacer(Modifier.height(24.dp))

        // Big Pick button
        Button(
            onClick = {
                if (dinnerOptions.isNotEmpty()) {
                    pickedDinner = dinnerOptions.random()
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(70.dp)
        ) {
            Text("Pick Dinner!", fontSize = 24.sp)
        }

        Spacer(Modifier.height(24.dp))

        // Result card
        Card(
            modifier = Modifier.fillMaxWidth(0.9f),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Text(
                text = pickedDinner,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(32.dp),
                textAlign = TextAlign.Center
            )
        }

        Spacer(Modifier.height(24.dp))

        // List of options
        Text("Your options (${dinnerOptions.size}):", fontWeight = FontWeight.Medium)
        LazyColumn {
            items(dinnerOptions) { option ->
                Text("• $option", fontSize = 18.sp, modifier = Modifier.padding(4.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    DinnerPickerTheme {
        DinnerPickerHome()
    }
}