package com.example.bachewatch.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.bachewatch.utils.LocationHelper
import android.net.Uri
import coil.compose.AsyncImage
import com.example.bachewatch.utils.crearImagenUri
import com.example.bachewatch.viewmodel.ReporteViewModel
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import com.example.bachewatch.data.ReporteEntity
import com.example.bachewatch.utils.guardarImagen

@Composable
fun ReporteScreen(
    viewModel: ReporteViewModel
) {

    val context = LocalContext.current

    var latitud by remember {
        mutableStateOf("")
    }

    var longitud by remember {
        mutableStateOf("")
    }

    val locationHelper = remember {
        LocationHelper(context)
    }
    var bitmap by remember {
        mutableStateOf<android.graphics.Bitmap?>(null)
    }
    var descripcion by remember {
        mutableStateOf("")
    }
    var gravedad by remember {
        mutableStateOf("Media")
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {

                locationHelper.obtenerUbicacion {
                        lat,
                        lon ->

                    latitud = lat.toString()
                    longitud = lon.toString()
                }
            }
        }

    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicturePreview()
        ) { capturedBitmap ->

            bitmap = capturedBitmap
        }

    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                cameraLauncher.launch(null)
            }
        }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Nuevo Reporte",
            style =
                MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {

                permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            }
        ) {

            Text(
                "Obtener Ubicación"
            )
        }
        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {
                cameraPermissionLauncher.launch(
                    Manifest.permission.CAMERA
                )
            }
        ) {
            Text("Tomar Fotografía")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Latitud: $latitud"
        )

        Text(
            text = "Longitud: $longitud"
        )


        Spacer(
            modifier = Modifier.height(16.dp)
        )

        bitmap?.let {

            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "Foto del bache",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }

        OutlinedTextField(
            value = descripcion,
            onValueChange = {
                descripcion = it
            },
            label = {
                Text("Descripción")
            },
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Gravedad"
        )

        Row {

            RadioButton(
                selected = gravedad == "Baja",
                onClick = {
                    gravedad = "Baja"
                }
            )

            Text("Baja")
        }

        Row {

            RadioButton(
                selected = gravedad == "Media",
                onClick = {
                    gravedad = "Media"
                }
            )

            Text("Media")
        }

        Row {

            RadioButton(
                selected = gravedad == "Alta",
                onClick = {
                    gravedad = "Alta"
                }
            )

            Text("Alta")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {

                if (
                    descripcion.isNotBlank()
                    && bitmap != null
                    && latitud.isNotBlank()
                    && longitud.isNotBlank()
                ) {

                    val rutaImagen =
                        guardarImagen(
                            context,
                            bitmap!!
                        )

                    val fecha =
                        java.text.SimpleDateFormat(
                            "dd/MM/yyyy HH:mm",
                            java.util.Locale.getDefault()
                        ).format(
                            java.util.Date()
                        )

                    val reporte = ReporteEntity(

                        descripcion = descripcion,

                        fotoUri = rutaImagen,

                        latitud = latitud.toDouble(),

                        longitud = longitud.toDouble(),

                        fecha = fecha,

                        gravedad = gravedad
                    )

                    android.widget.Toast.makeText(
                        context,
                        "Reporte guardado",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()

                    viewModel.insertarReporte(
                        reporte
                    )
                }
            }
        ) {
            Text("Guardar Reporte")
        }

    }
}