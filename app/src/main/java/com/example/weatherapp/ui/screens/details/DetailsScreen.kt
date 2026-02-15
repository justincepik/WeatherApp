package com.example.weatherapp.ui.screens.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.ui.components.DetailsTopBar
import com.example.weatherapp.ui.components.SevenDayForecastCard
import com.example.weatherapp.ui.components.SmallMetricCard
import com.example.weatherapp.util.UiState

@Composable
fun DetailsScreen(
    onBack: () -> Unit,
    vm: DetailsViewModel = hiltViewModel()
) {
    val state = vm.state.collectAsState().value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0B1220), Color(0xFF0F1A2E), Color(0xFF0B1220))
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
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp)
                ) {
                    DetailsTopBar(city = d.city, onBack = onBack)

                    Spacer(Modifier.height(10.dp))
                    Text(
                        "${d.temp}°",
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        fontWeight = FontWeight.Light,
                        style = MaterialTheme.typography.displayLarge
                    )
                    Text(
                        d.condition,
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Text(
                        "H: ${d.high}° L: ${d.low}°",
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White.copy(alpha = 0.6f)
                    )

                    if (d.feelsLike != null) {
                        Text(
                            "Feels like: ${d.feelsLike}",
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SmallMetricCard(
                            title = "VISIBILITY",
                            value = "${d.visibility.toString().take(4)} km",
                            subtitle = ""
                        )

                        if (d.windDir.isNotEmpty()) {
                            SmallMetricCard(
                                title = "WIND DIRECTION",
                                value = d.windDir,
                                subtitle = ""
                            )
                        }

                        if (d.uvIndex != null) {
                            SmallMetricCard(
                                title = "UV INDEX",
                                value = "${d.uvIndex}",
                                subtitle = ""
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    if (d.sevenDay.isNotEmpty()) {
                        SevenDayForecastCard(d.sevenDay)
                    }
                }
            }
        }
    }
}