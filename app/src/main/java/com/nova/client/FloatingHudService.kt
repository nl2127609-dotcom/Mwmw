package com.nova.client

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView

class FloatingHudService : Service() {
    private lateinit var wm: WindowManager
    private var hud: LinearLayout? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(
        intent: Intent?, flags: Int, startId: Int
    ): Int {
        if (hud == null) showHud()
        return START_NOT_STICKY
    }

    private fun showHud() {
        wm = getSystemService(WINDOW_SERVICE) as WindowManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)
            background = GradientDrawable().apply {
                setColor(Color.rgb(27, 29, 38))
                cornerRadius = 24f
            }
        }

        val title = TextView(this).apply {
            text = "NOVA CLIENT"
            textSize = 18f
            setTextColor(Color.WHITE)
        }

        val info = TextView(this).apply {
            text = "Floating HUD is active"
            textSize = 13f
            setTextColor(Color.LTGRAY)
        }

        val close = TextView(this).apply {
            text = "ĐÓNG HUD"
            textSize = 14f
            setTextColor(Color.rgb(180, 140, 255))
            setPadding(0, 16, 0, 0)
            setOnClickListener { stopSelf() }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(close)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 30
            y = 200
        }

        hud = layout
        wm.addView(layout, params)
    }

    override fun onDestroy() {
        hud?.let { wm.removeView(it) }
        hud = null
        super.onDestroy()
    }
}
