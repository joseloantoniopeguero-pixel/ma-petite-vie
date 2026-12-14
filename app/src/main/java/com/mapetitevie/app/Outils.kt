package com.mapetitevie.app

import android.content.Context
import android.speech.tts.TextToSpeech
import com.mapetitevie.moteur.Vie
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.util.Locale

val json = Json { ignoreUnknownKeys = true; encodeDefaults = true; allowStructuredMapKeys = true }

/** Les vies sont gardées dans des fichiers JSON, une par vie. */
object Sauvegarde {
    private fun dossier(ctx: Context) = File(ctx.filesDir, "vies").apply { mkdirs() }

    fun garder(ctx: Context, v: Vie) = ecrire(ctx, v.id, json.encodeToString(v))

    @Synchronized
    fun ecrire(ctx: Context, id: String, texte: String) {
        val f = File(dossier(ctx), "$id.json")
        val tmp = File(dossier(ctx), "$id.tmp")
        tmp.writeText(texte)
        tmp.renameTo(f)
    }

    fun toutes(ctx: Context): List<Vie> = dossier(ctx).listFiles { f -> f.name.endsWith(".json") }.orEmpty()
        .sortedByDescending { it.lastModified() }
        .mapNotNull { runCatching { json.decodeFromString<Vie>(it.readText()) }.getOrNull() }

    fun effacer(ctx: Context, v: Vie) { File(dossier(ctx), "${v.id}.json").delete() }
}

/** Lecture à voix haute en français (pour les petits lecteurs). */
object Lecteur {
    private var tts: TextToSpeech? = null
    private var pret = false

    fun init(ctx: Context) {
        if (tts != null) return
        tts = TextToSpeech(ctx.applicationContext) { st ->
            if (st == TextToSpeech.SUCCESS) {
                tts?.language = Locale.FRANCE
                tts?.setSpeechRate(0.92f)
                pret = true
            }
        }
    }

    fun lire(texte: String) {
        if (!pret) return
        val propre = texte.replace(Regex("[\\p{So}\\p{Cn}\\uFE0F\\u200D]"), " ").replace("€", " euros").replace("/20", " sur 20")
        tts?.speak(propre, TextToSpeech.QUEUE_FLUSH, null, "lecture")
    }

    fun stop() { tts?.stop() }
}
