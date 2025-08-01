package com.portfolio.dashboard.ui.theme

import androidx.compose.ui.graphics.Color

data class AppColors(
    val background: Color,
    val cardBackground: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val iconBackground: Color,
    val accentColor: Color,
    val graphColor: Color,
    val positiveIndicator: Color,
    val negativeIndicator: Color,
    val neutralIndicator: Color,
    val badgePending: Color,
    val badgeInProgress: Color,
    val badgeSubmitted: Color,
    val badgeInReview: Color,
    val badgeSuccess: Color,
    val badgeFailed: Color,
    val badgeExpired: Color,
    val message24h: Color,
    val message7d: Color,
    val messageOlder: Color
)

val DarkColors = AppColors(
    background = Color(0xFF1A1A1A), // Muted black for dark background
    cardBackground = Color(0xFF2A2A2A),
    primaryText = Color.White,
    secondaryText = Color(0xFF888888),
    iconBackground = Color(0xFF404040),
    accentColor = Color(0xFF29B6F6), // Punchy blue
    graphColor = Color(0xFF29B6F6), // Punchy blue
    positiveIndicator = Color(0xFF2E7D32), // Punchy green
    negativeIndicator = Color(0xFFD32F2F), // Punchy red
    neutralIndicator = Color(0xFF666666), // Muted gray
    badgePending = Color(0xFFFFA726), // Orange
    badgeInProgress = Color(0xFF29B6F6), // Blue
    badgeSubmitted = Color(0xFF7E57C2), // Purple
    badgeInReview = Color(0xFFFFEE58), // Yellow
    badgeSuccess = Color(0xFF66BB6A), // Green
    badgeFailed = Color(0xFFEF5350), // Red
    badgeExpired = Color(0xFFBDBDBD), // Light Gray
    message24h = Color(0xFF388E3C), // Green
    message7d = Color(0xFFF5CAC3), // Peach
    messageOlder = Color(0xFFFFE066) // Yellow
)

val LightColors = AppColors(
    background = Color(0xFFF5F5F5), // Crisp off-white for light background
    cardBackground = Color.White,
    primaryText = Color(0xFF1A1A1A),
    secondaryText = Color(0xFF666666),
    iconBackground = Color(0xFFE0E0E0),
    accentColor = Color(0xFF1976D2), // Punchy blue
    graphColor = Color(0xFF1976D2), // Punchy blue
    positiveIndicator = Color(0xFF388E3C), // Punchy green
    negativeIndicator = Color(0xFFC62828), // Punchy red
    neutralIndicator = Color(0xFF9E9E9E), // Muted gray
    badgePending = Color(0xFFFB8C00), // Orange
    badgeInProgress = Color(0xFF1E88E5), // Blue
    badgeSubmitted = Color(0xFF673AB7), // Purple
    badgeInReview = Color(0xFFFFD600), // Yellow
    badgeSuccess = Color(0xFF4CAF50), // Green
    badgeFailed = Color(0xFFD32F2F), // Red
    badgeExpired = Color(0xFF757575), // Dark Gray
    message24h = Color(0xFF388E3C), // Green
    message7d = Color(0xFFF5CAC3), // Peach
    messageOlder = Color(0xFFFFE066) // Yellow
)


