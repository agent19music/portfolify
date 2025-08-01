package com.portfolio.dashboard.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.portfolio.dashboard.ui.theme.PortfolioDashboardTheme

@Composable
fun BarChart(
    title: String,
    data: List<Pair<String, Float>>,
    chartColor: Color = MaterialTheme.colorScheme.primary,
    icon: ImageVector = Icons.Default.Star,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = chartColor,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Medium
                )
            }
            
            // Bar chart
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                if (data.isNotEmpty()) {
                    val maxValue = data.maxOfOrNull { it.second } ?: 1f
                    val barWidth = size.width / data.size * 0.7f
                    val spacing = size.width / data.size * 0.3f
                    
                    data.forEachIndexed { index, (_, value) ->
                        val barHeight = (value / maxValue) * size.height * 0.8f
                        val x = index * (barWidth + spacing) + spacing / 2
                        val y = size.height - barHeight
                        
                        drawRoundRect(
                            color = chartColor,
                            topLeft = Offset(x, y),
                            size = Size(barWidth, barHeight),
                            cornerRadius = CornerRadius(4.dp.toPx())
                        )
                    }
                }
            }
            
            // Labels
            if (data.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    data.forEach { (label, _) ->
                        Text(
                            text = label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BarChartPreview() {
    PortfolioDashboardTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BarChart(
                title = "Daily Visitors",
                data = listOf(
                    "Mon" to 45f,
                    "Tue" to 52f,
                    "Wed" to 48f,
                    "Thu" to 61f,
                    "Fri" to 55f,
                    "Sat" to 67f,
                    "Sun" to 59f
                ),
                chartColor = MaterialTheme.colorScheme.primary // Or any other color from your theme
            )
        }
    }
}

