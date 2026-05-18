package com.example.kabaddianalytics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore

class PlayerActivity : ComponentActivity() {
    private val db = FirebaseFirestore.getInstance()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        db.collection("players")
            .get()
            .addOnSuccessListener { result ->

                for (document in result) {

                    Log.d(
                        "FIREBASE_DATA",
                        "${document.data}"
                    )
                }
            }
            .addOnFailureListener { exception ->

                Log.e(
                    "FIREBASE_ERROR",
                    exception.message.toString()
                )
            }
        setContent {
            PlayerScreen()
        }
    }
}

@Composable
fun PlayerScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101010))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Player Analytics",
            color = Color.Yellow,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        PlayerStatCard("Player Name", "Pawan Sehrawat")
        PlayerStatCard("Raid Points", "124")
        PlayerStatCard("Tackle Points", "89")
        PlayerStatCard("Matches Played", "32")
        PlayerStatCard("Success Rate", "74%")
    }
}

@Composable
fun PlayerStatCard(
    title: String,
    value: String
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E1E)
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = title,
                color = Color.Yellow,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                color = Color.White,
                fontSize = 22.sp
            )
        }
    }
}