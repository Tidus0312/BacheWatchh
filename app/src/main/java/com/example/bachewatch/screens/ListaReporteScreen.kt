package com.example.bachewatch.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bachewatch.viewmodel.ReporteViewModel

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


@Composable
fun ListaReportesScreen(
    viewModel: ReporteViewModel
) {

    val reportes by viewModel.reportes.collectAsState()

    var imagenSeleccionada by remember {
        mutableStateOf<String?>(null)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        items(reportes) { reporte ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    AsyncImage(
                        model = reporte.fotoUri,
                        contentDescription = "Foto del bache",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clickable {
                                imagenSeleccionada = reporte.fotoUri
                            },
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        text = reporte.descripcion
                    )

                    Text(
                        text = reporte.fecha
                    )

                    Text(
                        text = "Gravedad: ${reporte.gravedad}"
                    )

                    Text(
                        text = "Lat: ${reporte.latitud}"
                    )

                    Text(
                        text = "Lon: ${reporte.longitud}"
                    )
                }
            }
        }
    }
    imagenSeleccionada?.let { rutaImagen ->

        AlertDialog(
            onDismissRequest = {
                imagenSeleccionada = null
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        imagenSeleccionada = null
                    }
                ) {
                    Text("Cerrar")
                }
            },

            text = {

                AsyncImage(
                    model = rutaImagen,
                    contentDescription = "Imagen ampliada",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
            }
        )
    }
}