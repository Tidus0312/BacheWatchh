package com.example.bachewatch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onReportarClick: () -> Unit,
    onVerReportesClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "BacheAlert",
            style = MaterialTheme.typography.headlineLarge
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),

            onClick = onReportarClick
        ) {
            Text("Reportar Bache")
        }

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),

            onClick = onVerReportesClick
        ) {
            Text("Ver Reportes")
        }
    }
}