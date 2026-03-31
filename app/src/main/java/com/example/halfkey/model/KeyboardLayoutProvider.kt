package com.example.halfkey.model

object KeyboardLayoutProvider {
    fun getTopHalf(): List<List<KeyModel>> = listOf(
        listOf("0", "1", "Q", "W", "E", "R", "T").map { createKey(it) },
        listOf("2", "3", "A", "S", "D", "F").map { createKey(it) },
        listOf("4", "5", "Z", "X", "C", "V").map { createKey(it) }
    )

    fun getBottomHalf(): List<List<KeyModel>> = listOf(
        listOf("6", "7", "Y", "U", "I", "O", "P").map { createKey(it) },
        listOf("8", "9", "G", "H", "J", "K", "L").map { createKey(it) },
        // Del key now uses a cross-like symbol (✖) and is placed in the bottom row
        listOf("B", "N", "M").map { createKey(it) } + listOf(KeyModel("⌫", KeyAction.Backspace))
    )

    fun getActionKeys(): List<KeyModel> = listOf(
        KeyModel("Shift", KeyAction.Shift, 1.2f),
        KeyModel("Space", KeyAction.Space, 3.5f),
        KeyModel("Enter", KeyAction.Enter, 1.2f),
        KeyModel("Side", KeyAction.SwitchSide, 1.1f)
    )

    private fun createKey(label: String): KeyModel {
        return KeyModel(label, KeyAction.Character(label))
    }
}
