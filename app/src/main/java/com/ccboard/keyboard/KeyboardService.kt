package com.ccboard.keyboard

import android.content.Intent
import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection

class KeyboardService : InputMethodService() {
    override fun onCreateInputView(): View = KeyboardView(this) { text ->
        val ic: InputConnection? = currentInputConnection
        when (text) {
            "⌫" -> {
                val selected = ic?.getSelectedText(0)
                if (!selected.isNullOrEmpty()) ic?.commitText("", 1)
                else ic?.deleteSurroundingText(1, 0)
            }
            "↵" -> {
                val action = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
                if (action != null && action != EditorInfo.IME_ACTION_NONE && action != EditorInfo.IME_ACTION_UNSPECIFIED) {
                    ic?.performEditorAction(action)
                } else ic?.commitText("\n", 1)
            }
            "🌐" -> switchToNextInputMethod(false)
            "SETTINGS" -> {
                val intent = Intent(this, SettingsActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
            }
            "CLIPBOARD" -> {\n                val clipboard = getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager\n                val clip = clipboard.primaryClip\n                if (clip != null && clip.itemCount > 0) {\n                    val itemText = clip.getItemAt(0).coerceToText(this)\n                    if (!itemText.isNullOrEmpty()) ic?.commitText(itemText, 1)\n                }\n            }\n            "COPY" -> ic?.performContextMenuAction(android.R.id.copy)
            "UNDO" -> ic?.performContextMenuAction(android.R.id.undo)
            "REDO" -> ic?.performContextMenuAction(android.R.id.redo)
            else -> ic?.commitText(text, 1)
        }
    }
}
