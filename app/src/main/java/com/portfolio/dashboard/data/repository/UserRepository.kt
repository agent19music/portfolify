package com.portfolio.dashboard.data.repository


import com.portfolio.dashboard.data.supabase.SupabaseClient
import com.portfolio.dashboard.data.models.User
import com.portfolio.dashboard.data.models.UserInsert
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.result.PostgrestResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor() {

    private val client = SupabaseClient.client

    // Fetch all users
    suspend fun getAllUsers(): List<User> {
        return try {
            client.from("users").select().decodeList<User>()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Fetch user by ID
    suspend fun getUserById(id: Int): User? {
        return try {
            client.from("users")
                .select()
                .equals("id", id)
                .decodeSingleOrNull<User>()
        } catch (e: Exception) {
            null
        }
    }

    // Fetch users with filtering
    suspend fun getUsersByEmail(email: String): List<User> {
        return try {
            client.from("users")
                .select()
                .equals("email", email)
                .decodeList<User>()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Insert new user
    suspend fun insertUser(user: UserInsert): User? {
        return try {
            client.from("users")
                .insert(user)
                .decodeSingle<User>()
        } catch (e: Exception) {
            null
        }
    }

    // Update user
    suspend fun updateUser(id: Int, updates: Map<String, Any>): User? {
        return try {
            client.from("users")
                .update(updates)
                .equals("id", id)
                .decodeSingle<User>()
        } catch (e: Exception) {
            null
        }
    }

    // Delete user
    suspend fun deleteUser(id: Int): Boolean {
        return try {
            client.from("users")
                .delete()
                .equals("id", id)
            true
        } catch (e: Exception) {
            false
        }
    }

    // Fetch with joins (example: users with their projects)
    suspend fun getUsersWithProjects(): List<User> {
        return try {
            client.from("users")
                .select(
                    columns = Columns.raw("""
                        *,
                        projects:projects(*)
                    """.trimIndent())
                )
                .decodeList<User>()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Fetch with pagination
    suspend fun getUsersPaginated(page: Int, pageSize: Int): List<User> {
        return try {
            val from = page * pageSize
            val to = from + pageSize - 1

            client.from("users")
                .select()
                .rangeOrNull()
                .decodeSingle<User>()
        } catch (e: Exception) {
            emptyList()
        }
    }
}

private fun PostgrestResult.equals(
    other: String,
    id: Int
) {
}
