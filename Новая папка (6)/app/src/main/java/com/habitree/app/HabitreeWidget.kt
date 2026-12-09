package com.habitree.app

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class HabitreeWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val habits = HabitStore(context).load()
            Column(
                modifier = GlanceModifier.fillMaxSize().background(Color(0xFFFFF9F1)).padding(12.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Text("habitree 🌷", style = androidx.glance.text.TextStyle(
                    color = ColorProvider(Color(0xFF405247)), fontSize = 16.sp))
                Spacer(GlanceModifier.height(6.dp))
                Text(if (habits.isEmpty()) "Посади первую привычку" else habits.take(4).joinToString("  ") {
                    when (it.growth) { 0 -> "🌱"; 1 -> "🌿"; 2 -> "🪴"; 3 -> "🌳"; 4 -> "🌸"; else -> "🌺" }
                }, style = androidx.glance.text.TextStyle(fontSize = 26.sp))
                Text("${habits.count { it.completedToday }} / ${habits.size} сегодня",
                    style = androidx.glance.text.TextStyle(color = ColorProvider(Color(0xFF718B77)), fontSize = 12.sp))
            }
        }
    }
}
class HabitreeWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = HabitreeWidget()
}
