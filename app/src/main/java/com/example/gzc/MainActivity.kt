package com.example.gzc  // senin paket adın ne ise o kalır

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DroneApp()
        }
    }
}

@Composable
fun DroneApp() {
    var batarya by remember { mutableStateOf(100) }
    var durum by remember { mutableStateOf("Beklemede")}
    var irtifa by remember {mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🚁 Drone Kontrol",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Durum: $durum", fontSize = 18.sp)
        Text(text = "Batarya: $batarya%", fontSize = 18.sp)
        Text(text = "irtifa: $irtifa m", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            durum = "Uçuyor"
            batarya -= 10
            irtifa += 100
        }) {
            Text("Kalk")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            durum = "İndi"
            batarya -= 5
            irtifa =0
        }) {
            Text("İniş Yap")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            durum = "Beklemede"
            batarya = 100
            irtifa = 0
        }) {
            Text("Sıfırla")
        }
    }
}