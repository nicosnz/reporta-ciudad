package com.example.reportaciudad.data.model

enum class TipoReporte(val nombre: String, val familia: Familia) {
    INCENDIO("Incendio", Familia.EMERGENCIA),
    HUMO("Humo", Familia.EMERGENCIA),
    BACHE("Bache", Familia.URBANO),
    ALUMBRADO("Alumbrado", Familia.URBANO),
    BASURA("Basura", Familia.AMBIENTAL),
    FUGA_DE_AGUA("Fuga de agua", Familia.AMBIENTAL);

    val esEmergencia: Boolean get() = familia == Familia.EMERGENCIA

    companion object {
        fun de(emergencia: TipoEmergencia?, problema: TipoProblema?): TipoReporte? =
            when (emergencia) {
                TipoEmergencia.INCENDIO -> INCENDIO
                TipoEmergencia.HUMO -> HUMO
                null -> when (problema) {
                    TipoProblema.BACHE -> BACHE
                    TipoProblema.ALUMBRADO -> ALUMBRADO
                    TipoProblema.BASURA -> BASURA
                    TipoProblema.FUGA_DE_AGUA -> FUGA_DE_AGUA
                    null -> null
                }
            }
    }
}
