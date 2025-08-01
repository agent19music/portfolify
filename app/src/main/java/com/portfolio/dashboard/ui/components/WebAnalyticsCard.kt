package com.portfolio.dashboard.ui.components


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Color schemes for dark and light modes
data class ColorScheme(
    val cardBackground: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val iconBackground: Color,
    val accentColor: Color,
    val graphColor: Color,
    val positiveIndicator: Color,
    val gridColor: Color
)

val DarkColorScheme = ColorScheme(
    cardBackground = Color(0xFF2A2A2A),
    primaryText = Color.White,
    secondaryText = Color(0xFF888888),
    iconBackground = Color(0xFF404040),
    accentColor = Color(0xFF29B6F6),
    graphColor = Color(0xFF29B6F6),
    positiveIndicator = Color(0xFF2E7D32),
    gridColor = Color(0xFF404040)
)

val LightColorScheme = ColorScheme(
    cardBackground = Color.White,
    primaryText = Color(0xFF1A1A1A),
    secondaryText = Color(0xFF666666),
    iconBackground = Color(0xFFF5F5F5),
    accentColor = Color(0xFF1976D2),
    graphColor = Color(0xFF1976D2),
    positiveIndicator = Color(0xFF388E3C),
    gridColor = Color(0xFFE0E0E0)
)

@Composable
fun WebTrafficAnalyticsCard(
    isDarkMode: Boolean = true,
    onToggleDarkMode: () -> Unit = {}
) {
    val colorScheme = if (isDarkMode) DarkColorScheme else LightColorScheme

    Card(
        modifier = Modifier
            .width(280.dp)
            .height(200.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background graph
            Canvas(
                modifier = Modifier.fillMaxSize()
            ) {
                drawAnalyticsGraph(this, colorScheme)
            }

            // Dark mode toggle button
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(colorScheme.iconBackground.copy(alpha = 0.8f))
                    .clickable { onToggleDarkMode() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isDarkMode) "☀️" else "🌙",
                    fontSize = 12.sp
                )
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
                            .background(colorScheme.iconBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📊",
                            fontSize = 16.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Page Views",
                            color = colorScheme.primaryText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "analytics.",
                            color = colorScheme.secondaryText,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Main metric
                Text(
                    text = "24,567",
                    color = colorScheme.primaryText,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Date range
                Text(
                    text = "01.09.22  2022",
                    color = colorScheme.secondaryText,
                    fontSize = 11.sp
                )

                Spacer(modifier = Modifier.weight(1f))

                // Bottom indicator
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .background(
                                colorScheme.positiveIndicator,
                                RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "+12.4% ▲",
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

@Composable
fun MessagesCard(
    isDarkMode: Boolean = true,
    message: String = "Welcome to our analytics dashboard! Here you can track your website performance and user engagement metrics in real-time.",
    onToggleDarkMode: () -> Unit = {}
) {
    val colorScheme = if (isDarkMode) DarkColorScheme else LightColorScheme

    Card(
        modifier = Modifier
            .width(280.dp)
            .height(200.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Dark mode toggle button
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(colorScheme.iconBackground.copy(alpha = 0.8f))
                    .clickable { onToggleDarkMode() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isDarkMode) "☀️" else "🌙",
                    fontSize = 12.sp
                )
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
                            .background(colorScheme.iconBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "💬",
                            fontSize = 16.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Messages",
                            color = colorScheme.primaryText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "notifications.",
                            color = colorScheme.secondaryText,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Message content
                Text(
                    text = message,
                    color = colorScheme.primaryText,
                    fontSize = 16.sp,
                    lineHeight = 22.sp,
                    textAlign = TextAlign.Left,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Bottom timestamp
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "2 min ago",
                        color = colorScheme.secondaryText,
                        fontSize = 11.sp
                    )

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(colorScheme.accentColor)
                    )
                }
            }
        }
    }
}

fun drawAnalyticsGraph(drawScope: DrawScope, colorScheme: ColorScheme) {
    val width = drawScope.size.width
    val height = drawScope.size.height

    // Sample data points for the graph - realistic traffic pattern
    val dataPoints = listOf(0.2f, 0.3f, 0.25f, 0.4f, 0.35f, 0.5f, 0.7f, 0.8f, 0.75f, 0.6f, 0.85f, 0.9f)

    // Create gradient for the area under the curve
    val gradient = Brush.verticalGradient(
        colors = listOf(
            colorScheme.graphColor.copy(alpha = 0.4f),
            colorScheme.graphColor.copy(alpha = 0.2f),
            colorScheme.graphColor.copy(alpha = 0.05f),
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

    // Draw the line with glow effect (using fixed stroke width)
    drawScope.drawPath(
        linePath,
        colorScheme.graphColor.copy(alpha = 0.3f),
        style = Stroke(width = 6f, cap = StrokeCap.Round)
    )

    drawScope.drawPath(
        linePath,
        colorScheme.graphColor,
        style = Stroke(width = 2.5f, cap = StrokeCap.Round)
    )

    // Add subtle grid lines in background
    val gridColor = colorScheme.gridColor.copy(alpha = 0.3f)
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

@Composable
fun CardsDemo() {
    var isDarkMode by remember { mutableStateOf(true) }

    val backgroundColor = if (isDarkMode) Color(0xFF1A1A1A) else Color(0xFFF5F5F5)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            WebTrafficAnalyticsCard(
                isDarkMode = isDarkMode,
                onToggleDarkMode = { isDarkMode = !isDarkMode }
            )

            MessagesCard(
                isDarkMode = isDarkMode,
                onToggleDarkMode = { isDarkMode = !isDarkMode }
            )
        }
    }
}

