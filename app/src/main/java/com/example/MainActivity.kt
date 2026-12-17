package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.PulsoCasaApp
import com.example.ui.theme.PulsoCasaTheme
import com.example.viewmodel.FitnessViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PulsoCasaTheme {
                val fitnessViewModel: FitnessViewModel = viewModel()
                PulsoCasaApp(viewModel = fitnessViewModel)
            }
        }
    }
}
