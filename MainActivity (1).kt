package com.raza.os

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color
import android.net.Uri
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var status: TextView
    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(Color.rgb(10, 16, 35))
        }

        val title = TextView(this).apply {
            text = "RAZA OS"
            textSize = 34f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "آپ کا ذاتی اسسٹنٹ"
            textSize = 18f
            setTextColor(Color.rgb(120, 210, 255))
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "RAZA AI تیار ہے۔ مائیک بٹن دبائیں۔"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(8, 28, 8, 28)
        }

        fun makeButton(label: String, action: () -> Unit): Button =
            Button(this).apply {
                text = label
                textSize = 16f
                setOnClickListener { action() }
            }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        root.addView(makeButton("🎙 RAZA AI سے بات کریں") { listen() })
        root.addView(makeButton("YouTube کھولیں") { openUrl("https://www.youtube.com") })
        root.addView(makeButton("Google کھولیں") { openUrl("https://www.google.com") })
        root.addView(makeButton("وقت اور تاریخ بتائیں") {
            val now = SimpleDateFormat("hh:mm a، dd MMMM yyyy", Locale("ur", "PK")).format(Date())
            say("ابھی وقت اور تاریخ ہے: $now")
        })
        setContentView(root)
    }

    private fun listen() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), 10)
            return
        }
        try {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ur-PK")
                putExtra(RecognizerIntent.EXTRA_PROMPT, "RAZA AI کو اپنا حکم بولیں")
            }
            startActivityForResult(intent, 11)
        } catch (_: Exception) {
            status.text = "آپ کے موبائل میں Speech Recognition دستیاب نہیں۔"
        }
    }

    @Deprecated("Deprecated by Android but supported for this starter project")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 11 && resultCode == RESULT_OK) {
            val words = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
            status.text = "آپ نے کہا: $words"
            handleCommand(words.lowercase(Locale.ROOT))
        }
    }

    private fun handleCommand(command: String) {
        when {
            command.contains("یوٹیوب") || command.contains("youtube") -> {
                say("یوٹیوب کھول رہا ہوں")
                openUrl("https://www.youtube.com")
            }
            command.contains("گوگل") || command.contains("google") -> {
                say("گوگل کھول رہا ہوں")
                openUrl("https://www.google.com")
            }
            command.contains("وقت") || command.contains("تاریخ") || command.contains("time") -> {
                val now = SimpleDateFormat("hh:mm a، dd MMMM yyyy", Locale("ur", "PK")).format(Date())
                say("ابھی وقت اور تاریخ ہے: $now")
            }
            else -> say("یہ حکم ابھی شامل نہیں ہے۔ آپ یوٹیوب، گوگل، یا وقت پوچھ سکتے ہیں۔")
        }
    }

    private fun openUrl(url: String) {
        try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
        catch (_: Exception) { status.text = "یہ ایپ کھولی نہیں جا سکی۔" }
    }

    private fun say(message: String) {
        status.text = message
        if (::tts.isInitialized) tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, "raza")
    }

    override fun onInit(statusCode: Int) {
        if (statusCode == TextToSpeech.SUCCESS) {
            tts.language = Locale("ur", "PK")
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) tts.shutdown()
        super.onDestroy()
    }
}
