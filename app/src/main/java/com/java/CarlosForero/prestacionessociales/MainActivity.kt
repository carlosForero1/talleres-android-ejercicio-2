package com.java.CarlosForero.prestacionessociales

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.java.CarlosForero.prestacionessociales.ui.PrestacionesScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrestacionesScreen()
        }
    }
}