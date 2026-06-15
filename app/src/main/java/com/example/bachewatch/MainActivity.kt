package com.example.bachewatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.bachewatch.navigation.AppNavigation
import com.example.bachewatch.viewmodel.ReporteViewModel
import com.example.bachewatch.viewmodel.ReporteViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: ReporteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as BacheApplication

        viewModel = ViewModelProvider(
            this,
            ReporteViewModelFactory(
                app.repository
            )
        )[ReporteViewModel::class.java]

        setContent {

            AppNavigation(
                viewModel = viewModel
            )
        }
    }
}