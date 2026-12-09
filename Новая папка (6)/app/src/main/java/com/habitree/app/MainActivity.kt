package com.habitree.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = Color(0xFFFFF9F1)
private val Sage = Color(0xFF8DAA91)
private val Ink = Color(0xFF405247)
private val Pink = Color(0xFFF3D7D9)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = HabitStore(this)
        setContent {
            var habits by remember { mutableStateOf(store.load()) }
            var newName by remember { mutableStateOf("") }
            MaterialTheme(colorScheme = lightColorScheme(
                background = Cream, surface = Color.White, primary = Sage,
                onPrimary = Color.White, onSurface = Ink
            )) {
                Surface(Modifier.fillMaxSize(), color = Cream) {
                    Column(Modifier.fillMaxSize().padding(20.dp)) {
                        Text("habitree", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Ink)
                        Text("Маленькие шаги — большой сад 🌷", color = Sage, fontSize = 14.sp)
                        Spacer(Modifier.height(20.dp))
                        Card(colors = CardDefaults.cardColors(containerColor = Pink),
                            shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(18.dp)) {
                                Text("ТВОЙ САД СЕГОДНЯ", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Ink)
                                Text(if (habits.isEmpty()) "🌱" else habits.joinToString("  ") { tree(it.growth) },
                                    fontSize = 38.sp)
                                Text("${habits.count { it.completedToday }} из ${habits.size} привычек выполнено",
                                    color = Ink)
                            }
                        }
                        Spacer(Modifier.height(22.dp))
                        Text("Мои привычки", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink)
                        Spacer(Modifier.height(8.dp))
                        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(habits, key = { it.id }) { h ->
                                Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                                    Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(tree(h.growth), fontSize = 30.sp)
                                        Spacer(Modifier.width(12.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text("${h.emoji}  ${h.name}", fontWeight = FontWeight.SemiBold, color = Ink)
                                            Text("🔥 ${h.streak} дней подряд", color = Sage, fontSize = 12.sp)
                                        }
                                        Checkbox(checked = h.completedToday, onCheckedChange = { checked ->
                                            habits = habits.map { if (it.id == h.id) it.copy(
                                                completedToday = checked,
                                                streak = if (checked && !h.completedToday) h.streak + 1
                                                    else if (!checked && h.completedToday) (h.streak - 1).coerceAtLeast(0) else h.streak
                                            ) else it }
                                            store.save(habits)
                                        })
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        OutlinedTextField(value = newName, onValueChange = { newName = it },
                            modifier = Modifier.fillMaxWidth(), placeholder = { Text("Новая привычка…") },
                            shape = RoundedCornerShape(16.dp), singleLine = true)
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = {
                            if (newName.isNotBlank()) {
                                habits = habits + Habit(System.currentTimeMillis(), newName.trim())
                                store.save(habits); newName = ""
                            }
                        }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                            Text("Посадить привычку 🌱")
                        }
                    }
                }
            }
        }
    }
}

private fun tree(stage: Int) = when (stage) {
    0 -> "🌱"; 1 -> "🌿"; 2 -> "🪴"; 3 -> "🌳"; 4 -> "🌸"; else -> "🌺"
}
