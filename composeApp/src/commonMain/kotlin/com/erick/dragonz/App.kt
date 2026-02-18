package com.erick.dragonz

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.erick.dragonz.ui.navigation.NavigationWrapper
import com.erick.dragonz.utils.Screens
import org.koin.compose.KoinContext

@Composable
fun App() {
    KoinContext {
        MaterialTheme {
            NavigationWrapper(startDestinationInput = Screens.HOME)
        }
    }
}