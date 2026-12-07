package com.example.reportaciudad.ui.screens.componentes

import androidx.compose.ui.graphics.Color
import com.example.reportaciudad.data.model.Familia
import com.example.reportaciudad.ui.theme.AmbientalEtiqueta
import com.example.reportaciudad.ui.theme.AmbientalEtiquetaTexto
import com.example.reportaciudad.ui.theme.AmbientalOscuro
import com.example.reportaciudad.ui.theme.Emergencia
import com.example.reportaciudad.ui.theme.EmergenciaClaro
import com.example.reportaciudad.ui.theme.UrbanoEtiqueta
import com.example.reportaciudad.ui.theme.UrbanoEtiquetaTexto
import com.example.reportaciudad.ui.theme.UrbanoOscuro

internal data class ColoresFamilia(val lleno: Color, val suave: Color, val texto: Color)

internal val Familia.colores: ColoresFamilia
    get() = when (this) {
        Familia.URBANO -> ColoresFamilia(UrbanoOscuro, UrbanoEtiqueta, UrbanoEtiquetaTexto)
        Familia.AMBIENTAL -> ColoresFamilia(AmbientalOscuro, AmbientalEtiqueta, AmbientalEtiquetaTexto)
        Familia.EMERGENCIA -> ColoresFamilia(Emergencia, EmergenciaClaro, Emergencia)
    }
