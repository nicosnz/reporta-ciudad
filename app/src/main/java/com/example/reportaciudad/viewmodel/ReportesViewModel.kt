package com.example.reportaciudad.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reportaciudad.data.model.FiltroReportes
import com.example.reportaciudad.data.model.Reporte
import com.example.reportaciudad.repository.ReporteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ReportesUiState(
    val reportes: List<Reporte> = emptyList(),
    val cargando: Boolean = true,
    val filtro: FiltroReportes = FiltroReportes(),
    val paginas: Int = 1
) {
    val filtrados: List<Reporte> get() = reportes.filter(filtro::admite)

    val visibles: List<Reporte> get() = filtrados.primerasPaginas(paginas)

    val hayMas: Boolean get() = filtrados.size > paginas * REPORTES_POR_PAGINA

    fun coincidencias(filtro: FiltroReportes): Int = reportes.count(filtro::admite)
}

private data class Vista(val filtro: FiltroReportes = FiltroReportes(), val paginas: Int = 1)

class ReportesViewModel(private val repository: ReporteRepository) : ViewModel() {

    private val vista = MutableStateFlow(Vista())

    val estado: StateFlow<ReportesUiState> = combine(repository.reportes, vista) { reportes, vista ->
        ReportesUiState(
            reportes = reportes,
            cargando = false,
            filtro = vista.filtro,
            paginas = vista.paginas
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ReportesUiState())

    init {
        viewModelScope.launch { repository.reintentarPendientes() }
    }

    fun actualizarEstados() {
        viewModelScope.launch { repository.actualizarEstados() }
    }

    fun filtrar(filtro: FiltroReportes) {
        vista.value = Vista(filtro = filtro)
    }

    fun cargarMas() {
        if (estado.value.hayMas) vista.update { it.copy(paginas = it.paginas + 1) }
    }
}
