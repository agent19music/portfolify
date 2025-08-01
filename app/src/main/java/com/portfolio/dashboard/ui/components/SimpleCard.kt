package com.portfolio.dashboard.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.portfolio.dashboard.ui.theme.AppColors

data class Message(
    val id: String,
    val content: String,
    val sender: String,
    val senderAvatar: String? = null,
    val timeAgo: String,
    val imageUrl: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

enum class MessageAge {
    RECENT, // Past 24 hours
    WEEK,   // Past 7 days
    OLD     // Older than 7 days
}

fun getMessageAge(timestamp: Long): MessageAge {
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    val dayInMillis = 24 * 60 * 60 * 1000L

    return when {
        diff <= dayInMillis -> MessageAge.RECENT
        diff <= 7 * dayInMillis -> MessageAge.WEEK
        else -> MessageAge.OLD
    }
}

@Composable
fun MessageCard(
    message: Message,
    colors: AppColors,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val messageAge = getMessageAge(message.timestamp)
    val dotColor = when (messageAge) {
        MessageAge.RECENT -> colors.message24h
        MessageAge.WEEK -> colors.message7d
        MessageAge.OLD -> colors.messageOlder
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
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
                            .size(32.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(colors.iconBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = message.sender.firstOrNull()?.toString()?.uppercase() ?: "?",
                            color = colors.primaryText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = message.sender,
                        color = colors.primaryText,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = message.timeAgo,
                        color = colors.secondaryText,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Message content
            Text(
                text = message.content,
                color = colors.primaryText,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            // Optional image
            if (message.imageUrl != null) {
                Spacer(modifier = Modifier.height(12.dp))
                AsyncImage(
                    model = message.imageUrl,
                    contentDescription = "Message image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bottom row with status dot
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(dotColor)
                )

                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun MessageDialog(
    message: Message,
    colors: AppColors,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
            elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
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

                // Close button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.accentColor
                    )
                ) {
                    Text("Close", color = Color.White)
                }
            }
        }
    }
}

