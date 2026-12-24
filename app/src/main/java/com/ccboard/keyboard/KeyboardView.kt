package com.ccboard.keyboard

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/** An offline, configurable iOS-inspired keyboard. It never requests network access. */
class KeyboardView(context: Context, private val send: (String) -> Unit) : LinearLayout(context) {
    private var shifted = false
    private var capsLock = false
    private var symbols = false
    private var arabic = false
    private var emojiMode = false
    private var emojiCategory = 0

    private val prefs = context.getSharedPreferences("keyboard_prefs", Context.MODE_PRIVATE)
    private val themeName = prefs.getString("theme", "Light") ?: "Light"
    private val keyColor = when (themeName) {
        "Dark" -> Color.rgb(54, 57, 64)
        "Blue" -> Color.rgb(219, 232, 250)
        "Pink" -> Color.rgb(250, 225, 237)
        "Mint" -> Color.rgb(221, 241, 230)
        else -> Color.WHITE
    }
    private val utilityColor = when (themeName) {
        "Dark" -> Color.rgb(76, 80, 89)
        "Blue" -> Color.rgb(176, 202, 236)
        "Pink" -> Color.rgb(232, 183, 208)
        "Mint" -> Color.rgb(177, 218, 192)
        else -> Color.rgb(190, 198, 211)
    }
    private val surfaceColor = when (themeName) {
        "Dark" -> Color.rgb(32, 34, 39)
        "Blue" -> Color.rgb(202, 216, 235)
        "Pink" -> Color.rgb(242, 207, 225)
        "Mint" -> Color.rgb(202, 229, 212)
        else -> Color.rgb(218, 222, 230)
    }
    private val foregroundColor = if (themeName == "Dark") Color.WHITE else Color.rgb(35, 42, 55)

    private val emojiSets = listOf(
        listOf("😀","😃","😄","😁","😆","😅","😂","🤣","🥹","😊","😇","🙂","🙃","😉","😍","🥰","😘","😋","😎","🤩","🥳","😭","😡","🤔","😴","🥺","😤","🤗","🤭","🫡"),
        listOf("🐶","🐱","🐭","🐹","🐰","🦊","🐻","🐼","🐨","🐯","🦁","🐮","🐸","🐵","🐧","🐦","🦄","🐝","🦋","🐢","🐬","🐳","🦖","🐙"),
        listOf("🍎","🍐","🍊","🍋","🍌","🍉","🍇","🍓","🫐","🍒","🍑","🥭","🍍","🥥","🥑","🍕","🍔","🍟","🌭","🍿","🍩","🍪","🎂","☕"),
        listOf("⚽","🏀","🏈","⚾","🎾","🏐","🏓","🏸","🥊","🎮","🎯","🎲","🎸","🎹","🎧","🎤","🏆","🚗","🚕","🚌","✈️","🚀","🌈","⭐"),
        listOf("❤️","🧡","💛","💚","💙","💜","🖤","🤍","🤎","💔","💕","💞","💓","💗","💖","💘","💝","💟","👍","👎","👏","🙌","🙏","🔥","✨","💯")
    )

    init {
        orientation = VERTICAL
        setPadding(5, 7, 5, 7)
        setBackgroundColor(surfaceColor)
        render()
    }

    private fun render() {
        removeAllViews()
        if (emojiMode) {
            val categories = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
            listOf("😀", "🐻", "🍎", "⚽", "❤️").forEachIndexed { index, icon ->
                categories.addView(key(icon, 1f, true) { emojiCategory = index; render() })
            }
            addView(categories, LayoutParams(LayoutParams.MATCH_PARENT, 0, 0.65f))
            val emojis = emojiSets[emojiCategory]
            emojis.chunked(10).forEach { addEmojiRow(it) }
            val bottom = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
            bottom.addView(key("🌐", 1f, true) { arabic = !arabic; emojiMode = false; render() })
            bottom.addView(key("ABC", 1.3f, true) { emojiMode = false; render() })
            bottom.addView(key("space", 3f, true) { send(" ") })
            bottom.addView(key("⌫", 1f, true) { send("⌫") })
            bottom.addView(key("↵", 1f, true) { send("↵") })
            addView(bottom, LayoutParams(LayoutParams.MATCH_PARENT, 0, 0.9f))
            return
        }

        val rows = when {
            symbols -> listOf(
                listOf("1","2","3","4","5","6","7","8","9","0"),
                listOf("@","#","$","%","&","-","+","(",")","/"),
                listOf("=","*","\\","'"," :", ";","!","?","~")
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

        val top = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
        listOf("📋", "↶", "↷", "⚙").forEachIndexed { idx, icon ->
            top.addView(key(icon, 1f, true) {
                when (idx) {
                    0 -> send("CLIPBOARD")
                    1 -> send("UNDO")
                    2 -> send("REDO")
                    3 -> send("SETTINGS")
                }
            })
        }
        addView(top, LayoutParams(LayoutParams.MATCH_PARENT, 0, 0.55f))

        rows.forEachIndexed { index, row ->
            val line = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER; setPadding(0, 2, 0, 2) }
            if (index == 2 && !symbols) {
                line.addView(key(if (capsLock) "⇪" else "⇧", 1.25f, true) {
                    if (shifted) capsLock = !capsLock
                    shifted = !shifted
                    render()
                })
            }
            row.forEach { raw ->
                val label = if (!symbols && !arabic && (shifted || capsLock)) raw.uppercase() else raw
                line.addView(key(label, 1f) {
                    send(label)
                    if (shifted && !capsLock && !symbols && !arabic) { shifted = false; render() }
                })
            }
            if (index == 2) line.addView(key("⌫", 1.25f, true) { send("⌫") })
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
        addView(bottom, LayoutParams(LayoutParams.MATCH_PARENT, 0, 0.95f))
    }

    private fun addEmojiRow(emojis: List<String>) {
        val line = LinearLayout(context).apply { orientation = HORIZONTAL; gravity = Gravity.CENTER }
        emojis.forEach { emoji -> line.addView(key(emoji, 1f) { send(emoji) }) }
        addView(line, LayoutParams(LayoutParams.MATCH_PARENT, 0, 0.85f))
    }

    private fun key(label: String, weight: Float, utility: Boolean = false, action: () -> Unit): View =
        Button(context).apply {
            text = label
            textSize = when { label.length > 2 -> 12f; label in listOf("😊","😀","🐻","🍎","⚽","❤️") -> 20f; else -> 17f }
            setTextColor(this@KeyboardView.foregroundColor)
            typeface = Typeface.DEFAULT
            isAllCaps = false
            minWidth = 0; minimumWidth = 0; minHeight = 0; minimumHeight = 0
            setPadding(0, 0, 0, 0)
            background = GradientDrawable().apply {
                setColor(if (utility || label in listOf("space","⇧","⇪","⌫","↵","?123","ABC","🌐")) utilityColor else keyColor)
                cornerRadius = 11f
            }
            setOnClickListener {
                if (prefs.getBoolean("haptic", true)) performHapticFeedback(android.view.HapticFeedbackConstants.KEYBOARD_TAP)
                action()
            }
            layoutParams = LayoutParams(0, LayoutParams.MATCH_PARENT, weight).apply { setMargins(2, 2, 2, 2) }
        }
}
