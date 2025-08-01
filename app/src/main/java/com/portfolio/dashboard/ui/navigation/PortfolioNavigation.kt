package com.portfolio.dashboard.ui.navigation

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.portfolio.dashboard.ui.theme.PortfolioDashboardTheme.appColors
import com.portfolio.dashboard.ui.screens.dashboard.DashboardScreen
import com.portfolio.dashboard.ui.screens.messages.MessagesScreen
import com.portfolio.dashboard.ui.screens.settings.SettingsScreen
import com.portfolio.dashboard.ui.screens.analytics.DetailedStatsScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector, val color: Color) {
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Home, Color(0xFF6366F1))
    object Messages : Screen("messages", "Messages", Icons.Default.Email, Color(0xFF10B981))
    object Analytics : Screen("analytics", "Analytics", Icons.AutoMirrored.Filled.TrendingUp, Color(0xFF3B82F6))
    object Settings : Screen("settings", "Settings", Icons.Default.Settings, Color(0xFFF59E0B))
}

@Composable
fun EnhancedNavigationBarItem(
    screen: Screen,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedScale by animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        animationSpec = tween(200)
    )

    val animatedAlpha by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0.6f,
        animationSpec = tween(200)
    )

    val animatedElevation by animateDpAsState(
        targetValue = if (isSelected) 8.dp else 0.dp,
        animationSpec = tween(200)
    )

    Box(
        modifier = modifier
            .scale(animatedScale)
            .alpha(animatedAlpha)
            .clickable(
                indication = rememberRipple(bounded = false, radius = 28.dp),
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Icon container with enhanced styling
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .shadow(
                        elevation = animatedElevation,
                        shape = CircleShape,
                        spotColor = screen.color.copy(alpha = 0.5f)
                    )
                    .background(
                        if (isSelected) {
                            Brush.radialGradient(
                                colors = listOf(
                                    screen.color,
                                    screen.color.copy(alpha = 0.8f)
                                ),
                                radius = 40f
                            )
                        } else {
                            Brush.radialGradient(
                                colors = listOf(
                                    appColors.iconBackground,
                                    appColors.iconBackground.copy(alpha = 0.8f)
                                )
                            )
                        },
                        shape = CircleShape
                    )
                    .border(
                        width = if (isSelected) 2.dp else 1.dp,
                        brush = if (isSelected) {
                            Brush.linearGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.6f),
                                    Color.White.copy(alpha = 0.2f)
                                )
                            )
                        } else {
                            Brush.linearGradient(
                                colors = listOf(
                                    appColors.secondaryText.copy(alpha = 0.3f),
                                    appColors.secondaryText.copy(alpha = 0.1f)
                                )
                            )
                        },
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Glow effect for selected item
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                Color.White.copy(alpha = 0.3f),
                                shape = CircleShape
                            )
                            .blur(8.dp)
                    )
                }

                Icon(
                    imageVector = screen.icon,
                    contentDescription = screen.title,
                    tint = if (isSelected) Color.White else appColors.secondaryText,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Label with enhanced styling
//            Text(
//                text = screen.title,
//                fontSize = 11.sp,
//                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
//                color = if (isSelected) screen.color else appColors.secondaryText,
//                letterSpacing = 0.25.sp
//            )

            // Active indicator dot
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(4.dp)
                        .background(
                            screen.color,
                            shape = CircleShape
                        )
                        .shadow(
                            elevation = 2.dp,
                            shape = CircleShape,
                            spotColor = screen.color
                        )
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioNavigation() {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Dashboard,
        Screen.Messages,
        Screen.Analytics,
        Screen.Settings
    )

    Scaffold(
        bottomBar = {
            // Enhanced Navigation Bar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 20.dp,
                        spotColor = Color.Black.copy(alpha = 0.1f),
                        ambientColor = Color.Black.copy(alpha = 0.05f)
                    ),
                color = appColors.cardBackground,
                tonalElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    appColors.cardBackground,
                                    appColors.cardBackground.copy(alpha = 0.95f)
                                )
                            )
                        )
                        .padding(vertical = 12.dp, horizontal = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentDestination = navBackStackEntry?.destination

                        items.forEach { screen ->
                            val isSelected = currentDestination?.hierarchy?.any {
                                it.route == screen.route
                            } == true

                            EnhancedNavigationBarItem(
                                screen = screen,
                                isSelected = isSelected,
                                onClick = {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(colors = appColors)
            }
            composable(Screen.Messages.route) {
                MessagesScreen(colors = appColors)
            }
            composable(Screen.Analytics.route) {
                DetailedStatsScreen()
            }
            composable(Screen.Settings.route) {
                SettingsScreen()
            }
        }
    }
}