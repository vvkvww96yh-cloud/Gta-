package com.example.gtasuboverlay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }

        statusText = TextView(this).apply {
            textSize = 18f
            text = "GTA Sub Overlay - جاهز للفحص"
        }

        val toggleButton = Button(this).apply {
            text = "تشغيل / إيقاف الشريط العائم"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    requestOverlayPermission()
                } else {
                    toggleOverlayService()
                }
            }
        }

        val permButton = Button(this).apply {
            text = "فتح إعدادات الظهور فوق التطبيقات"
            setOnClickListener { requestOverlayPermission() }
        }

        layout.addView(statusText)
        layout.addView(toggleButton)
        layout.addView(permButton)
        setContentView(layout)

        refreshStatus()
    }

    override fun onResume() {
        super.onResume()
        refreshStatus()
    }

    private fun requestOverlayPermission() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:$packageName")
        )
        startActivity(intent)
    }

    private fun toggleOverlayService() {
        val serviceIntent = Intent(this, OverlayService::class.java)
        stopService(serviceIntent)
        startService(serviceIntent)
        statusText.text = "تم إرسال أمر تشغيل الشريط العائم"
    }

    private fun refreshStatus() {
        statusText.text = if (Settings.canDrawOverlays(this)) {
            "صلاحية الظهور فوق التطبيقات: مفعّلة"
        } else {
            "صلاحية الظهور فوق التطبيقات: غير مفعّلة"
        }
    }
}
