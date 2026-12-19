package com.example.firstrentmirror

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.firstrentmirror.ui.FirstRentApp
import com.example.firstrentmirror.ui.theme.FirstRentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstRentTheme {
                FirstRentApp()
            }
        }
    }
}
