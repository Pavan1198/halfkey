package com.example.halfkey.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.halfkey.controller.KeyboardController
import com.example.halfkey.model.KeyboardLayoutProvider
import com.example.halfkey.model.KeyModel
import com.example.halfkey.model.KeyAction

private val GboardBg = Color(0xFFECEFF1)
private val GboardKeyDefault = Color.White
private val GboardKeyAction = Color(0xFFCFD8DC)
private val GboardKeyText = Color(0xFF263238)

@Composable
fun KeyboardView(
    controller: KeyboardController,
    isLeftAligned: Boolean,
    isShifted: Boolean,
    onShiftToggle: (Boolean) -> Unit,
    onSideToggle: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(360.dp),
        color = Color.Transparent
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.68f) // Slightly wider for shifting
                    .align(Alignment.BottomEnd)
                    .background(GboardBg, RoundedCornerShape(topStart = 16.dp))
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Top Half: Numbers 0-5 + QWERT...
                KeyboardSection(
                    rows = KeyboardLayoutProvider.getTopHalf(),
                    isShifted = isShifted,
                    onClick = { action -> controller.handleAction(action, onShiftToggle, onSideToggle) }
                )
                
                Spacer(modifier = Modifier.height(2.dp))
                
                // Bottom Half: Numbers 6-9 + YUIOP... + G-L + BNM-Del
                KeyboardSection(
                    rows = KeyboardLayoutProvider.getBottomHalf(),
                    isShifted = isShifted,
                    onClick = { action -> controller.handleAction(action, onShiftToggle, onSideToggle) }
                )

                // Bottom Action Keys
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    KeyboardLayoutProvider.getActionKeys().forEach { key ->
                        KeyButton(
                            key = key,
                            modifier = Modifier.weight(key.weight),
                            isShifted = isShifted,
                            onClick = {
                                controller.handleAction(key.action, onShiftToggle, onSideToggle)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun KeyboardSection(
    rows: List<List<KeyModel>>,
    isShifted: Boolean,
    onClick: (KeyAction) -> Unit
) {
    val maxKeysPerRow = 7

    rows.forEach { row ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val labelString = row.joinToString("") { it.label }
            
            // Shift logic:
            // 2nd row (contains A), 3rd row (contains Z), and bottom row (contains B) should shift right.
            val shouldShiftRight = labelString.contains("A") || 
                                   labelString.contains("Z") || 
                                   labelString.contains("B")
            
            if (shouldShiftRight) {
                // If it's the bottom row (B N M), we shift more (3 slots)
                // Otherwise (A row or Z row), we shift by 1 slot
                val shiftAmount = if (labelString.contains("B")) (maxKeysPerRow - row.size) else 1
                repeat(shiftAmount) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }

            row.forEach { key ->
                KeyButton(
                    key = key,
                    modifier = Modifier.weight(1f),
                    isShifted = isShifted,
                    onClick = { onClick(key.action) }
                )
            }

            // Fill remaining space at the end if the row is not full and we didn't shift it fully
            val currentVisibleKeys = row.size + (if (shouldShiftRight) (if (labelString.contains("B")) (maxKeysPerRow - row.size) else 1) else 0)
            if (currentVisibleKeys < maxKeysPerRow) {
                repeat(maxKeysPerRow - currentVisibleKeys) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun KeyButton(
    key: KeyModel,
    modifier: Modifier = Modifier,
    isShifted: Boolean,
    onClick: () -> Unit
) {
    val displayLabel = if (key.action is KeyAction.Character) {
        if (isShifted) key.label.uppercase() else key.label.lowercase()
    } else {
        key.label
    }

    val isFunctionalKey = key.action !is KeyAction.Character

    Box(
        modifier = modifier
            .height(44.dp)
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(6.dp))
            .clip(RoundedCornerShape(6.dp))
            .background(if (isFunctionalKey) GboardKeyAction else GboardKeyDefault)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = true, color = Color.Gray),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = displayLabel,
            fontSize = if (isFunctionalKey) 14.sp else 16.sp,
            fontWeight = FontWeight.Medium,
            color = GboardKeyText
        )
    }
}
