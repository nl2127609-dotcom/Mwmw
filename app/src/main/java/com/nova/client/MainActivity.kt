package com.nova.client

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 40, 30, 30)
            setBackgroundColor(0xFF101116.toInt())
        }

        val title = TextView(this).apply {
            text = "NOVA CLIENT"
            textSize = 28f
            setTextColor(-1)
        }

        val button = Button(this).apply {
            text = "BẬT NOVA HUD"
        }

        layout.addView(title)
        layout.addView(button)
        setContentView(layout)

        button.setOnClickListener {
            if (Settings.canDrawOverlays(this)) {
                startService(
                    Intent(this, FloatingHudService::class.java)
                )
            } else {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        }
    }
}
