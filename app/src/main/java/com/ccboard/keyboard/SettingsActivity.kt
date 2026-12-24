package com.ccboard.keyboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class SettingsActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
  val layout=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(32,40,32,32) }
  layout.addView(TextView(this).apply { text="iOS Keyboard"; textSize=26f })
  layout.addView(TextView(this).apply { text="A simple keyboard with an iOS-inspired appearance. This clean rebuild does not download files or use network access."; textSize=16f; setPadding(0,20,0,20) })
  layout.addView(Button(this).apply { text="Enable keyboard"; setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) } })
  layout.addView(Button(this).apply { text="Choose keyboard"; setOnClickListener { (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager).showInputMethodPicker() } })
  setContentView(layout)
 }
}
