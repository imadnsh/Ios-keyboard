package com.ccboard.keyboard

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

/** A self-contained, network-free iOS-inspired IME surface. */
class KeyboardView(context: Context, private val send: (String) -> Unit) : LinearLayout(context) {
    private var shifted = false
    private var symbols = false
    private var arabic = false
    private var emojiMode = false

    private val keyBackground = Color.WHITE
    private val utilityBackground = Color.rgb(190, 198, 211)
    private val surfaceBackground = Color.rgb(218, 222, 230)

    init {
        orientation = VERTICAL
        setPadding(5, 8, 5, 8)
        setBackgroundColor(surfaceBackground)
        render()
    }

    private fun render() {
        removeAllViews()
        if (emojiMode) {
            addEmojiRow(listOf("😀","😂","🥹","😍","😎","😭","❤️","👍","🔥","🎉"))
            addEmojiRow(listOf("😊","😘","🤣","🙏","✨","💯","🤍","🙌","😴","😡"))
            val bottom = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
            bottom.addView(key("🌐", 1f, true) { arabic = !arabic; emojiMode = false; render() })
            bottom.addView(key("ABC", 1.4f, true) { emojiMode = false; render() })
            bottom.addView(key("space", 3f, true) { send(" ") })
            bottom.addView(key("⌫", 1f, true) { send("⌫") })
            bottom.addView(key("↵", 1f, true) { send("↵") })
            addView(bottom, LayoutParams(LayoutParams.MATCH_PARENT, 0, 1f))
            return
        }

        val rows = when {
            symbols -> listOf(
                listOf("1","2","3","4","5","6","7","8","9","0"),
                listOf("@","#","$","%","&","-","+","(",")","/"),
                listOf("=", "*", "\\", "'", ":", ";", "!", "?")
            )
            arabic -> listOf(
                "ض ص ث ق ف غ ع ه خ ح ج".split(" "),
                "ش س ي ب ل ا ت ن م ك".split(" "),
                "ئ ء ؤ ر لا ى ة و ز ظ".split(" ")
            )
            else -> listOf(
                "q w e r t y u i o p".split(" "),
                "a s d f g h j k l".split(" "),
                "z x c v b n m".split(" ")
            )
        }

        rows.forEachIndexed { index, row ->
            val line = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER; setPadding(0, 3, 0, 3) }
            if (index == 2 && !symbols) line.addView(key("⇧", 1f, true) { shifted = !shifted; render() })
            row.forEach { raw ->
                val label = if (!symbols && !arabic && shifted) raw.uppercase() else raw
                line.addView(key(label, 1f) {
                    send(label)
                    if (shifted && !symbols && !arabic) { shifted = false; render() }
                })
            }
            if (index == 2) line.addView(key("⌫", 1f, true) { send("⌫") })
            addView(line, LayoutParams(LayoutParams.MATCH_PARENT, 0, 1f))
        }

        val bottom = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
        bottom.addView(key("🌐", 1f, true) { arabic = !arabic; symbols = false; render() })
        bottom.addView(key(if (symbols) "ABC" else "?123", 1.2f, true) { symbols = !symbols; render() })
        bottom.addView(key("😊", 1f, true) { emojiMode = true; render() })
        bottom.addView(key(",", 0.7f) { send(",") })
        bottom.addView(key("space", 4f, true) { send(" ") })
        bottom.addView(key(".", 0.7f) { send(".") })
        bottom.addView(key("↵", 1.2f, true) { send("↵") })
        addView(bottom, LayoutParams(LayoutParams.MATCH_PARENT, 0, 1f))
    }

    private fun addEmojiRow(emojis: List<String>) {
        val line = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
        emojis.forEach { emoji -> line.addView(key(emoji, 1f) { send(emoji) }) }
        addView(line, LayoutParams(LayoutParams.MATCH_PARENT, 0, 1f))
    }

    private fun key(label: String, weight: Float, utility: Boolean = false, action: () -> Unit): View =
        Button(context).apply {
            text = label
            textSize = when { label.length > 2 -> 12f; label == "😊" -> 20f; else -> 18f }
            setTextColor(Color.rgb(35, 42, 55))
            typeface = Typeface.DEFAULT
            isAllCaps = false
            minWidth = 0; minimumWidth = 0; minHeight = 0; minimumHeight = 0
            setPadding(0, 0, 0, 0)
            background = GradientDrawable().apply {
                setColor(if (utility || label in listOf("space","⇧","⌫","↵","?123","ABC","🌐")) utilityBackground else keyBackground)
                cornerRadius = 12f
            }
            setOnClickListener { action() }
            layoutParams = LayoutParams(0, LayoutParams.MATCH_PARENT, weight).apply { setMargins(2, 2, 2, 2) }
        }
}
