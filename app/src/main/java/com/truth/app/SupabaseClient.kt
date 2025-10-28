package com.truth.app

import io.supabase.gotrue.GoTrue
import io.supabase.postgrest.Postgrest
import io.supabase.realtime.Realtime
import io.supabase.storage.Storage

object SupabaseClient {

    // TODO: Replace with your actual Supabase URL and Key
    private const val SUPABASE_URL = "YOUR_SUPABASE_URL"
    private const val SUPABASE_KEY = "YOUR_SUPABASE_KEY"

    val goTrue = GoTrue(SUPABASE_URL, SUPABASE_KEY)
    val postgrest = Postgrest(SUPABASE_URL, SUPABASE_KEY)
    val realtime = Realtime(SUPABASE_URL, SUPABASE_KEY)
    val storage = Storage(SUPABASE_URL, SUPABASE_KEY)

}
