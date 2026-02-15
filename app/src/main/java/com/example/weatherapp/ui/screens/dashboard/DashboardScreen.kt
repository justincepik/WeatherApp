package com.example.weatherapp.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.weatherapp.ui.components.BottomNavBar
import com.example.weatherapp.ui.components.DashboardConditions
import com.example.weatherapp.ui.components.HourlyForecastSection
import com.example.weatherapp.ui.components.glassCard
import com.example.weatherapp.ui.theme.Navy900
import com.example.weatherapp.util.UiState

@Composable
fun DashboardScreen(
    onOpenDetails: () -> Unit,
    vm: DashboardViewModel = hiltViewModel()
) {
    val state = vm.state.collectAsState().value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0B1220), Color(0xFF0A1428), Navy900)
                )
            )
    ) {
        when (state) {
            UiState.Loading -> Text(
                "Loading...",
                color = Color.White,
                modifier = Modifier.padding(18.dp)
            )

            is UiState.Error -> Text(
                state.message,
                color = Color.White,
                modifier = Modifier.padding(18.dp)
            )

            is UiState.Data -> {
                val d = state.value

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    //HERO CARD
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 18.dp, vertical = 10.dp)
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .glassCard(Color.White.copy(alpha = 0.06f))
                            .clickable { onOpenDetails() }
                    ) {
                        AsyncImage(
                            model = d.heroImageUrl,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color(0xFF2D7DFF).copy(alpha = 0.35f),
                                            Color.Black.copy(alpha = 0.25f),
                                            Color.Black.copy(alpha = 0.45f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                d.city,
                                color = Color.White,
                                fontSize = TextUnit.Unspecified
                            )
                            Text(
                                "${d.temp}°",
                                color = Color.White,
                                fontWeight = FontWeight.Light,
                                style = MaterialTheme.typography.displayLarge
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(d.condition, color = Color.White, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "H:${d.high}° L:${d.low}°",
                                color = Color.White.copy(alpha = 0.75f)
                            )
                        }

                        Spacer(
                            modifier = Modifier
                                .matchParentSize()
                                .background(Color.Transparent)
                                .padding(0.dp)
                        )
                    }

                    HourlyForecastSection(d.hourly)
                    DashboardConditions(humidity = d.humidity, windSpeed = d.windSpeed)

                    Spacer(Modifier.weight(1f))
                    BottomNavBar(selected = 0)
                }
            }
        }
    }
}