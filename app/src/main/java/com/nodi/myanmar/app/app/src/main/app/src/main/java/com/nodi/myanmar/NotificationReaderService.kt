
package com.nodi.myanmar

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.speech.tts.TextToSpeech
import java.util.Locale

class NotificationReaderService : NotificationListenerService(),
    TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private var ready = false

    override fun onCreate() {
        super.onCreate()
        tts = TextToSpeech(this, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale("my", "MM"))
            ready = result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (!ready) return

        val extras = sbn.notification.extras
        val title = extras.getCharSequence("android.title")?.toString() ?: ""
        val message = extras.getCharSequence("android.text")?.toString() ?: ""

        if (title.isBlank() && message.isBlank()) return

        val spokenText = "$title။ $message"
        tts.speak(spokenText, TextToSpeech.QUEUE_ADD, null, sbn.key)
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
    }
    
