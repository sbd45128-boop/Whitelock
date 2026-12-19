package com.white444.whitelock

import android.app.Activity
import android.os.Bundle
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.view.MotionEvent
import android.widget.*

class MainActivity : Activity() {
    private lateinit var status: TextView
    private val prefs by lazy { getSharedPreferences("whitelock_profiles", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(12, 12, 14)
        window.navigationBarColor = Color.rgb(12, 12, 14)
        buildUi()
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 26, 22, 20)
            setBackgroundColor(Color.rgb(12, 12, 14))
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        content.addView(label("WHITELOCK", 30, Color.WHITE, true))
        content.addView(label("WHITE444  •  AI MOUSE & SENSITIVITY LAB", 12, Color.LTGRAY, false))
        content.addView(space(22))
        status = label("SYSTEM STATUS  •  Ready", 14, Color.rgb(160, 220, 180), true)
        content.addView(panel(status))

        content.addView(section("AI SENSITIVITY LAB"))
        val dpiInput = edit("Mouse DPI (example: 1200)", 2)
        val scaleInput = edit("X/Y scale (example: 1.00)", 8194)
        content.addView(dpiInput)
        content.addView(space(8))
        content.addView(scaleInput)
        content.addView(action("CALCULATE DPI PROFILE") {
            val dpi = dpiInput.text.toString().toFloatOrNull()
            val scale = scaleInput.text.toString().toFloatOrNull()
            if (dpi == null || dpi <= 0 || scale == null || scale <= 0) {
                status.text = "Enter a valid DPI and positive X/Y scale."
            } else {
                status.text = "Calculated effective DPI: ${"%.1f".format(dpi * scale)}"
            }
        })

        content.addView(section("USB MOUSE DIAGNOSTICS"))
        content.addView(label("Move a connected mouse in the test area. Android event delivery is not a certified hardware polling-rate measurement.", 13, Color.LTGRAY, false))
        val testArea = TextView(this).apply {
            text = "TOUCH / MOVE HERE\nInput events: 0"
            gravity = Gravity.CENTER
            textSize = 14f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(35, 35, 40))
            setPadding(12, 30, 12, 30)
        }
        var count = 0
        testArea.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_MOVE || event.action == MotionEvent.ACTION_DOWN) {
                count++
                testArea.text = "INPUT EVENTS RECEIVED\n$count"
            }
            true
        }
        content.addView(space(8))
        content.addView(testArea)

        content.addView(section("DEVICE PERFORMANCE"))
        content.addView(action("CHECK DEVICE INFO") {
            val am = getSystemService(ACTIVITY_SERVICE) as android.app.ActivityManager
            val mi = android.app.ActivityManager.MemoryInfo()
            am.getMemoryInfo(mi)
            val total = mi.totalMem / (1024 * 1024)
            val avail = mi.availMem / (1024 * 1024)
            status.text = "RAM: ${avail}MB free / ${total}MB total • Android ${android.os.Build.VERSION.RELEASE}"
        })
        content.addView(action("SAVE OFFLINE PROFILE") {
            prefs.edit().putString("profile", "WHITE444 default profile").apply()
            status.text = "Offline profile saved on this device."
        })
        content.addView(action("RESTORE OFFLINE PROFILE") {
            status.text = prefs.getString("profile", "No saved profile found.") ?: "No saved profile found."
        })
        content.addView(space(20))
        content.addView(label("SAFE MODE • NO GAME FILE MODIFICATION • NO AUTO-AIM", 11, Color.GRAY, true))
        setContentView(root)
    }

    private fun edit(hintText: String, type: Int) = EditText(this).apply {
        hint = hintText
        setHintTextColor(Color.GRAY)
        setTextColor(Color.WHITE)
        inputType = type
        setPadding(16, 12, 16, 12)
        setBackgroundColor(Color.rgb(35, 35, 40))
    }
    private fun label(s: String, size: Int, color: Int, bold: Boolean) = TextView(this).apply {
        text = s; textSize = size.toFloat(); setTextColor(color)
        if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
        setPadding(0, 5, 0, 5)
    }
    private fun section(s: String) = label(s, 14, Color.WHITE, true).apply { setPadding(0, 22, 0, 10) }
    private fun space(h: Int) = TextView(this).apply { height = h }
    private fun panel(v: TextView) = LinearLayout(this).apply {
        setPadding(14, 12, 14, 12); setBackgroundColor(Color.rgb(28, 28, 32)); addView(v)
    }
    private fun action(s: String, fn: () -> Unit) = Button(this).apply {
        text = s; setTextColor(Color.WHITE); setBackgroundColor(Color.rgb(48, 48, 55))
        setOnClickListener { fn() }
    }
}
