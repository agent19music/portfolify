package com.portfolio.dashboard.data.repository

import com.portfolio.dashboard.data.models.AnonMessage
import com.portfolio.dashboard.data.supabase.SupabaseClient
import com.portfolio.dashboard.data.models.User
import com.portfolio.dashboard.data.models.UserInsert
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.result.PostgrestResult
import kotlinx.serialization.InternalSerializationApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MessageRepository @Inject constructor() {

    private val client = SupabaseClient.client

    // Fetch all messages
    @OptIn(InternalSerializationApi::class)
    suspend fun getAllMessages(): List<AnonMessage> {
        return try {
            client.from("anonymous_messages").select().decodeList<AnonMessage>()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Fetch messages  by ID
    @OptIn(InternalSerializationApi::class)
    suspend fun getMessagesById(id: Int): AnonMessage? {
        return try {
            val result = client.from("anonymous_messages")
                .select()
                .eq("id", id) // Use eq() to filter by id
                .decodeList<AnonMessage>()
            result.firstOrNull() // Get the first item from the list, or null if empty
        } catch (e: Exception) {
            null
        }
    }


    // Delete message
    @OptIn(InternalSerializationApi::class)
    suspend fun deleteMessage(id: Int): Boolean {
        return try {
            val result = client.from("anonymous_messages")
                .delete()
                .eq("id", id)
            true
        } catch (e: Exception) {
            false
        }
    }
}






