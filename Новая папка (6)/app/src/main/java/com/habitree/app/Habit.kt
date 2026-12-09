package com.habitree.app

data class Habit(
    val id: Long,
    val name: String,
    val emoji: String = "🌱",
    val streak: Int = 0,
    val completedToday: Boolean = false
) {
    val growth: Int get() = (streak / 3).coerceIn(0, 5)
}
