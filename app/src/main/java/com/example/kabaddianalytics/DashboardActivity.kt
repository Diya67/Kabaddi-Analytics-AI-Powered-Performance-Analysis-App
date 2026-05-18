package com.example.kabaddianalytics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Intent

class DashboardActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DashboardScreen()
        }
    }
}

@Composable
fun DashboardScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    Scaffold(

        bottomBar = {

            NavigationBar(
                containerColor = Color.Black
            ) {

                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = {
                        Text("🏠")
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {context.startActivity(
                        Intent(context, PlayerActivity::class.java)
                    )},
                    icon = {
                        Text("👤")
                    },
                    label = {
                        Text("Players")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {context.startActivity(
                        Intent(context, TeamActivity::class.java)
                    )
                    },
                    icon = {
                        Text("🏆")
                    },
                    label = {
                        Text("Teams")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = {
                        Text("⚙️")
                    },
                    label = {
                        Text("Profile")
                    }
                )
            }
        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color(0xFF101010))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Text(
                text = "Kabaddi Analytics",
                color = Color.Yellow,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Welcome Back!",
                color = Color.White,
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            DashboardCard(
                title = "Top Team",
                value = "Bengaluru Bulls"
            )

            DashboardCard(
                title = "Best Raider",
                value = "Pawan Sehrawat"
            )

            DashboardCard(
                title = "Win Rate",
                value = "78%"
            )

            DashboardCard(
                title = "Raid Points",
                value = "124"
            )

            DashboardCard(
                title = "Tackle Points",
                value = "89"
            )

            DashboardCard(
                title = "Matches Played",
                value = "32"
            )

            DashboardCard(
                title = "Raid Success",
                value = "74%"
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Teams",
                color = Color.Yellow,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(15.dp))

            DashboardCard(
                title = "Bengaluru Bulls",
                value = "12 Wins"
            )

            DashboardCard(
                title = "Patna Pirates",
                value = "10 Wins"
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Performance Graph",
                color = Color.Yellow,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(15.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E)
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Raid Performance",
                        color = Color.White,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LinearProgressIndicator(
                        progress = { 0.74f },
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.Yellow
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Tackle Performance",
                        color = Color.White,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LinearProgressIndicator(
                        progress = { 0.61f },
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.Yellow
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "AI Match Prediction",
                color = Color.Yellow,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(15.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E)
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Bengaluru Bulls have a 78% chance of winning the next match.",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun DashboardCard(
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