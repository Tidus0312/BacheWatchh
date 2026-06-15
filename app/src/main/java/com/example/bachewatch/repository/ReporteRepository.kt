package com.example.bachewatch.repository

import com.example.bachewatch.data.ReporteDao
import com.example.bachewatch.data.ReporteEntity

class ReporteRepository(
    private val dao: ReporteDao
) {

    val reportes = dao.obtenerReportes()

    suspend fun insertarReporte(
        reporte: ReporteEntity
    ) {
        dao.insertarReporte(reporte)
    }

    suspend fun eliminarReporte(
        reporte: ReporteEntity
    ) {
        dao.eliminarReporte(reporte)
    }

    suspend fun obtenerReportePorId(
        id: Int
    ): ReporteEntity? {
        return dao.obtenerReportePorId(id)
    }
}