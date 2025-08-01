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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.portfolio.dashboard.ui.theme.*

@Composable
fun ChartCard(
    title: String,
    data: List<Float>,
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
            
            // Simple line chart
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                if (data.isNotEmpty()) {
                    val maxValue = data.maxOrNull() ?: 1f
                    val minValue = data.minOrNull() ?: 0f
                    val range = maxValue - minValue
                    
                    val stepX = size.width / (data.size - 1).coerceAtLeast(1)
                    val path = Path()
                    
                    data.forEachIndexed { index, value ->
                        val x = index * stepX
                        val y = size.height - ((value - minValue) / range.coerceAtLeast(0.1f)) * size.height
                        
                        if (index == 0) {
                            path.moveTo(x, y)
                        } else {
                            path.lineTo(x, y)
                        }
                    }
                    
                    // Draw the line
                    drawPath(
                        path = path,
                        color = chartColor,
                        style = Stroke(
                            width = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    )
                    
                    // Draw points
                    data.forEachIndexed { index, value ->
                        val x = index * stepX
                        val y = size.height - ((value - minValue) / range.coerceAtLeast(0.1f)) * size.height
                        
                        drawCircle(
                            color = chartColor,
                            radius = 4.dp.toPx(),
                            center = Offset(x, y)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChartCardPreview() {
    PortfolioDashboardTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ChartCard(
                title = "Traffic Trend (7 days)",
                data = listOf(120f, 150f, 180f, 160f, 200f, 220f, 190f),
                chartColor = MaterialTheme .colorScheme.primary
            )
            ChartCard(
                title = "Messages Received",
                data = listOf(5f, 8f, 12f, 10f, 15f, 18f, 14f),
                chartColor = MaterialTheme.colorScheme.primary
            )
        }
    }
}

