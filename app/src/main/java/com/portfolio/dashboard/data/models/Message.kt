package com.portfolio.dashboard.data.models

data class Message(
    val id: String,
    val content: String,
    val timestamp: Long,
    val isRead: Boolean = false,
    val isArchived: Boolean = false
)

