package com.example.bachewatch.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ReporteDao {

    @Insert
    suspend fun insertarReporte(
        reporte: ReporteEntity
    )

    @Update
    suspend fun actualizarReporte(
        reporte: ReporteEntity
    )

    @Delete
    suspend fun eliminarReporte(
        reporte: ReporteEntity
    )

    @Query("SELECT * FROM reportes ORDER BY id DESC")
    fun obtenerReportes(): Flow<List<ReporteEntity>>

    @Query("SELECT * FROM reportes WHERE id = :id")
    suspend fun obtenerReportePorId(
        id: Int
    ): ReporteEntity?
}