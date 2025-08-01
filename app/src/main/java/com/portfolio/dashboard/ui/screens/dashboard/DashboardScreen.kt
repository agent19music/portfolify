package com.portfolio.dashboard.ui.screens.dashboard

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
import com.portfolio.dashboard.ui.components.Message
import com.portfolio.dashboard.ui.components.MessageCard
import com.portfolio.dashboard.ui.theme.AppColors


data class WebsiteAnalytics(
    val name: String,
    val domain: String,
    val pageViews: String,
    val uniqueVisitors: String,
    val bounceRate: String,
    val changePercent: String,
    val isPositive: Boolean,
    val graphData: List<Float> = listOf(0.2f, 0.3f, 0.25f, 0.4f, 0.35f, 0.5f, 0.7f, 0.8f, 0.75f, 0.6f, 0.85f, 0.9f)
)

@Composable
fun DashboardScreen(
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    val websites = remember {
        listOf(
            WebsiteAnalytics(
                name = "Main Site",
                domain = "mysite.com",
                pageViews = "24,567",
                uniqueVisitors = "18,432",
                bounceRate = "32.4%",
                changePercent = "+12.4%",
                isPositive = true
            ),
            WebsiteAnalytics(
                name = "Blog",
                domain = "blog.mysite.com",
                pageViews = "8,921",
                uniqueVisitors = "6,543",
                bounceRate = "28.7%",
                changePercent = "+8.2%",
                isPositive = true
            ),
            WebsiteAnalytics(
                name = "Portfolio",
                domain = "portfolio.mysite.com",
                pageViews = "3,456",
                uniqueVisitors = "2,987",
                bounceRate = "45.1%",
                changePercent = "-2.1%",
                isPositive = false
            )
        )
    }

    val recentMessages = remember {
        listOf(
            Message(
                id = "1",
                content = "New contact form submission from potential client",
                sender = "Contact Form",
                timeAgo = "2 min ago",
                timestamp = System.currentTimeMillis() - 120000
            ),
            Message(
                id = "2",
                content = "Your monthly analytics report is ready for review",
                sender = "Analytics Bot",
                timeAgo = "1 hour ago",
                timestamp = System.currentTimeMillis() - 3600000
            )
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
                text = "Dashboard",
                color = colors.primaryText,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text(
                text = "Website Analytics",
                color = colors.primaryText,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(websites) { website ->
                    WebsiteAnalyticsCard(
                        website = website,
                        colors = colors
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Messages",
                    color = colors.primaryText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = "View All",
                    color = colors.accentColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        items(recentMessages) { message ->
            MessageCard(
                message = message,
                colors = colors,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun WebsiteAnalyticsCard(
    website: WebsiteAnalytics,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(280.dp).height(220.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background graph
            Canvas(
                modifier = Modifier.fillMaxSize()
            ) {
                drawWebsiteGraph(this, colors, website.graphData)
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header with icon and title
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(colors.iconBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "🌐",
                            fontSize = 16.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = website.name,
                            color = colors.primaryText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = website.domain,
                            color = colors.secondaryText,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Main metrics
                Column {
                    Text(
                        text = website.pageViews,
                        color = colors.primaryText,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Page Views",
                        color = colors.secondaryText,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Secondary metrics
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = website.uniqueVisitors,
                            color = colors.primaryText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Visitors",
                            color = colors.secondaryText,
                            fontSize = 10.sp
                        )
                    }

                    Column {
                        Text(
                            text = website.bounceRate,
                            color = colors.primaryText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Bounce Rate",
                            color = colors.secondaryText,
                            fontSize = 10.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Bottom indicator
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .background(
                                if (website.isPositive) colors.positiveIndicator else colors.negativeIndicator,
                                RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "${website.changePercent} ${if (website.isPositive) "▲" else "▼"}",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

fun drawWebsiteGraph(drawScope: DrawScope, colors: AppColors, dataPoints: List<Float>) {
    val width = drawScope.size.width
    val height = drawScope.size.height

    // Create gradient for the area under the curve
    val gradient = Brush.verticalGradient(
        colors = listOf(
            colors.graphColor.copy(alpha = 0.4f),
            colors.graphColor.copy(alpha = 0.2f),
            colors.graphColor.copy(alpha = 0.05f),
            Color.Transparent
        ),
        startY = height * 0.2f,
        endY = height * 0.9f
    )

    // Create smooth curve path using quadratic bezier curves
    val path = Path()
    val linePath = Path()
    val stepX = width / (dataPoints.size - 1)

    // Start from bottom for area fill
    path.moveTo(0f, height * 0.9f)

    // Create control points for smooth curves
    val points = dataPoints.mapIndexed { index, value ->
        val x = index * stepX
        val y = height * 0.8f - (value * height * 0.5f)
        Offset(x, y)
    }

    // Move to first point for line
    linePath.moveTo(points[0].x, points[0].y)
    path.lineTo(points[0].x, points[0].y)

    // Draw smooth curves between points
    for (i in 0 until points.size - 1) {
        val current = points[i]
        val next = points[i + 1]

        // Calculate control points for smooth curve
        val controlX = (current.x + next.x) / 2
        val controlY1 = current.y

        // Add quadratic bezier curve to both paths
        linePath.quadraticBezierTo(controlX, controlY1, next.x, next.y)
        path.quadraticBezierTo(controlX, controlY1, next.x, next.y)
    }

    // Close the area path
    path.lineTo(width, height * 0.9f)
    path.close()

    // Draw the filled area
    drawScope.drawPath(path, gradient)

    // Draw the line with glow effect
    drawScope.drawPath(
        linePath,
        colors.graphColor.copy(alpha = 0.3f),
        style = Stroke(width = 6f, cap = StrokeCap.Round)
    )

    drawScope.drawPath(
        linePath,
        colors.graphColor,
        style = Stroke(width = 2.5f, cap = StrokeCap.Round)
    )

    // Add subtle grid lines in background
    val gridColor = colors.iconBackground.copy(alpha = 0.3f)
    for (i in 1..3) {
        val y = height * (0.2f + i * 0.2f)
        drawScope.drawLine(
            gridColor,
            Offset(0f, y),
            Offset(width, y),
            strokeWidth = 0.5f
        )
    }
}

