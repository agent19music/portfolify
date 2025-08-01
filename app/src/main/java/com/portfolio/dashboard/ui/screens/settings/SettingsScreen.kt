package com.portfolio.dashboard.ui.screens.settings

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.portfolio.dashboard.ui.theme.*

enum class ThemeOption(val displayName: String) {
    LIGHT("Light"),
    DARK("Dark"),
    SYSTEM("System")
}

@Composable
fun iOSStyleToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    val animatedOffset by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        )
    )

    val animatedScale by animateFloatAsState(
        targetValue = if (checked) 1.05f else 1f,
        animationSpec = tween(200)
    )

    val trackColor = if (checked) colors.positiveIndicator else colors.iconBackground
    val thumbColor = Color.White

    Box(
        modifier = modifier
            .size(width = 52.dp, height = 32.dp)
            .scale(animatedScale)
            .shadow(
                elevation = if (checked) 8.dp else 4.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = trackColor.copy(alpha = 0.3f)
            )
            .background(
                brush = Brush.linearGradient(
                    colors = if (checked) {
                        listOf(trackColor, trackColor.copy(alpha = 0.8f))
                    } else {
                        listOf(colors.iconBackground, colors.iconBackground.copy(alpha = 0.7f))
                    }
                ),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onCheckedChange(!checked) }
            .padding(2.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        // Thumb
        Box(
            modifier = Modifier
                .size(28.dp)
                .offset(x = (20.dp * animatedOffset))
                .shadow(
                    elevation = 4.dp,
                    shape = CircleShape,
                    spotColor = Color.Black.copy(alpha = 0.2f)
                )
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            thumbColor,
                            thumbColor.copy(alpha = 0.95f)
                        )
                    ),
                    shape = CircleShape
                )
                .border(
                    width = 0.5.dp,
                    color = Color.Black.copy(alpha = 0.1f),
                    shape = CircleShape
                )
        )
    }
}

@Composable
fun EnhancedSettingsSection(
    title: String,
    icon: ImageVector,
    colors: AppColors,
    iconColor: Color = colors.accentColor,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = Color.Black.copy(alpha = 0.1f)
            )
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.cardBackground
            ),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.1f),
                            Color.White.copy(alpha = 0.05f)
                        )
                    ),
                    shape = RoundedCornerShape(24.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                colors.cardBackground,
                                colors.cardBackground.copy(alpha = 0.95f)
                            )
                        )
                    )
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Enhanced Section Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .shadow(
                                elevation = 8.dp,
                                shape = CircleShape,
                                spotColor = iconColor.copy(alpha = 0.3f)
                            )
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        iconColor.copy(alpha = 0.2f),
                                        iconColor.copy(alpha = 0.1f)
                                    )
                                ),
                                shape = CircleShape
                            )
                            .border(
                                width = 1.dp,
                                color = iconColor.copy(alpha = 0.3f),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        color = colors.primaryText,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }

                content()
            }
        }
    }
}

@Composable
fun EnhancedToggleItem(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        colors.iconBackground.copy(alpha = 0.3f),
                        Color.Transparent,
                        colors.iconBackground.copy(alpha = 0.2f)
                    )
                ),
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 0.5.dp,
                color = colors.secondaryText.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    color = colors.primaryText,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.25.sp
                )
                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = colors.secondaryText,
                    lineHeight = 18.sp
                )
            }

            iOSStyleToggle(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = colors,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}

@Composable
fun EnhancedRadioOption(
    option: ThemeOption,
    isSelected: Boolean,
    onSelect: () -> Unit,
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    val animatedScale by animateFloatAsState(
        targetValue = if (isSelected) 1.02f else 1f,
        animationSpec = tween(200)
    )

    val animatedAlpha by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0.7f,
        animationSpec = tween(200)
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .scale(animatedScale)
            .alpha(animatedAlpha)
            .shadow(
                elevation = if (isSelected) 8.dp else 2.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = if (isSelected) colors.accentColor.copy(alpha = 0.2f) else Color.Transparent
            )
            .background(
                brush = if (isSelected) {
                    Brush.linearGradient(
                        colors = listOf(
                            colors.accentColor.copy(alpha = 0.15f),
                            colors.accentColor.copy(alpha = 0.05f)
                        )
                    )
                } else {
                    Brush.linearGradient(
                        colors = listOf(
                            colors.iconBackground.copy(alpha = 0.3f),
                            Color.Transparent
                        )
                    )
                },
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = if (isSelected) 1.5.dp else 0.5.dp,
                color = if (isSelected) colors.accentColor.copy(alpha = 0.4f) else colors.secondaryText.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(
                indication = rememberRipple(color = colors.accentColor),
                interactionSource = remember { MutableInteractionSource() }
            ) { onSelect() }
            .padding(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Custom Radio Button
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        if (isSelected) colors.accentColor else Color.Transparent,
                        shape = CircleShape
                    )
                    .border(
                        width = 2.dp,
                        color = if (isSelected) colors.accentColor else colors.secondaryText.copy(alpha = 0.5f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Color.White, shape = CircleShape)
                    )
                }
            }

            Text(
                text = option.displayName,
                fontSize = 16.sp,
                color = if (isSelected) colors.primaryText else colors.secondaryText,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                letterSpacing = 0.25.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val colors = PortfolioDashboardTheme.appColors

    LaunchedEffect(Unit) {
        viewModel.loadSettings()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        colors.background,
                        colors.background.copy(alpha = 0.95f)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Enhanced Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .shadow(
                            elevation = 12.dp,
                            shape = CircleShape,
                            spotColor = colors.accentColor.copy(alpha = 0.3f)
                        )
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    colors.accentColor,
                                    colors.accentColor.copy(alpha = 0.8f)
                                )
                            ),
                            shape = CircleShape
                        )
                        .border(
                            width = 2.dp,
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.3f),
                                    Color.White.copy(alpha = 0.1f)
                                )
                            ),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column {
                    Text(
                        text = "Settings",
                        fontSize = 28.sp,
                        color = colors.primaryText,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "Customize your experience",
                        fontSize = 14.sp,
                        color = colors.secondaryText,
                        letterSpacing = 0.25.sp
                    )
                }
            }

            when (uiState) {
                is SettingsUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = colors.accentColor,
                            strokeWidth = 3.dp
                        )
                    }
                }

                is SettingsUiState.Success -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        // Notifications Section
                        item {
                            EnhancedSettingsSection(
                                title = "Notifications",
                                icon = Icons.Default.Notifications,
                                colors = colors,
                                iconColor = colors.badgeInProgress
                            ) {
                                EnhancedToggleItem(
                                    title = "New Messages",
                                    subtitle = "Get notified when you receive new messages",
                                    checked = (uiState as SettingsUiState.Success).settings.newMessagesEnabled,
                                    onCheckedChange = { viewModel.updateNewMessagesEnabled(it) },
                                    colors = colors
                                )

                                EnhancedToggleItem(
                                    title = "Weekly Reports",
                                    subtitle = "Receive weekly analytics summaries",
                                    checked = (uiState as SettingsUiState.Success).settings.weeklyReportsEnabled,
                                    onCheckedChange = { viewModel.updateWeeklyReportsEnabled(it) },
                                    colors = colors
                                )
                            }
                        }

                        // Appearance Section
                        item {
                            EnhancedSettingsSection(
                                title = "Appearance",
                                icon = Icons.Default.Palette,
                                colors = colors,
                                iconColor = colors.badgeInReview
                            ) {
                                Text(
                                    text = "Theme Selection",
                                    fontSize = 16.sp,
                                    color = colors.primaryText,
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.25.sp,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )

                                Column(
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    ThemeOption.values().forEach { option ->
                                        EnhancedRadioOption(
                                            option = option,
                                            isSelected = (uiState as SettingsUiState.Success).settings.selectedTheme == option,
                                            onSelect = { viewModel.updateTheme(option) },
                                            colors = colors
                                        )
                                    }
                                }
                            }
                        }

                        // Add some bottom padding
                        item {
                            Spacer(modifier = Modifier.height(32.dp))
                        }
                    }
                }

                is SettingsUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .background(
                                        colors.negativeIndicator.copy(alpha = 0.1f),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Warning,
                                    contentDescription = null,
                                    tint = colors.negativeIndicator,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                            Text(
                                text = "Failed to load settings",
                                fontSize = 18.sp,
                                color = colors.primaryText,
                                fontWeight = FontWeight.Medium
                            )
                            Button(
                                onClick = { viewModel.loadSettings() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colors.accentColor
                                )
                            ) {
                                Text("Retry", color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    PortfolioDashboardTheme {
        SettingsScreen()
    }
}