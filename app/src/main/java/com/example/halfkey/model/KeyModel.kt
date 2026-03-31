package com.example.halfkey.model

sealed class KeyAction {
    data class Character(val char: String) : KeyAction()
    object Backspace : KeyAction()
    object Space : KeyAction()
    object Enter : KeyAction()
    object Shift : KeyAction()
    object SwitchSide : KeyAction() // To toggle between left/right alignment
}

data class KeyModel(
    val label: String,
    val action: KeyAction,
    val weight: Float = 1f
)
