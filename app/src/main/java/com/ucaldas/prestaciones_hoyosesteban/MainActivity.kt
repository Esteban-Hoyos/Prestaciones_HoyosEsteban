package com.ucaldas.prestaciones_hoyosesteban

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.ucaldas.prestaciones_hoyosesteban.ui.PrestacionesScreen
import com.ucaldas.prestaciones_hoyosesteban.ui.theme.Prestaciones_HoyosEstebanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Prestaciones_HoyosEstebanTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PrestacionesScreen()
                }
            }
        }
    }
}