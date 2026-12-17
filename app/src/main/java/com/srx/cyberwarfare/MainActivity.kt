package com.srx.cyberwarfare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF080D0B)
private val Panel = Color(0xFF111B16)
private val Neon = Color(0xFF55F28A)
private val Muted = Color(0xFF9AAFA2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SrxApp() }
    }
}

@Composable
fun SrxApp() {
    var tab by remember { mutableStateOf("Overview") }
    var selectedTeam by remember { mutableStateOf("Purple Team") }
    var selectedMission by remember { mutableStateOf<String?>(null) }
    val teams = listOf(
        Triple("Red Team", "Offensive security • authorised lab only", Color(0xFFFF6464)),
        Triple("Blue Team", "Defence • detection • response", Color(0xFF63A9FF)),
        Triple("Purple Team", "Collaborative validation & learning", Color(0xFFBD83FF))
    )
    val missions = listOf(
        "01  Network foundations" to "Learn IP addresses, ports, DNS and safe network mapping in a simulated range.",
        "02  Log investigation" to "Review sample authentication and system logs; identify suspicious patterns.",
        "03  Detection engineering" to "Write and test a basic detection rule against supplied sample events.",
        "04  Incident response" to "Triage a simulated alert, document evidence and create a response timeline."
    )
    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Neon,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Overview", "Missions", "Teams", "Profile").forEach { item ->
                    NavigationBarItem(
                        selected = tab == item,
                        onClick = { tab = item; selectedMission = null },
                        icon = { Text(when(item) { "Overview" -> "⌂"; "Missions" -> "◎"; "Teams" -> "◈"; else -> "◉" }, fontSize = 18.sp) },
                        label = { Text(item) },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Neon, selectedTextColor = Neon, indicatorColor = Color(0xFF20382A), unselectedTextColor = Muted)
                    )
                }
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().background(Ink).padding(padding),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("SRX // CYBER WARFARE LAB", color = Neon, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(if (selectedMission == null) "Train. Detect. Defend." else selectedMission!!, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                    Text("A safe, isolated cyber range for every skill level.", color = Muted, fontSize = 14.sp)
                }
                if (selectedMission != null) {
                    item {
                        PanelCard {
                            Text("MISSION BRIEF", color = Neon, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(10.dp))
                            Text(missions.firstOrNull { it.first == selectedMission }?.second ?: "Mission details", color = Color.White)
                            Spacer(Modifier.height(14.dp))
                            Text("Safety boundary", color = Neon, fontWeight = FontWeight.Bold)
                            Text("Only use the supplied lab targets and systems you own or are explicitly authorised to test.", color = Muted)
                            Spacer(Modifier.height(14.dp))
                            Button(onClick = { selectedMission = null }, colors = ButtonDefaults.buttonColors(containerColor = Neon, contentColor = Ink)) { Text("Back to missions") }
                        }
                    }
                } else when (tab) {
                    "Overview" -> {
                        item { PanelCard {
                            Text("YOUR TRAINING SPACE", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("Beginner → Advanced", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            Text("Learn with guided missions, sample evidence and controlled exercises.", color = Muted)
                            Spacer(Modifier.height(14.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Stat(Modifier.weight(1f), "03", "TEAMS")
                                Stat(Modifier.weight(1f), "04", "STARTER MISSIONS")
                                Stat(Modifier.weight(1f), "100%", "SAFE BY DESIGN")
                            }
                        } }
                        item { Text("CHOOSE YOUR TEAM", color = Neon, fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
                        items(teams.size) { i ->
                            val team = teams[i]
                            PanelCard(modifier = Modifier.clickable { selectedTeam = team.first }) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.size(10.dp).background(team.third, RoundedCornerShape(50)))
                                    Spacer(Modifier.width(10.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(team.first, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                                        Text(team.second, color = Muted, fontSize = 12.sp)
                                    }
                                    Text(if (selectedTeam == team.first) "SELECTED" else "SELECT", color = if (selectedTeam == team.first) Neon else Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        item { Text("QUICK START", color = Neon, fontWeight = FontWeight.Bold) }
                        item { PanelCard { Text("Open Missions to begin your first guided exercise.", color = Color.White); Text("No external targets. No unauthorised activity.", color = Muted, fontSize = 12.sp) } }
                    }
                    "Missions" -> {
                        item { Text("GUIDED MISSIONS", color = Neon, fontWeight = FontWeight.Bold) }
                        items(missions.size) { i ->
                            val mission = missions[i]
                            PanelCard(modifier = Modifier.clickable { selectedMission = mission.first }) {
                                Text(mission.first, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Spacer(Modifier.height(5.dp))
                                Text(mission.second, color = Muted, fontSize = 13.sp)
                                Spacer(Modifier.height(8.dp))
                                Text("OPEN BRIEF  →", color = Neon, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    "Teams" -> {
                        item { Text("THREE TEAMS. ONE MISSION.", color = Neon, fontWeight = FontWeight.Bold) }
                        items(teams.size) { i ->
                            val t = teams[i]
                            PanelCard {
                                Text(t.first, color = t.third, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                                Text(t.second, color = Muted)
                            }
                        }
                        item { Text("Purple Team brings defensive and offensive learning together through controlled validation.", color = Muted) }
                    }
                    else -> item { PanelCard {
                        Text("LOCAL TRAINING PROFILE", color = Neon, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Guest learner", color = Color.White, fontSize = 20.sp)
                        Text("Progress is currently stored only in this app session. Account sync and cloud labs are not connected yet.", color = Muted)
                    } }
                }
                item {
                    Spacer(Modifier.height(4.dp))
                    Text("SRX LAB • PREVIEW BUILD 0.1.0", color = Color(0xFF62766A), fontSize = 10.sp)
                }
            }
        }
    }
}

@Composable
private fun PanelCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp), content = content)
    }
}

@Composable
private fun Stat(modifier: Modifier = Modifier, value: String, label: String) {
    Column(modifier) {
        Text(value, color = Neon, fontWeight = FontWeight.ExtraBold, fontSize = 19.sp)
        Text(label, color = Muted, fontSize = 9.sp)
    }
}
