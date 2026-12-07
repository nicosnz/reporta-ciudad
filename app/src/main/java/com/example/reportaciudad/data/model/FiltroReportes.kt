package com.example.reportaciudad.data.model

enum class EstadoFiltro(val estado: EstadoReporte?) {
    SIN_ENVIAR(null),
    RECIBIDO(EstadoReporte.RECIBIDO),
    EN_REVISION(EstadoReporte.EN_REVISION),
    ASIGNADO(EstadoReporte.ASIGNADO),
    RESUELTO(EstadoReporte.RESUELTO),
    RECHAZADO(EstadoReporte.RECHAZADO),
    CANCELADO(EstadoReporte.CANCELADO);

    val nombre: String get() = estado?.nombre ?: "Sin enviar"

    companion object {
        fun de(reporte: Reporte): EstadoFiltro =
            if (!reporte.enviado) SIN_ENVIAR
            else entries.first { it.estado == reporte.estado }
    }
}

data class FiltroReportes(
    val tipos: Set<TipoReporte> = emptySet(),
    val estados: Set<EstadoFiltro> = emptySet()
) {
    val activo: Boolean get() = tipos.isNotEmpty() || estados.isNotEmpty()

    val cantidad: Int get() = tipos.size + estados.size

    fun alternar(tipo: TipoReporte): FiltroReportes =
        copy(tipos = if (tipo in tipos) tipos - tipo else tipos + tipo)

    fun alternar(estado: EstadoFiltro): FiltroReportes =
        copy(estados = if (estado in estados) estados - estado else estados + estado)

    fun admite(reporte: Reporte): Boolean =
        admiteTipo(reporte.tipo) && (estados.isEmpty() || EstadoFiltro.de(reporte) in estados)

    fun admite(reporte: ReporteServidor): Boolean = admiteTipo(reporte.tipo)

    private fun admiteTipo(tipo: TipoReporte?): Boolean = tipos.isEmpty() || tipo in tipos
}
