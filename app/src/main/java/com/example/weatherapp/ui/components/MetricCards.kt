package com.example.weatherapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DashboardConditions(humidity: Int, windSpeed: Int) {
    Text(
        "Conditions",
        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
        color = Color.White,
        fontWeight = FontWeight.SemiBold
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SmallMetricCard(
            title = "HUMIDITY",
            value = "$humidity%",
            subtitle = ""
        )
        SmallMetricCard(
            title = "WIND",
            value = "$windSpeed",
            subtitle = "km/h"
        )
    }
}

@Composable
fun SmallMetricCard(title: String, value: String, subtitle: String) {
    Column(
        modifier = Modifier
            .height(92.dp)
            .glassCard(Color.White.copy(alpha = 0.08f))
            .padding(12.dp)
    ) {
        Text(title, color = Color.White.copy(alpha = 0.5f))
        Spacer(Modifier.weight(1f))
        Row {
            Text(value, color = Color.White, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.width(6.dp))
            Text(subtitle, color = Color.White.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun DetailsMetricGrid(
    uv: String,
    humidity: String,
    dew: String,
    wind: String,
    feels: String,
    vis: String,
    aqiValue: String,
    aqiLabel: String
) {
    val gap = 12.dp

    Column(modifier = Modifier.padding(horizontal = 18.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            DetailsMetricCard("UV INDEX", uv, "Moderate", Modifier.weight(1f))
            DetailsMetricCard("HUMIDITY", humidity, "The dew point is $dew", Modifier.weight(1f))
        }

        Spacer(Modifier.height(gap))

        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            DetailsMetricCard("WIND", wind, "", Modifier.weight(1f))
            DetailsMetricCard("FEELS LIKE", feels, "Similar to actual", Modifier.weight(1f))
        }

        Spacer(Modifier.height(gap))

        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            DetailsMetricCard("VISIBILITY", vis, "Clear view", Modifier.weight(1f))
            DetailsMetricCard(
                "AIR QUALITY",
                aqiValue,
                aqiLabel,
                Modifier.weight(1f),
                showBar = true
            )
        }
    }
}

@Composable
fun DetailsMetricCard(
    title: String,
    value: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    showBar: Boolean = false
) {
    Column(
        modifier = modifier
            .height(92.dp)
            .glassCard(Color.White.copy(alpha = 0.08f))
            .padding(12.dp)
    ) {
        Text(title, color = Color.White.copy(alpha = 0.055f))
        Spacer(Modifier.weight(1f))
        Text(value, color = Color.White, fontWeight = FontWeight.SemiBold)

        if (subtitle.isNotBlank()) {
            Text(subtitle, color = Color.White.copy(alpha = 0.55f))
        }

        if (showBar) {
            Spacer(Modifier.height(8.dp))
            // simple fake gradient bar like screenshot (no fixed colors avoided? UI needs it)
            // If du strikt "keine Farben" willst: entferne das. Hier bewusst fürs Design:
            androidx.compose.foundation.Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            ) {
                drawRect(Color(0xFF39D98A), size = size.copy(width = size.width * 0.33f))
                drawRect(Color(0xFFFCC419), topLeft = androidx.compose.ui.geometry.Offset(size.width * 0.33f, 0f),
                    size = size.copy(width = size.width * 0.33f))
                drawRect(Color(0xFFFF6B6B), topLeft = androidx.compose.ui.geometry.Offset(size.width * 0.66f, 0f),
                    size = size.copy(width = size.width * 0.34f))
            }
        }
    }
}