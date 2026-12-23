
package com.nova.client

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Switch
import android.widget.Toast

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 14, 22)
    private val panel = Color.rgb(25, 29, 42)
    private val accent = Color.rgb(125, 95, 255)
    private val white = Color.WHITE
    private val muted = Color.rgb(160, 165, 185)

    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(30))
            setBackgroundColor(bg)
        }

        scroll.addView(root)
        setContentView(scroll)

        buildInterface()
    }

    private fun buildInterface() {

        addText("NOVA CLIENT", 28, accent, true)
        addText("NATIVE ANDROID CLIENT", 11, muted, true)

        space(26)

        val header = card()
        header.addView(text("NOVA", 25, white, true))
        header.addView(text("ARM32 EDITION", 12, accent, true))
        header.addView(text("Version 1.0.0", 13, muted, false))
        root.addView(header)

        space(20)

        addText("MAIN MENU", 14, muted, true)

        addButton("HUD SETTINGS") {
            showMessage("HUD settings")
        }

        addButton("VIEW MODEL") {
            showMessage("View Model settings")
        }

        addButton("ANIMATION") {
            showMessage("Animation settings")
        }

        addButton("CLIENT SETTINGS") {
            showMessage("Client settings")
        }

        space(20)

        addText("FEATURES", 14, muted, true)

        addSwitch("Custom HUD")
        addSwitch("Smooth Interface")
        addSwitch("Compact Menu")
        addSwitch("Dark Theme")

        space(20)

        addText("DEVICE", 14, muted, true)

        val info = card()
        info.addView(text("Architecture: ARM32", 14, white, false))
        info.addView(text("Platform: Android", 14, white, false))
        info.addView(text("Minecraft: Bedrock 1.26.70", 14, white, false))
        root.addView(info)

        space(25)

        addText("NOVA CLIENT", 12, muted, true)
        addText("Independent Android interface", 11, muted, false)
    }

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = GradientDrawable().apply {
                setColor(panel)
                cornerRadius = dp(14).toFloat()
            }
            layoutParams = LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                bottomMargin = dp(12)
            }
        }
    }

    private fun addButton(
        label: String,
        action: () -> Unit
    ) {
        val button = TextView(this).apply {
            text = label
            textSize = 14f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(white)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), 0, dp(16), 0)

            background = GradientDrawable().apply {
                setColor(panel)
                cornerRadius = dp(12).toFloat()
            }

            setOnClickListener { action() }

            layoutParams = LinearLayout.LayoutParams(
                -1, dp(54)
            ).apply {
                bottomMargin = dp(10)
            }
        }

        root.addView(button)
    }

    private fun addSwitch(label: String) {
        val item = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(8), dp(14), dp(8))
            background = GradientDrawable().apply {
                setColor(panel)
                cornerRadius = dp(10).toFloat()
            }
            layoutParams = LinearLayout.LayoutParams(
                -1, dp(55)
            ).apply {
                bottomMargin = dp(8)
            }
        }

        val title = TextView(this).apply {
            text = label
            textSize = 14f
            setTextColor(white)
            layoutParams = LinearLayout.LayoutParams(
                0, -2, 1f
            )
        }

        val toggle = Switch(this).apply {
            isChecked = false
            setOnCheckedChangeListener { _, enabled ->
                Toast.makeText(
                    this@MainActivity,
                    "$label: ${if (enabled) "ON" else "OFF"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        item.addView(title)
        item.addView(toggle)
        root.addView(item)
    }

    private fun addText(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean
    ) {
        root.addView(text(value, size, color, bold))
    }

    private fun text(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(4), 0, dp(4))
        }
    }

    private fun space(value: Int) {
        root.addView(View(this), LinearLayout.LayoutParams(1, dp(value)))
    }

    private fun showMessage(value: String) {
        Toast.makeText(this, value, Toast.LENGTH_SHORT).show()
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
