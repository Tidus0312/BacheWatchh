package com.example.bachewatch.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reportes")
data class ReporteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val descripcion: String,

    val fotoUri: String,

    val latitud: Double,

    val longitud: Double,

    val fecha: String,

    val estado: String = "Pendiente",

    val gravedad: String = "Media"
)