package com.portfolio.dashboard.ui.screens.messages

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.portfolio.dashboard.ui.components.Message
import com.portfolio.dashboard.ui.components.MessageAge
import com.portfolio.dashboard.ui.components.MessageCard
import com.portfolio.dashboard.ui.components.MessageDialog
import com.portfolio.dashboard.ui.components.getMessageAge

import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


import com.portfolio.dashboard.ui.theme.AppColors
import com.portfolio.dashboard.ui.theme.PortfolioDashboardTheme

enum class MessageFilter(val label: String, val icon: String) {
    ALL("All", "📬"),
    RECENT("24h", "🕐"),
    WEEK("7d", "📅"),
    OLD("Older", "📦")
}

@Composable
fun MessagesScreen(
    colors: AppColors,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf(MessageFilter.ALL) }
    var selectedMessage by remember { mutableStateOf<Message?>(null) }

    val allMessages = remember {
        listOf(
            Message(
                id = "1",
                content = "New contact form submission from potential client interested in web development services. They mentioned they found us through Google search and are looking for a complete website redesign.",
                sender = "John Smith",
                senderAvatar = null,
                timeAgo = "2 min ago",
                timestamp = System.currentTimeMillis() - 120000
            ),
            Message(
                id = "2",
                content = "Your monthly analytics report is ready for review. This month shows significant improvement in user engagement and conversion rates.",
                sender = "Analytics Bot",
                senderAvatar = null,
                timeAgo = "1 hour ago",
                timestamp = System.currentTimeMillis() - 3600000,
                imageUrl = "https://pub-c6a134c8e1fd4881a475bf80bc0717ba.r2.dev/dubai-desert-safari-polaroid.png"
            ),
            Message(
                id = "3",
                content = "Thank you for the excellent work on our website. The new design has increased our conversion rate by 40%. We'd love to discuss additional projects.",
                sender = "Sarah Johnson",
                senderAvatar = null,
                timeAgo = "3 days ago",
                timestamp = System.currentTimeMillis() - 259200000
            ),
            Message(
                id = "4",
                content = "Server maintenance completed successfully. All systems are running optimally with improved performance metrics.",
                sender = "System Admin",
                senderAvatar = null,
                timeAgo = "1 week ago",
                timestamp = System.currentTimeMillis() - 604800000
            ),
            Message(
                id = "5",
                content = "Invoice #2024-001 has been paid. Thank you for your business! Looking forward to our continued partnership.",
                sender = "Accounting",
                senderAvatar = null,
                timeAgo = "2 weeks ago",
                timestamp = System.currentTimeMillis() - 1209600000,
                imageUrl = "https://pub-c6a134c8e1fd4881a475bf80bc0717ba.r2.dev/Screenshot_20250731_174605.png"
            )
        )
    }

    val filteredMessages = remember(selectedFilter, allMessages) {
        when (selectedFilter) {
            MessageFilter.ALL -> allMessages
            MessageFilter.RECENT -> allMessages.filter { getMessageAge(it.timestamp) == MessageAge.RECENT }
            MessageFilter.WEEK -> allMessages.filter { getMessageAge(it.timestamp) == MessageAge.WEEK }
            MessageFilter.OLD -> allMessages.filter { getMessageAge(it.timestamp) == MessageAge.OLD }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background)
                .padding(24.dp)
                .then(if (selectedMessage != null) Modifier.blur(8.dp) else Modifier),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Messages",
                    color = colors.primaryText,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(MessageFilter.values()) { filter ->
                        FilterBadge(
                            filter = filter,
                            isSelected = selectedFilter == filter,
                            colors = colors,
                            onClick = { selectedFilter = filter }
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(filteredMessages) { message ->
                MessageCard(
                    message = message,
                    colors = colors,
                    onClick = { selectedMessage = message },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Message dialog
        selectedMessage?.let { message ->
            MessageDialog(
                message = message,
                colors = colors,
                onDismiss = { selectedMessage = null }
            )
        }
    }
}

@Composable
fun FilterBadge(
    filter: MessageFilter,
    isSelected: Boolean,
    colors: AppColors,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when {
        isSelected -> when (filter) {
            MessageFilter.ALL -> colors.accentColor
            MessageFilter.RECENT -> colors.badgeSuccess
            MessageFilter.WEEK -> colors.badgeInProgress
            MessageFilter.OLD -> colors.badgeInReview
        }
        else -> colors.iconBackground
    }
    val textColor = if (isSelected) Color.White else colors.primaryText
    val iconColor = if (isSelected) Color.White else colors.secondaryText

    // Enhanced visual styling
    val animatedElevation by animateDpAsState(
        targetValue = if (isSelected) 12.dp else 3.dp,
        animationSpec = tween(200)
    )

    Box(
        modifier = modifier
            .clickable { onClick() }
            .shadow(
                elevation = animatedElevation,
                shape = RoundedCornerShape(20.dp),
                spotColor = backgroundColor.copy(alpha = 0.3f)
            )
    ) {
        // Background with gradient effect
        Box(
            modifier = Modifier
                .background(
                    if (isSelected) {
                        Brush.linearGradient(
                            colors = listOf(
                                backgroundColor,
                                backgroundColor.copy(alpha = 0.8f)
                            ),
                            start = Offset(0f, 0f),
                            end = Offset.Infinite
                        )
                    } else {
                        Brush.linearGradient(
                            colors = listOf(
                                colors.iconBackground,
                                colors.iconBackground.copy(alpha = 0.7f)
                            )
                        )
                    },
                    shape = RoundedCornerShape(20.dp)
                )
                .border(
                    width = if (isSelected) 1.dp else 0.5.dp,
                    color = if (isSelected) backgroundColor.copy(alpha = 0.5f) else colors.secondaryText.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(20.dp)
                )
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Icon with enhanced styling
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(
                            if (isSelected) Color.White.copy(alpha = 0.2f) else Color.Transparent,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = filter.icon,
                        fontSize = 12.sp,
                        color = iconColor,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Text with enhanced styling
                Text(
                    text = filter.label,
                    color = textColor,
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                    letterSpacing = 0.25.sp
                )
            }

            // Subtle inner highlight for selected state
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.White.copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                        .align(Alignment.TopCenter)
                )
            }
        }
    }
}
// Enhanced MessageDialog with blur background
@Composable
fun MessageDialogEnhanced(
    message: Message,
    colors: AppColors,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .clickable { /* Prevent dismiss when clicking card */ },
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
            elevation = CardDefaults.cardElevation(defaultElevation = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                // Header with sender and avatar
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Avatar
                    if (message.senderAvatar != null) {
                        AsyncImage(
                            model = message.senderAvatar,
                            contentDescription = "Avatar",
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(colors.iconBackground),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = message.sender.firstOrNull()?.toString()?.uppercase() ?: "?",
                                color = colors.primaryText,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = message.sender,
                            color = colors.primaryText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = message.timeAgo,
                            color = colors.secondaryText,
                            fontSize = 14.sp
                        )
                    }

                    // Close button
                    IconButton(onClick = onDismiss) {
                        Text(
                            text = "✕",
                            color = colors.secondaryText,
                            fontSize = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Full message content
                Text(
                    text = message.content,
                    color = colors.primaryText,
                    fontSize = 16.sp,
                    lineHeight = 24.sp
                )

                // Optional image
                if (message.imageUrl != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    AsyncImage(
                        model = message.imageUrl,
                        contentDescription = "Message image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(
                            text = "Close",
                            color = colors.secondaryText
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = { /* Handle reply */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.accentColor
                        )
                    ) {
                        Text("Reply", color = Color.White)
                    }
                }
            }
        }
    }
}

