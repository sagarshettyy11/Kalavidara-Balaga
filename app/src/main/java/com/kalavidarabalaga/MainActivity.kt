package com.kalavidarabalaga

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kalavidarabalaga.navigation.AppNavigation
import com.kalavidarabalaga.ui.theme.KalavidaraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KalavidaraTheme {
                AppNavigation()
            }
        }
    }
}
