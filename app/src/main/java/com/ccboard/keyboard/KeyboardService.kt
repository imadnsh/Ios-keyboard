package com.ccboard.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection

class KeyboardService : InputMethodService() {
    override fun onCreateInputView(): View = KeyboardView(this) { text ->
        val ic: InputConnection? = currentInputConnection
        when (text) {
            "⌫" -> ic?.deleteSurroundingText(1, 0)
            "↵" -> {
                val action = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
                if (action != null && action != EditorInfo.IME_ACTION_NONE && action != EditorInfo.IME_ACTION_UNSPECIFIED) {
                    ic?.performEditorAction(action)
                } else {
                    ic?.commitText("\n", 1)
                }
            }
            else -> ic?.commitText(text, 1)
        }
    }
}
