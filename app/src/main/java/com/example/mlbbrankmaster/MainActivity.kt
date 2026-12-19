package com.example.mlbbrankmaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RankMasterApp()
        }
    }
}

@Composable
fun RankMasterApp() {
    var selected by remember { mutableStateOf("Home") }
    var hero by remember { mutableStateOf("") }
    var damage by remember { mutableStateOf("1000") }

    val dark = Color(0xFF10131C)
    val gold = Color(0xFFFFC857)

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = dark,
            surface = Color(0xFF202635),
            primary = gold
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(dark)
                .verticalScroll(rememberScrollState())
                .padding(18.dp)
        ) {
            Text(
                "MLBB RANK MASTER",
                color = gold,
                fontSize = 26.sp
            )

            Text(
                "YOUR ULTIMATE RANKING COMPANION",
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(24.dp))

            val menus = listOf(
                "Home",
                "Damage Calculator",
                "Build Guide",
                "Draft Assistant",
                "Team Composition"
            )

            menus.forEach { menu ->
                Button(
                    onClick = { selected = menu },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(menu)
                }
            }

            Spacer(Modifier.height(20.dp))

            when (selected) {
                "Home" -> {
                    Text("WELCOME, PLAYER!",
                        color = gold, fontSize = 22.sp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Improve your strategy and dominate ranked games.",
                        color = Color.White
                    )
                    Spacer(Modifier.height(15.dp))
                    Text("FEATURES", color = gold)
                    Text("• Hero Damage Calculator", color = Color.White)
                    Text("• Advanced Build Guide", color = Color.White)
                    Text("• Draft Pick Assistant", color = Color.White)
                    Text("• Team Composition Manager", color = Color.White)
                }

                "Damage Calculator" -> {
                    Text("DAMAGE CALCULATOR",
                        color = gold, fontSize = 20.sp)
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = hero,
                        onValueChange = { hero = it },
                        label = { Text("Hero Name") }
                    )

                    OutlinedTextField(
                        value = damage,
                        onValueChange = { damage = it },
                        label = { Text("Base Damage") }
                    )

                    val result = (damage.toDoubleOrNull() ?: 0.0) * 1.5

                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Estimated damage with 50% bonus: ${"%.0f".format(result)}",
                        color = gold
                    )
                    Text(
                        "Illustrative estimate only. Actual game damage varies.",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                }

                "Build Guide" -> {
                    Text("ADVANCED BUILD GUIDE",
                        color = gold, fontSize = 20.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Choose your role:", color = Color.White)
                    listOf(
                        "Tank",
                        "Mage",
                        "Marksman",
                        "Assassin",
                        "Fighter",
                        "Support"
                    ).forEach {
                        Text("• $it", color = Color.White)
                    }
                    Text(
                        "Build suggestions depend on your hero and enemy lineup.",
                        color = Color.LightGray
                    )
                }

                "Draft Assistant" -> {
                    Text("DRAFT PICK ASSISTANT",
                        color = gold, fontSize = 20.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Draft strategy:", color = Color.White)
                    Text("• Check enemy team roles.", color = Color.White)
                    Text("• Avoid a team with no frontline.", color = Color.White)
                    Text("• Consider crowd control.", color = Color.White)
                    Text("• Choose counters carefully.", color = Color.White)
                }

                "Team Composition" -> {
                    Text("TEAM COMPOSITION",
                        color = gold, fontSize = 20.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Recommended team roles:", color = Color.White)
                    Text("• 1 Tank / Roamer", color = Color.White)
                    Text("• 1 Jungler", color = Color.White)
                    Text("• 1 Mid Laner", color = Color.White)
                    Text("• 1 Gold Laner", color = Color.White)
                    Text("• 1 EXP Laner", color = Color.White)
                }
            }

            Spacer(Modifier.height(30.dp))
            Text(
                "MLBB RANK MASTER • Strategy Companion",
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}
