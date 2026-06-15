package com.example.bachewatch.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.bachewatch.data.ReporteEntity
import com.example.bachewatch.repository.ReporteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ReporteViewModel(
    private val repository: ReporteRepository
) : ViewModel() {

    val reportes = repository.reportes.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun insertarReporte(
        reporte: ReporteEntity
    ) {
        viewModelScope.launch {
            repository.insertarReporte(reporte)
        }
    }

    fun eliminarReporte(
        reporte: ReporteEntity
    ) {
        viewModelScope.launch {
            repository.eliminarReporte(reporte)
        }
    }
}

class ReporteViewModelFactory(
    private val repository: ReporteRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(ReporteViewModel::class.java)) {
            return ReporteViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}