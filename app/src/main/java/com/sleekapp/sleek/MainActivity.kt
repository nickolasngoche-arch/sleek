package com.sleekapp.sleek

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.sleekapp.sleek.ui.NatureAppScreen
import com.sleekapp.sleek.ui.theme.SleekTheme
import com.sleekapp.sleek.viewmodel.NatureViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: NatureViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SleekTheme {
                NatureAppScreen(viewModel = viewModel)
            }
        }
    }
}
