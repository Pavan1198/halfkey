package com.example.halfkey

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    InstructionsScreen(
                        onEnableKeyboard = {
                            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
                        },
                        onSwitchKeyboard = {
                            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                            imm.showInputMethodPicker()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun InstructionsScreen(onEnableKeyboard: () -> Unit, onSwitchKeyboard: () -> Unit) {
    var textState by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "HalfKey One-Handed Keyboard",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Button(
            onClick = onEnableKeyboard,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text("1. Enable HalfKey in Settings")
        }
        
        Button(
            onClick = onSwitchKeyboard,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text("2. Switch to HalfKey")
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        TextField(
            value = textState,
            onValueChange = { textState = it },
            placeholder = { Text("Test the keyboard here...") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
