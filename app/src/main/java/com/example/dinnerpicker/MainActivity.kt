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
import kotlinx.coroutines.delay
import kotlinx.coroutines.time.delay
import nl.dionsegijn.konfetti.compose.KonfettiView
import nl.dionsegijn.konfetti.core.*
import nl.dionsegijn.konfetti.core.emitter.Emitter
import java.util.concurrent.TimeUnit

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
    var inputText by remember { mutableStateOf("") }
    val dinnerOptions = remember { mutableStateListOf("Pizza", "Burger", "Sushi", "Tacos") }
    var pickedDinner by remember { mutableStateOf("Click the button!") }
    var showConfetti by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.burger),
            contentDescription = "Logo",
            modifier = Modifier.size(120.dp)
        )
        Text("DinnerPicker", fontSize = 36.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Can't decide? Let me help!", fontSize = 18.sp)
        Spacer(Modifier.height(32.dp))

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

        Box(modifier = Modifier.fillMaxWidth(0.8f)) {
            Button(
                onClick = {
                    if (dinnerOptions.isNotEmpty()) {
                        pickedDinner = dinnerOptions.random()
                        showConfetti = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
            ) {
                Text("Pick Dinner!", fontSize = 24.sp)
            }

            if (showConfetti) {
                KonfettiView(
                    modifier = Modifier.matchParentSize(),
                    parties = listOf(
                        Party(
                            speed = 30f,
                            maxSpeed = 30f,
                            damping = 0.9f,
                            spread = 360,
                            colors = listOf(0xfce18a, 0xff726d, 0xf4306d, 0xb48def),
                            position = Position.Relative(0.5, 0.3),
                            emitter = Emitter(duration = 100, TimeUnit.MILLISECONDS).max(100),
                            timeToLive = 3000L
                        )
                    )
                )

                // Auto-hide confetti after a delay
                LaunchedEffect(showConfetti) {
                    if (showConfetti) {
                        delay(3000L) // 3 seconds
                        showConfetti = false
                    }
                }
            }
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