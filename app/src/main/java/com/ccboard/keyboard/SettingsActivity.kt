package com.ccboard.keyboard

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView

class SettingsActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("keyboard_prefs", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 32, 28, 28)
            setBackgroundColor(android.graphics.Color.rgb(242, 244, 248))
        }
        root.addView(TextView(this).apply {
            text = "iOS Keyboard"
            textSize = 28f
            setTextColor(android.graphics.Color.rgb(35, 42, 55))
        })
        root.addView(TextView(this).apply {
            text = "Personalize your keyboard. This rebuild works offline and does not send typed text anywhere."
            textSize = 15f
            setPadding(0, 12, 0, 18)
        })

        root.addView(TextView(this).apply { text = "Keyboard theme"; textSize = 18f })
        listOf("Light", "Dark", "Blue", "Pink", "Mint").forEach { theme ->
            root.addView(Button(this).apply {
                text = if (prefs.getString("theme", "Light") == theme) "✓ $theme" else theme
                setOnClickListener {
                    prefs.edit().putString("theme", theme).apply()
                    recreate()
                }
            })
        }

        root.addView(CheckBox(this).apply {
            text = "Haptic feedback"
            isChecked = prefs.getBoolean("haptic", true)
            setOnCheckedChangeListener { _, checked -> prefs.edit().putBoolean("haptic", checked).apply() }
        })
        root.addView(TextView(this).apply {
            text = "Language and emoji rendering"
            textSize = 18f
            setPadding(0, 14, 0, 6)
        })
        root.addView(TextView(this).apply {
            text = "Use the 🌐 key to switch between Arabic and English layouts. Emoji appearance is provided by Android and may vary by device. An external emoji font cannot change emoji system-wide without supported system-level installation."
            textSize = 14f
        })
        root.addView(Button(this).apply {
            text = "Enable keyboard"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
        })
        root.addView(Button(this).apply {
            text = "Choose keyboard"
            setOnClickListener {
                (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager).showInputMethodPicker()
            }
        })
        root.addView(Button(this).apply {
            text = "Open keyboard test"
            setOnClickListener {
                startActivity(Intent(this@SettingsActivity, KeyboardTestActivity::class.java))
            }
        })
        setContentView(root)
    }
}
