package com.example.halfkey.controller

import android.view.KeyEvent
import android.view.inputmethod.InputConnection
import com.example.halfkey.model.KeyAction
import android.util.Log

class KeyboardController(private val inputConnectionProvider: () -> InputConnection?) {

    private var isShifted = false

    fun handleAction(action: KeyAction, onShiftToggle: (Boolean) -> Unit, onSideToggle: () -> Unit) {
        val ic = inputConnectionProvider()
        if (ic == null) {
            Log.e("HalfKey", "InputConnection is null!")
            return
        }

        when (action) {
            is KeyAction.Character -> {
                val text = if (isShifted) action.char.uppercase() else action.char.lowercase()
                ic.commitText(text, 1)
                if (isShifted) {
                    isShifted = false
                    onShiftToggle(false)
                }
            }
            KeyAction.Backspace -> {
                // Better backspace handling: if there is a selection, delete it, otherwise delete 1 char
                val selectedText = ic.getSelectedText(0)
                if (selectedText.isNullOrEmpty()) {
                    ic.deleteSurroundingText(1, 0)
                } else {
                    ic.commitText("", 1)
                }
            }
            KeyAction.Space -> {
                ic.commitText(" ", 1)
            }
            KeyAction.Enter -> {
                ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
                ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))
            }
            KeyAction.Shift -> {
                isShifted = !isShifted
                onShiftToggle(isShifted)
            }
            KeyAction.SwitchSide -> {
                onSideToggle()
            }
        }
    }
}
