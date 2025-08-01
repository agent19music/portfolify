package com.portfolio.dashboard.ui.screens.analytics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.portfolio.dashboard.ui.theme.AppColors // Import your AppColors
import com.portfolio.dashboard.ui.theme.PortfolioDashboardTheme
import kotlin.math.cos
import kotlin.math.sin



data class StatCard(
    val title: String,
    val value: String,
    val subtitle: String,
    val change: String,
    val isPositive: Boolean,
    val icon: String,
    val graphData: List<Float> = emptyList()
)

data class TrafficSource(
    val name: String,
    val percentage: Float,
    val visitors: String,
    val color: Color
)

data class TopPage(
    val path: String,
    val views: String,
    val percentage: Float
)

@Composable
fun DetailedStatsScreen(
    modifier: Modifier = Modifier
) {
    val colors = PortfolioDashboardTheme.appColors // Get colors from the theme
    val overviewStats = remember(colors) { // Add colors as a key to remember
        listOf(
            StatCard(
                title = "Total Sessions",
                value = "45,892",
                subtitle = "This month",
                change = "+18.2%",
                isPositive = true,
                icon = "👥",
                graphData = listOf(0.3f, 0.5f, 0.4f, 0.7f, 0.6f, 0.8f, 0.9f)
            ),
            StatCard(
                title = "Page Views",
                value = "128,456",
                subtitle = "This month",
                change = "+12.4%",
                isPositive = true,
                icon = "📄",
                graphData = listOf(0.2f, 0.4f, 0.3f, 0.6f, 0.5f, 0.7f, 0.8f)
            ),
            StatCard(
                title = "Avg. Session Duration",
                value = "3m 42s",
                subtitle = "This month",
                change = "+8.7%",
                isPositive = true,
                icon = "⏱️",
                graphData = listOf(0.4f, 0.3f, 0.5f, 0.4f, 0.6f, 0.7f, 0.6f)
            ),
            StatCard(
                title = "Bounce Rate",
                value = "32.1%",
                subtitle = "This month",
                change = "-4.2%",
                isPositive = true,
                icon = "📉",
                graphData = listOf(0.6f, 0.5f, 0.4f, 0.3f, 0.4f, 0.3f, 0.2f)
            )
        )
    }

    val trafficSources = remember(colors) { // Add colors as a key to remember
        listOf(
            TrafficSource("Organic Search", 0.45f, "20,651", colors.accentColor),
            TrafficSource("Direct", 0.28f, "12,890", colors.positiveIndicator),
            TrafficSource("Social Media", 0.15f, "6,884", colors.badgeInReview),
            TrafficSource("Referral", 0.08f, "3,671", colors.badgeInProgress),
            TrafficSource("Email", 0.04f, "1,836", colors.badgePending)
        )
    }

    val topPages = remember(colors) { // Add colors as a key to remember
        listOf(
            TopPage("/", "28,456", 0.35f),
            TopPage("/blog", "15,892", 0.20f),
            TopPage("/services", "12,334", 0.15f),
            TopPage("/about", "8,921", 0.11f),
            TopPage("/contact", "6,543", 0.08f)
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Text(
                text = "Detailed Analytics",
                color = colors.primaryText,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text(
                text = "Overview",
                color = colors.primaryText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(overviewStats) { stat ->
                    StatCard(
                        stat = stat,
                        colors = colors
                    )
                }
            }
        }

        item {
            Text(
                text = "Traffic Sources",
                color = colors.primaryText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        item {
            TrafficSourcesCard(
                sources = trafficSources,
                colors = colors
            )
        }

        item {
            Text(
                text = "Top Pages",
                color = colors.primaryText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        item {
            TopPagesCard(
                pages = topPages,
                colors = colors
            )
        }

        item {
            Text(
                text = "Performance Metrics",
                color = colors.primaryText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        item {
            PerformanceMetricsCard(colors = colors)
        }
    }
}

@Composable
fun StatCard(
    stat: StatCard,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(200.dp).height(160.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (stat.graphData.isNotEmpty()) {
                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    drawMiniGraph(this, colors, stat.graphData)
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stat.icon,
                        fontSize = 20.sp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stat.title,
                        color = colors.secondaryText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stat.value,
                    color = colors.primaryText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = stat.subtitle,
                    color = colors.secondaryText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .background(
                            if (stat.isPositive) colors.positiveIndicator else colors.negativeIndicator,
                            RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = stat.change,
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun TrafficSourcesCard(
    sources: List<TrafficSource>,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // Pie chart
            Box(
                modifier = Modifier.size(120.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawPieChart(this, sources)
                }
            }

            Spacer(modifier = Modifier.width(24.dp))

            // Legend
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                sources.forEach { source ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(source.color)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = source.name,
                                color = colors.primaryText,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "${(source.percentage * 100).toInt()}% • ${source.visitors}",
                                color = colors.secondaryText,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TopPagesCard(
    pages: List<TopPage>,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            pages.forEach { page ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = page.path,
                            color = colors.primaryText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "${page.views} views",
                            color = colors.secondaryText,
                            fontSize = 12.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    // Progress bar
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(colors.iconBackground)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(page.percentage)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(3.dp))
                                .background(colors.accentColor)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "${(page.percentage * 100).toInt()}%",
                        color = colors.secondaryText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun PerformanceMetricsCard(
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Text(
                text = "Site Performance",
                color = colors.primaryText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(20.dp))

            val metrics = listOf(
                "Page Load Time" to "1.2s",
                "First Contentful Paint" to "0.8s",
                "Largest Contentful Paint" to "1.5s",
                "Cumulative Layout Shift" to "0.05"
            )

            metrics.forEach { (label, value) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = label,
                        color = colors.primaryText,
                        fontSize = 14.sp
                    )

                    Text(
                        text = value,
                        color = colors.accentColor,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

fun drawMiniGraph(drawScope: DrawScope, colors: AppColors, dataPoints: List<Float>) {
    val width = drawScope.size.width
    val height = drawScope.size.height

    val path = Path()
    val stepX = width / (dataPoints.size - 1)

    val points = dataPoints.mapIndexed { index, value ->
        val x = index * stepX
        val y = height * 0.8f - (value * height * 0.4f)
        Offset(x, y)
    }

    path.moveTo(points[0].x, points[0].y)

    for (i in 0 until points.size - 1) {
        val current = points[i]
        val next = points[i + 1]
        val controlX = (current.x + next.x) / 2
        path.quadraticBezierTo(controlX, current.y, next.x, next.y)
    }

    drawScope.drawPath(
        path,
        colors.accentColor.copy(alpha = 0.6f),
        style = Stroke(width = 2f, cap = StrokeCap.Round)
    )
}

fun drawPieChart(drawScope: DrawScope, sources: List<TrafficSource>) {
    val center = Offset(drawScope.size.width / 2, drawScope.size.height / 2)
    val radius = minOf(drawScope.size.width, drawScope.size.height) / 2 * 0.8f

    var startAngle = -90f

    sources.forEach { source ->
        val sweepAngle = source.percentage * 360f

        drawScope.drawArc(
            color = source.color,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2)
        )

        startAngle += sweepAngle
    }
}

