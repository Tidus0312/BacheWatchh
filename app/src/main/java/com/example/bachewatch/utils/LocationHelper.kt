package com.example.bachewatch.utils

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.LocationServices

class LocationHelper(
    private val context: Context
) {

    @SuppressLint("MissingPermission")
    fun obtenerUbicacion(
        onLocationReceived: (
            Double,
            Double
        ) -> Unit
    ) {

        val fusedClient =
            LocationServices.getFusedLocationProviderClient(
                context
            )

        fusedClient.lastLocation
            .addOnSuccessListener { location ->

                location?.let {

                    onLocationReceived(
                        it.latitude,
                        it.longitude
                    )
                }
            }
    }
}