package com.portfolio.dashboard.data.repository

import com.portfolio.dashboard.data.models.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockDataRepository @Inject constructor() {
    
    private val mockMessages = listOf(
        Message(
            id = "1",
            content = "Great portfolio! I love the design and the attention to detail. Keep up the excellent work!",
            timestamp = System.currentTimeMillis() - 2 * 60 * 60 * 1000, // 2 hours ago
            isRead = false
        ),
        Message(
            id = "2",
            content = "Impressive work on the latest project. The user experience is fantastic.",
            timestamp = System.currentTimeMillis() - 24 * 60 * 60 * 1000, // 1 day ago
            isRead = true
        ),
        Message(
            id = "3",
            content = "Your portfolio showcases excellent technical skills. Would love to connect!",
            timestamp = System.currentTimeMillis() - 3 * 24 * 60 * 60 * 1000, // 3 days ago
            isRead = true
        ),
        Message(
            id = "4",
            content = "The mobile responsiveness of your site is perfect. Great job!",
            timestamp = System.currentTimeMillis() - 5 * 24 * 60 * 60 * 1000, // 5 days ago
            isRead = false
        ),
        Message(
            id = "5",
            content = "I'm interested in discussing a potential collaboration. Your work is inspiring!",
            timestamp = System.currentTimeMillis() - 7 * 24 * 60 * 60 * 1000, // 1 week ago
            isRead = true
        )
    )
    
    fun getDashboardStats(): Flow<DashboardStats> = flow {
        delay(500) // Simulate network delay
        emit(
            DashboardStats(
                totalMessages = mockMessages.size,
                weeklyVisitors = 1247,
                pageViews = 3456,
                bounceRate = 23.5f,
                trafficTrend = listOf(120f, 150f, 180f, 160f, 200f, 220f, 190f),
                latestMessages = mockMessages.take(3)
            )
        )
    }
    
    fun getMessages(): Flow<List<Message>> = flow {
        delay(300)
        emit(mockMessages)
    }
    
    fun getAnalyticsData(): Flow<AnalyticsData> = flow {
        delay(400)
        emit(
            AnalyticsData(
                dailyVisitors = listOf(45f, 52f, 48f, 61f, 55f, 67f, 59f),
                pageViews = listOf(120f, 150f, 140f, 180f, 165f, 200f, 175f),
                topPages = listOf(
                    PageStats("/", "Home", 1234, 987),
                    PageStats("/portfolio", "Portfolio", 856, 654),
                    PageStats("/about", "About", 432, 321),
                    PageStats("/contact", "Contact", 298, 234)
                ),
                userEngagement = UserEngagement(
                    averageTimeOnSite = "2m 34s",
                    bounceRate = 23.5f,
                    pagesPerSession = 2.8f
                )
            )
        )
    }
    
    suspend fun markMessageAsRead(messageId: String) {
        delay(200)
        // In a real app, this would update the database
    }
    
    suspend fun archiveMessage(messageId: String) {
        delay(200)
        // In a real app, this would update the database
    }
}

