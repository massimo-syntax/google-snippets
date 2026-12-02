package com.example.audionotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.audionotes.audionotes.presentation.audnotes.AudnotesRoot
import com.example.audionotes.audionotes.presentation.audnotes.AudnotesScreen
import com.example.audionotes.core.presentation.designsystem.theme.AudioNotesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AudioNotesTheme {
                AudnotesRoot()
            }
        }
    }
}

