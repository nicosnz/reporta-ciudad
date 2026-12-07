package com.example.reportaciudad.ui.screens.componentes

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reportaciudad.ui.theme.Neutro700
import kotlinx.coroutines.flow.filter

private const val MARGEN_PARA_CARGAR = 3

@Composable
fun CargarMasAlFinal(lista: LazyListState, hayMas: Boolean, onCargarMas: () -> Unit) {
    val hayMasActual by rememberUpdatedState(hayMas)
    val cargarMas by rememberUpdatedState(onCargarMas)

    LaunchedEffect(lista) {
        snapshotFlow {
            val info = lista.layoutInfo
            val ultimoVisible = info.visibleItemsInfo.lastOrNull()?.index ?: -1
            val cerca = ultimoVisible >= info.totalItemsCount - 1 - MARGEN_PARA_CARGAR
            if (hayMasActual && cerca) info.totalItemsCount else -1
        }
            .filter { it >= 0 }
            .collect { cargarMas() }
    }
}

@Composable
fun PieDePaginacion(mostrados: Int, total: Int, modifier: Modifier = Modifier) {
    Text(
        text = "Mostrando $mostrados de $total reportes",
        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 16.sp),
        color = Neutro700,
        textAlign = TextAlign.Center,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    )
}
