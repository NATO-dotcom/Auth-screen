package com.example.chill

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import com.example.chill.ui.features.auth.signup.presentation.RegisterScreen1
import com.example.chill.ui.theme.ChillTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChillTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerpadding ->
                    RegisterScreen1(
                        modifier = Modifier
                            .padding(innerpadding)
                    )
                }
            }
        }
    }
}
