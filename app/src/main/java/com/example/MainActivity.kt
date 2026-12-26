package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.PetCareApp
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.PetCareViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PetCareViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            MyApplicationTheme(
                appTheme = state.selectedTheme,
                themeMode = state.selectedThemeMode
            ) {
                PetCareApp(viewModel = viewModel)
            }
        }
    }
}
