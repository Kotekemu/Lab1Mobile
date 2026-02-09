package com.example.firstmobilelab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.firstmobilelab.ui.theme.FirstMobileLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FirstMobileLabTheme {
                BusinessCardApp()
            }
        }
    }
}