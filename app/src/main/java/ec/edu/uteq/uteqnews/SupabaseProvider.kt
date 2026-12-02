package ec.edu.uteq.uteqnews

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

object SupabaseProvider {
    val client = createSupabaseClient(
        supabaseUrl = "https://ilipzhbvrezbujlhxviv.supabase.co",
        supabaseKey = "sb_publishable_62zzW3VuuP9Z4UyH9nGrKA_VOOmzkQk"
    ) {
        install(Postgrest)
    }
}

object Repo {
    suspend fun noticias(): List<Noticia> =
        SupabaseProvider.client.from("noticias").select {
            order("fecha", Order.DESCENDING)
            limit(10)
        }.decodeList<Noticia>()

    suspend fun videos(): List<VideoYt> =
        SupabaseProvider.client.from("videos_youtube").select {
            order("fecha", Order.DESCENDING)
            limit(10)
        }.decodeList<VideoYt>()

    suspend fun revistas(): List<Revista> =
        SupabaseProvider.client.from("revistas").select {
            order("anio", Order.DESCENDING)
            order("mes", Order.DESCENDING)
            order("id", Order.ASCENDING)
            limit(10)
        }.decodeList<Revista>()
}
