package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Habilita el diseño de pantalla completa (borde a borde)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                // Llamamos directamente a la pantalla de tu lista de videojuegos
                GameListScreen()
            }
        }
    }
}