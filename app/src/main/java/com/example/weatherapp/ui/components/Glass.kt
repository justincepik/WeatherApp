package com.example.weatherapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.glassCard(
    backgroundColor: Color,
    borderColor: Color = Color.White.copy(alpha = 0.06f)
): Modifier = this
    .clip(RoundedCornerShape(18.dp))
    .background(backgroundColor.copy(alpha = 0.22f))
    .border(1.dp, borderColor, RoundedCornerShape(18.dp))
