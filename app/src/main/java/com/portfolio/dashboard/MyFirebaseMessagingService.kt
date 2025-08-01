package com.portfolio.dashboard

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

class MyFirebaseMessagingService : FirebaseMessagingService() {

    private val apiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://your-website.com/") // Replace with your actual URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FCMTokenAPI::class.java)
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        Log.d(TAG, "From: ${remoteMessage.from}")

        // Handle notification payload
        remoteMessage.notification?.let { notification ->
            val title = notification.title ?: "New Anonymous Message"
            val body = notification.body ?: "Someone sent you a message!"

            // Extract custom data
            val messageId = remoteMessage.data["messageId"]
            val hasImage = remoteMessage.data["hasImage"] == "true"

            showNotification(title, body, messageId, hasImage)
        }

        // Handle data payload (if app is in foreground)
        if (remoteMessage.data.isNotEmpty()) {
            Log.d(TAG, "Message data payload: ${remoteMessage.data}")
            // Handle data here if needed
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d(TAG, "Refreshed token: $token")

        // Send token to your backend
        sendTokenToServer(token)

        // Save token locally for later use
        saveTokenLocally(token)
    }

    private fun sendTokenToServer(token: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val tokenData = FCMTokenData(token = token)
                apiService.sendFCMToken(tokenData)
                Log.d(TAG, "Token sent to server successfully")
            } catch (e: Exception) {
                Log.e(TAG, "Failed to send token to server", e)
            }
        }
    }

    private fun saveTokenLocally(token: String) {
        val sharedPref = getSharedPreferences("fcm_token", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("token", token)
            apply()
        }
    }

    private fun showNotification(title: String, body: String, messageId: String?, hasImage: Boolean) {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            // Pass data to open specific message if needed
            messageId?.let { putExtra("messageId", it) }
            putExtra("hasImage", hasImage)
        }

        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
        )

        val channelId = "anonymous_messages"
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification) // Make sure you have this icon
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setDefaults(NotificationCompat.DEFAULT_ALL)

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Create notification channel for Android O and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Anonymous Messages",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for new anonymous messages"
                enableLights(true)
                enableVibration(true)
            }
            notificationManager.createNotificationChannel(channel)
        }

        notificationManager.notify(System.currentTimeMillis().toInt(), notificationBuilder.build())
    }

    companion object {
        private const val TAG = "FCMService"
    }
}

// Data classes for API communication
data class FCMTokenData(
    val token: String,
    val deviceType: String = "android"
)

interface FCMTokenAPI {
    @POST("api/fcm-token")
    suspend fun sendFCMToken(@Body tokenData: FCMTokenData)
}