package com.example.weatherapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.weatherapp.domain.model.DailyForecast
import kotlin.math.max

@Composable
fun SevenDayForecastCard(items: List<DailyForecast>) {
    Column(
        modifier = Modifier
            .padding(horizontal = 18.dp, vertical = 14.dp)
            .fillMaxWidth()
            .glassCard(Color.White.copy(alpha = 0.08f))
            .padding(14.dp)
    ) {
        Text(
            "7-DAY FORECAST",
            color = Color.White.copy(alpha = 0.65f),
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(10.dp))

        val globalMax = items.maxOfOrNull { it.max } ?: 1
        val globalMin = items.minOfOrNull { it.min } ?: 1
        val range = max(1, globalMax - globalMin)

        items.forEach { d ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(d.dayLabel, color = Color.White, modifier = Modifier.width(52.dp))
                Spacer(Modifier.width(8.dp))
                AsyncImage(
                    model = "https://openweathermap.org/img/wn/${d.icon}@2x.png",
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text("${d.min}°", color = Color.White.copy(alpha = 0.55f), modifier = Modifier.width(34.dp))
                Spacer(Modifier.width(10.dp))

                val start = (d.min - globalMin).toFloat() / range
                val width = (d.max - d.min).toFloat() / range
                androidx.compose.foundation.Canvas(
                    modifier = Modifier
                        .weight(1f)
                        .height(4.dp)
                ) {
                    val x = size.width * start
                    val w = size.width * width
                    drawRect(Color.White.copy(alpha = 0.14f), size = size)
                    drawRect(Color(0xFF2D7DFF), topLeft = androidx.compose.ui.geometry.Offset(x, 0f),
                        size = size.copy(width = w))
                }

                Spacer(Modifier.width(10.dp))
                Text("${d.max}°", color = Color.White, modifier = Modifier.width(36.dp))

            }
        }
    }
}