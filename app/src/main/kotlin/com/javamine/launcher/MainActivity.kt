package com.javamine.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JavamineTheme {
                LauncherApp()
            }
        }
    }
}

@Composable
private fun LauncherApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Play", "Versions", "Mods", "Accounts")

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        label = { Text(label) },
                        icon = { Text(if (selectedTab == index) "●" else "○") }
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFF0B1020))
        ) {
            when (selectedTab) {
                0 -> PlayScreen()
                1 -> DevelopmentScreen("Minecraft Versions", "Manifest downloads and local installs")
                2 -> DevelopmentScreen("Mods", "Fabric, Forge, NeoForge and mod stores")
                else -> DevelopmentScreen("Accounts", "Microsoft account and offline profile setup")
            }
        }
    }
}

@Composable
private fun PlayScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "JAVAMINE",
            style = MaterialTheme.typography.headlineSmall,
            color = Color(0xFFA5B4FC),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Development build",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF171D31)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("No profile yet", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Create a Minecraft version profile", color = Color(0xFF98A2B3))
                    }
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFFF59E0B), RoundedCornerShape(6.dp))
                    )
                }
                AssistChip(
                    onClick = {},
                    label = { Text("Development started") }
                )
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false
                ) {
                    Text("Launch Minecraft")
                }
            }
        }
    }
}

@Composable
private fun DevelopmentScreen(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, color = Color.White)
        Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = Color(0xFF98A2B3))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF171D31))
        ) {
            Text(
                text = "Implementation pending",
                modifier = Modifier.padding(20.dp),
                color = Color(0xFFA5B4FC),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
