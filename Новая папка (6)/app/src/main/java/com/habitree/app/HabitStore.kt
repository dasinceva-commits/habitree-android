package com.habitree.app

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class HabitStore(context: Context) {
    private val prefs = context.getSharedPreferences("habitree", Context.MODE_PRIVATE)

    fun load(): List<Habit> {
        val raw = prefs.getString("habits", null) ?: return listOf(
            Habit(1, "Выпить воду", "💧"),
            Habit(2, "Почитать", "📖"),
            Habit(3, "Английский", "🦋")
        )
        return try {
            val a = JSONArray(raw)
            (0 until a.length()).map { i ->
                val o = a.getJSONObject(i)
                Habit(o.getLong("id"), o.getString("name"), o.getString("emoji"),
                    o.getInt("streak"), o.getBoolean("done"))
            }
        } catch (_: Exception) { emptyList() }
    }

    fun save(items: List<Habit>) {
        val a = JSONArray()
        items.forEach { h ->
            a.put(JSONObject().put("id", h.id).put("name", h.name).put("emoji", h.emoji)
                .put("streak", h.streak).put("done", h.completedToday))
        }
        prefs.edit().putString("habits", a.toString()).apply()
    }
}
