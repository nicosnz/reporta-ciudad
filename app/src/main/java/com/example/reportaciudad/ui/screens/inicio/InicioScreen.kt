package com.example.reportaciudad.ui.screens.inicio

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.layout.layout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.reportaciudad.data.model.EstadoEnvio
import com.example.reportaciudad.data.model.FiltroReportes
import com.example.reportaciudad.data.model.Reporte
import com.example.reportaciudad.ui.screens.componentes.BarraEstado
import com.example.reportaciudad.ui.screens.componentes.BotonFiltro
import com.example.reportaciudad.ui.screens.componentes.BotonSalir
import com.example.reportaciudad.ui.screens.componentes.CargarMasAlFinal
import com.example.reportaciudad.ui.screens.componentes.ChipsFiltro
import com.example.reportaciudad.ui.screens.componentes.HojaFiltro
import com.example.reportaciudad.ui.screens.componentes.IconoCamara
import com.example.reportaciudad.ui.screens.componentes.IconoChevron
import com.example.reportaciudad.ui.screens.componentes.PieDePaginacion
import com.example.reportaciudad.ui.screens.componentes.colores
import com.example.reportaciudad.ui.theme.Neutro200
import com.example.reportaciudad.ui.theme.Neutro300
import com.example.reportaciudad.ui.theme.Neutro700
import com.example.reportaciudad.ui.theme.Superficie
import com.example.reportaciudad.ui.theme.UrbanoOscuro
import com.example.reportaciudad.viewmodel.ReportesUiState
import kotlinx.coroutines.launch

@Composable
fun InicioScreen(
    estado: ReportesUiState,
    onFiltrar: (FiltroReportes) -> Unit = {},
    onCargarMas: () -> Unit = {},
    onAbrirReporte: (Long) -> Unit = {},
    onReportar: () -> Unit = {},
    onCerrarSesion: () -> Unit = {}
) {
    val lista = rememberLazyListState()
    val alcance = rememberCoroutineScope()
    var mostrarFiltro by rememberSaveable { mutableStateOf(false) }
    val filtrar: (FiltroReportes) -> Unit = { filtro ->
        onFiltrar(filtro)
        alcance.launch { lista.scrollToItem(0) }
    }

    CargarMasAlFinal(lista = lista, hayMas = estado.hayMas, onCargarMas = onCargarMas)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            state = lista,
            modifier = Modifier
                .weight(1f)
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp, end = 4.dp, bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Mis reportes",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = 32.sp,
                            lineHeight = 36.sp,
                            letterSpacing = (-0.025).em
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (estado.reportes.isNotEmpty()) {
                            BotonFiltro(cantidad = estado.filtro.cantidad, onClick = { mostrarFiltro = true })
                        }
                        BotonSalir(onClick = onCerrarSesion)
                    }
                }
            }
            if (estado.filtro.activo) {
                item { ChipsFiltro(filtro = estado.filtro, onCambiar = filtrar) }
            }
            if (estado.visibles.isEmpty() && !estado.cargando) {
                item {
                    Text(
                        text = if (estado.reportes.isNotEmpty()) "Ninguno de tus reportes coincide con los filtros."
                        else "Todavía no hiciste ningún reporte.\nToca Reportar para enviar el primero.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Neutro700,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 48.dp)
                    )
                }
            }
            else{
                items(estado.visibles, key = { it.id }) { reporte ->
                    FilaReporte(reporte = reporte, onClick = { onAbrirReporte(reporte.id) })
                }
                if (estado.hayMas) {
                    item { PieDePaginacion(mostrados = estado.visibles.size, total = estado.filtrados.size) }
                }
            }

        }

        BarraInferior(onReportar = onReportar)
    }

    if (mostrarFiltro) {
        HojaFiltro(
            filtroAplicado = estado.filtro,
            conEstados = true,
            coincidencias = estado::coincidencias,
            onAplicar = filtrar,
            onCerrar = { mostrarFiltro = false }
        )
    }
}

@Composable
private fun FilaReporte(reporte: Reporte, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        color = Superficie,
        contentColor = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(start = 8.dp, top = 8.dp, end = 14.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MiniaturaReporte(
                colorAro = reporte.familia.colores.lleno
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = reporte.titulo,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = buildString {
                        append("${reporte.categoria} · ${reporte.antiguedad}")
                        if (reporte.estadoEnvio != EstadoEnvio.ENVIADO) append(" · sin enviar")
                    },
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 18.sp),
                    color = Neutro700
                )
                if (reporte.enviado) {
                    BarraEstado(estado = reporte.estado, modifier = Modifier.padding(top = 2.dp))
                }
            }
            Icon(
                imageVector = IconoChevron,
                contentDescription = null,
                tint = Neutro700,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun MiniaturaReporte(colorAro: Color) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .drawBehind {
                val paso = 12.dp.toPx() / Math.sqrt(2.0).toFloat()
                val rayas = Brush.linearGradient(
                    0f to Neutro200, 0.5f to Neutro200, 0.5f to Neutro300, 1f to Neutro300,
                    start = Offset.Zero,
                    end = Offset(paso, paso),
                    tileMode = TileMode.Repeated
                )
                drawCircle(rayas)
            }
            .border(3.dp, colorAro, CircleShape)
    )
}

@Composable
private fun BarraInferior(onReportar: () -> Unit) {
    val colorDivisor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.16f)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .drawBehind {
                drawLine(colorDivisor, Offset(0f, 0f), Offset(size.width, 0f), strokeWidth = 1.dp.toPx())
            }
            .navigationBarsPadding()
            .padding(start = 10.dp, top = 12.dp, end = 10.dp, bottom = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            onClick = onReportar,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shadowElevation = 12.dp,
            modifier = Modifier
                .sobresalir(34.dp)
                .size(62.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = IconoCamara,
                    contentDescription = "Reportar",
                    modifier = Modifier.size(26.dp)
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Reportar",
            style = MaterialTheme.typography.labelMedium,
            color = UrbanoOscuro
        )
    }
}

private fun Modifier.sobresalir(alto: Dp) = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val desplazamiento = alto.roundToPx()
    layout(placeable.width, placeable.height - desplazamiento) {
        placeable.place(0, -desplazamiento)
    }
}
