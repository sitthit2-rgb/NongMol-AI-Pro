package com.nongmol.agent.voice
import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class NongMolVoiceHandler(context: Context) {
    private var tts: TextToSpeech? = null
    init {
        tts = TextToSpeech(context) { status ->
            if (status != TextToSpeech.ERROR) tts?.language = Locale("th")
        }
    }
    fun speak(text: String) {
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }
}
