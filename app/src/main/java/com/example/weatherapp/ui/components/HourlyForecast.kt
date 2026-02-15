package com.example.weatherapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.weatherapp.domain.model.HourlyForecast

@Composable
fun HourlyForecastSection(hourly: List<HourlyForecast>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 10.dp)
    ) {
        Text("Hourly Forecast", color = Color.White, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.weight(1f))
        Text("Today", color = Color(0xFF2D7DFF))
    }

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(hourly) { item ->
            val bg =
                if (item.isNow) Color.White.copy(alpha = 0.14f) else Color.White.copy(alpha = 0.08f)
            Column(
                modifier = Modifier
                    .width(70.dp)
                    .glassCard(bg)
                    .padding(vertical = 10.dp, horizontal = 10.dp)
            ) {
                Text(item.label, color = Color.White.copy(alpha = 0.65f))
                Spacer(Modifier.height(10.dp))
                AsyncImage(
                    model = "https://openweathermap.org/img/wn/${item.icon}@2x.png",
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(Modifier.height(10.dp))
                Text("${item.temp}°", color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}