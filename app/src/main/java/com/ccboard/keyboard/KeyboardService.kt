package com.ccboard.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.InputConnection

class KeyboardService : InputMethodService() {
 override fun onCreateInputView(): View = KeyboardView(this) { text ->
  val ic: InputConnection? = currentInputConnection
  when(text) { "⌫" -> ic?.deleteSurroundingText(1,0); "↵" -> ic?.performEditorAction(android.view.inputmethod.EditorInfo.IME_ACTION_DONE); "🌐" -> switchToNextInputMethod(false); else -> ic?.commitText(text,1) }
 }
}
