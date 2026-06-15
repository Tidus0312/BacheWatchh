package com.example.bachewatch

import android.app.Application
import com.example.bachewatch.data.ReporteDatabase
import com.example.bachewatch.repository.ReporteRepository

class BacheApplication : Application() {

    lateinit var repository: ReporteRepository
        private set

    override fun onCreate() {
        super.onCreate()

        val database = ReporteDatabase.getDatabase(this)

        repository = ReporteRepository(
            database.reporteDao()
        )
    }
}