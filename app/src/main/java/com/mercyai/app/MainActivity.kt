
package com.example.mercyai

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var chat: TextView
    private lateinit var input: EditText
    private lateinit var tts: TextToSpeech
    private var speech: SpeechRecognizer? = null

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        tts = TextToSpeech(this, this)
        val l = LinearLayout(this)
        l.orientation = LinearLayout.VERTICAL
        l.setPadding(40, 40, 40, 40)
        val title = TextView(this); title.text = "MercyAI Agent"; title.textSize = 28f; l.addView(title)
        chat = TextView(this); chat.text = "Assalam o Alaikum! BOLO dabao aur bolo: YouTube kholo"; chat.textSize = 18f
        val s = ScrollView(this); s.addView(chat); l.addView(s, LinearLayout.LayoutParams(-1, 0, 1f))
        input = EditText(this); input.hint = "Yahan likho..."; l.addView(input)
        val send = Button(this); send.text = "BHEJO"
        send.setOnClickListener { val m = input.text.toString(); input.setText(""); chat.append("\n\nTum: $m"); jawab(m) }
        l.addView(send)
        val mic = Button(this); mic.text = "🎤 BOLO"; mic.textSize = 20f
        mic.setOnClickListener { suno() }; l.addView(mic)
        setContentView(l)
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 1)
    }

    override fun onInit(st: Int) { if (st == TextToSpeech.SUCCESS) tts.language = Locale("ur", "PK") }

    private fun bolo(t: String) { chat.append("\n\nMercyAI: $t"); tts.speak(t, TextToSpeech.QUEUE_FLUSH, null, "m") }

    private fun suno() {
        speech = SpeechRecognizer.createSpeechRecognizer(this)
        speech?.setRecognitionListener(object : RecognitionListener {
            override fun onResults(r: Bundle?) {
                val suna = r?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.get(0) ?: ""
                chat.append("\n\nTum: $suna"); jawab(suna)
            }
            override fun onError(e: Int) { bolo("Samajh nahi aaya, dobara bolo") }
            override fun onReadyForSpeech(p: Bundle?) { bolo("Sun rahi hun, bolo") }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(v: Float) {}
            override fun onBufferReceived(v: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(p: Bundle?) {}
            override fun onEvent(e: Int, p: Bundle?) {}
        })
        val i = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ur-PK")
        speech?.startListening(i)
    }

    private fun jawab(msg: String) {
        val m = msg.lowercase()
        when {
            m.contains("salam") || m.contains("سلام") -> bolo("salam main mercyAI Hoon")
            m.contains("mrbeast") || m.contains("mr beast") -> { bolo("MrBeast search kar rahi hun"); kholo("https://www.youtube.com/results?search_query=MrBeast") }
            m.contains("youtube") || m.contains("یوٹیوب") -> { bolo("YouTube khol rahi hun"); kholo("https://www.youtube.com") }
            m.contains("google") -> { bolo("Google khol rahi hun"); startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))) }
            m.contains("kaise ho") || m.contains("کیسے ہو") -> bolo("Main theek hun, tum sunao")
            else -> bolo("Ye wala kaam abhi seekh rahi hun: $msg")
        }
    }

    private fun kholo(url: String) {
        val i = Intent(Intent.ACTION_VIEW, Uri.parse(url)); i.setPackage("com.google.android.youtube")
        try { startActivity(i) } catch (e: Exception) { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    override fun onDestroy() { speech?.destroy(); tts.shutdown(); super.onDestroy() }
}