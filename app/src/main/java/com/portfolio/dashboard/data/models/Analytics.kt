package com.portfolio.dashboard.data.models

data class DashboardStats(
    val totalMessages: Int,
    val weeklyVisitors: Int,
    val pageViews: Int,
    val bounceRate: Float,
    val trafficTrend: List<Float>,
    val latestMessages: List<Message>
)

data class AnalyticsData(
    val dailyVisitors: List<Float>,
    val pageViews: List<Float>,
    val topPages: List<PageStats>,
    val userEngagement: UserEngagement
)

data class PageStats(
    val url: String,
    val title: String,
    val views: Int,
    val uniqueVisitors: Int
)

data class UserEngagement(
    val averageTimeOnSite: String,
    val bounceRate: Float,
    val pagesPerSession: Float
)

