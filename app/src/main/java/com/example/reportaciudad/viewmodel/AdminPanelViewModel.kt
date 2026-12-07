package com.example.reportaciudad.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reportaciudad.data.model.Bandeja
import com.example.reportaciudad.data.model.FiltroReportes
import com.example.reportaciudad.data.model.ReporteServidor
import com.example.reportaciudad.repository.AdminRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AdminPanelUiState(
    val bandeja: Bandeja = Bandeja.PENDIENTES,
    val reportes: List<ReporteServidor> = emptyList(),
    val cargando: Boolean = true,
    val error: Boolean = false,
    val filtro: FiltroReportes = FiltroReportes(),
    val paginas: Int = 1
) {
    private val deLaBandeja: List<ReporteServidor> get() = reportes.filter { it.estado.bandeja == bandeja }

    val filtrados: List<ReporteServidor> get() = deLaBandeja.filter(filtro::admite)

    val visibles: List<ReporteServidor> get() = filtrados.primerasPaginas(paginas)

    val hayMas: Boolean get() = filtrados.size > paginas * REPORTES_POR_PAGINA

    fun cantidad(bandeja: Bandeja): Int = reportes.count { it.estado.bandeja == bandeja }

    fun coincidencias(filtro: FiltroReportes): Int = deLaBandeja.count(filtro::admite)
}

class AdminPanelViewModel(private val repository: AdminRepository) : ViewModel() {

    private val _estado = MutableStateFlow(AdminPanelUiState())
    val estado: StateFlow<AdminPanelUiState> = _estado.asStateFlow()

    private var carga: Job? = null

    fun elegirBandeja(bandeja: Bandeja) {
        _estado.update { it.copy(bandeja = bandeja, paginas = 1) }
    }

    fun filtrar(filtro: FiltroReportes) {
        _estado.update { it.copy(filtro = filtro, paginas = 1) }
    }

    fun cargarMas() {
        _estado.update { if (it.hayMas) it.copy(paginas = it.paginas + 1) else it }
    }

    fun cargar() {
        carga?.cancel()
        carga = viewModelScope.launch {
            _estado.update { it.copy(cargando = true, error = false) }
            repository.reportes().fold(
                onSuccess = { lista -> _estado.update { it.copy(reportes = lista, cargando = false) } },
                onFailure = { _estado.update { it.copy(cargando = false, error = true) } }
            )
        }
    }
}
