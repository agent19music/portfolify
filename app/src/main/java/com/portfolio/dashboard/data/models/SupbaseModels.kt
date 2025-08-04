package com.portfolio.dashboard.data.models

import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.datetime.Instant


@kotlinx.serialization.InternalSerializationApi
data class AnonMessage(
    val id: String,
    val message: String,
    val timestamp: Long,
    val imageUrl: String? = null,
    val Country: String? = null,
    val City: String? = null,
)
@kotlinx.serialization.InternalSerializationApi
data class User(
    val id: Int? = null,
    val name: String,
    val email: String,
    @SerialName("created_at")
    val createdAt: Instant? = null
)

// Example: Project table model
@Serializable
data class Project(
    val id: Int? = null,
    val title: String,
    val description: String,
    @SerialName("user_id")
    val userId: Int,
    @SerialName("created_at")
    val createdAt: Instant? = null,
    @SerialName("updated_at")
    val updatedAt: Instant? = null
)

// For insert operations (without auto-generated fields)
@Serializable
data class UserInsert(
    val name: String,
    val email: String
)

@Serializable
data class ProjectInsert(
    val title: String,
    val description: String,
    @SerialName("user_id")
    val userId: Int
)