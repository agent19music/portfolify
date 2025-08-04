package com.portfolio.dashboard.data.supabase

import com.google.android.datatransport.runtime.dagger.Module
import com.google.android.datatransport.runtime.dagger.Provides
import dagger.hilt.InstallIn
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.SupabaseClient as SupabaseClientInterface // Alias import
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage
import javax.inject.Singleton

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://supabase.com/dashboard/project/ogcvtkdbdnynvebiurqb", // Replace with your Supabase project URL
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im9nY3Z0a2RiZG55bnZlYml1cnFiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NDQxMzExNTAsImV4cCI6MjA1OTcwNzE1MH0.CgqWGJCntxkBBx4PaYufpAIZQM0L5Jkm2K9CxLhqtlo"      // Replace with your Supabase anon key
    ) {
        install(Postgrest)
        install(Realtime)
        install(Storage)
    }
}

// Alternative: If you're using Hilt DI, create a module

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {
    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClientInterface = createSupabaseClient( // Use aliased import
        supabaseUrl = "YOUR_SUPABASE_URL",
        supabaseKey = "YOUR_ANON_KEY"
    ) {
        install(Postgrest)
        install(Realtime)
        install(Storage)
    }
}
