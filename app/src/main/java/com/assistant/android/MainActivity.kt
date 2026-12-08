package com.assistant.android

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private lateinit var statusText: TextView
    private lateinit var speechManager: SpeechManager

    private val audioPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startListening() else setStatus("مجوز میکروفون داده نشد.")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        speechManager = SpeechManager(this) { recognizedText ->
            setStatus(if (recognizedText.isBlank()) "صدایی تشخیص داده نشد." else "شنیده شد: $recognizedText")
        }

        findViewById<Button>(R.id.listenButton).setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                == PackageManager.PERMISSION_GRANTED
            ) {
                startListening()
            } else {
                audioPermission.launch(Manifest.permission.RECORD_AUDIO)
            }
        }

        findViewById<Button>(R.id.accessibilityButton).setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
    }

    private fun startListening() {
        if (!SpeechManager.isRecognitionAvailable(this)) {
            setStatus("سرویس تشخیص گفتار روی این دستگاه در دسترس نیست.")
            return
        }
        setStatus("در حال گوش‌دادن…")
        speechManager.startListening { message ->
            runOnUiThread { setStatus(message) }
        }
    }

    private fun setStatus(message: String) {
        statusText.text = "وضعیت: $message"
    }

    override fun onDestroy() {
        if (::speechManager.isInitialized) speechManager.destroy()
        super.onDestroy()
    }
}
