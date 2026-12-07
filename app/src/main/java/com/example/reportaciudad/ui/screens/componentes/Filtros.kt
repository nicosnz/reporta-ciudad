package com.example.reportaciudad.ui.screens.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.reportaciudad.data.model.EstadoFiltro
import com.example.reportaciudad.data.model.FiltroReportes
import com.example.reportaciudad.data.model.TipoEmergencia
import com.example.reportaciudad.data.model.TipoProblema
import com.example.reportaciudad.data.model.TipoReporte
import com.example.reportaciudad.ui.screens.reportar.emergencia.icono
import com.example.reportaciudad.ui.screens.reportar.problema.icono
import com.example.reportaciudad.ui.theme.Emergencia
import com.example.reportaciudad.ui.theme.Fondo
import com.example.reportaciudad.ui.theme.Neutro700
import com.example.reportaciudad.ui.theme.Neutro900
import com.example.reportaciudad.ui.theme.Superficie
import com.example.reportaciudad.ui.theme.Texto
import com.example.reportaciudad.ui.theme.Urbano
import com.example.reportaciudad.ui.theme.UrbanoDeshabilitado
import com.example.reportaciudad.ui.theme.UrbanoOscuro
import kotlinx.coroutines.launch

@Composable
fun BotonFiltro(cantidad: Int, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = Superficie,
            contentColor = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .size(44.dp)
                .semantics {
                    contentDescription = when (cantidad) {
                        0 -> "Filtrar reportes"
                        1 -> "Filtrar reportes, 1 filtro activo"
                        else -> "Filtrar reportes, $cantidad filtros activos"
                    }
                }
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(imageVector = IconoFiltro, contentDescription = null, modifier = Modifier.size(20.dp))
            }
        }
        if (cantidad > 0) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 4.dp, y = (-4).dp)
                    .background(Fondo, RoundedCornerShape(50))
                    .padding(2.dp)
                    .widthIn(min = 16.dp)
                    .heightIn(min = 16.dp)
                    .background(UrbanoOscuro, RoundedCornerShape(50))
                    .padding(horizontal = 4.dp)
                    .clearAndSetSemantics {}
            ) {
                Text(
                    text = cantidad.toString(),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, lineHeight = 16.sp),
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun ChipsFiltro(
    filtro: FiltroReportes,
    onCambiar: (FiltroReportes) -> Unit,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 4.dp, end = 4.dp, bottom = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        filtro.estados.sortedBy { it.ordinal }.forEach { estado ->
            ChipQuitar(
                texto = estado.nombre,
                fondo = Superficie,
                contenido = estado.color,
                onClick = { onCambiar(filtro.alternar(estado)) }
            )
        }
        filtro.tipos.sortedBy { it.ordinal }.forEach { tipo ->
            val colores = tipo.familia.colores
            ChipQuitar(
                texto = tipo.nombre,
                fondo = colores.suave,
                contenido = colores.texto,
                onClick = { onCambiar(filtro.alternar(tipo)) }
            )
        }
    }
}

@Composable
private fun ChipQuitar(texto: String, fondo: Color, contenido: Color, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = fondo,
        contentColor = contenido,
        modifier = Modifier.semantics { contentDescription = "Quitar filtro $texto" }
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 36.dp)
                .padding(start = 14.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = texto,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                modifier = Modifier.clearAndSetSemantics {}
            )
            Icon(imageVector = IconoQuitar, contentDescription = null, modifier = Modifier.size(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HojaFiltro(
    filtroAplicado: FiltroReportes,
    conEstados: Boolean,
    coincidencias: (FiltroReportes) -> Int,
    onAplicar: (FiltroReportes) -> Unit,
    onCerrar: () -> Unit
) {
    val estadoHoja = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val alcance = rememberCoroutineScope()
    var borrador by remember { mutableStateOf(filtroAplicado) }
    val total = coincidencias(borrador)

    ModalBottomSheet(
        onDismissRequest = onCerrar,
        sheetState = estadoHoja,
        shape = RoundedCornerShape(36.dp),
        containerColor = Fondo,
        contentColor = Texto,
        dragHandle = null,
        contentWindowInsets = { WindowInsets(0) },
        modifier = Modifier
            .navigationBarsPadding()
            .padding(start = 12.dp, end = 12.dp, bottom = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(start = 18.dp, top = 26.dp, end = 18.dp, bottom = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = if (conEstados) "Filtrar reportes" else "Filtrar por tipo",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontSize = 24.sp,
                        lineHeight = 30.sp,
                        letterSpacing = (-0.02).em
                    ),
                    modifier = Modifier.semantics { heading() }
                )
                Text(
                    text = "Puedes elegir varios.",
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 20.sp),
                    color = Neutro700
                )
            }

            if (conEstados) {
                TituloSeccion("ESTADO", Neutro700)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    EstadoFiltro.entries.forEach { estado ->
                        ChipEstado(
                            estado = estado,
                            marcado = estado in borrador.estados,
                            onAlternar = { borrador = borrador.alternar(estado) }
                        )
                    }
                }
            }

            TituloSeccion("EMERGENCIAS", Emergencia)
            GrillaTipos(
                tipos = TipoReporte.entries.filter { it.esEmergencia },
                filtro = borrador,
                onAlternar = { borrador = borrador.alternar(it) }
            )

            TituloSeccion("RUTINA", Neutro700)
            GrillaTipos(
                tipos = TipoReporte.entries.filterNot { it.esEmergencia },
                filtro = borrador,
                onAlternar = { borrador = borrador.alternar(it) }
            )

            Column(
                modifier = Modifier.padding(top = 6.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Button(
                    onClick = {
                        onAplicar(borrador)
                        alcance.launch { estadoHoja.hide() }.invokeOnCompletion {
                            if (!estadoHoja.isVisible) onCerrar()
                        }
                    },
                    enabled = !borrador.activo || total > 0,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Urbano,
                        contentColor = Color.White,
                        disabledContainerColor = UrbanoDeshabilitado,
                        disabledContentColor = Color.White.copy(alpha = 0.85f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp)
                ) {
                    Text(
                        text = when {
                            !borrador.activo -> "Ver todos los reportes"
                            total == 0 -> "Ningún reporte coincide"
                            total == 1 -> "Ver 1 reporte"
                            else -> "Ver $total reportes"
                        },
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 17.sp)
                    )
                }
                TextButton(
                    onClick = { borrador = FiltroReportes() },
                    enabled = borrador.activo,
                    colors = ButtonDefaults.textButtonColors(contentColor = Neutro700),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                ) {
                    Text(
                        text = "Limpiar filtros",
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TituloSeccion(texto: String, color: Color) {
    Text(
        text = texto,
        style = MaterialTheme.typography.labelMedium.copy(
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.06.em
        ),
        color = color,
        modifier = Modifier
            .padding(start = 4.dp, top = 4.dp, end = 4.dp)
            .semantics { heading() }
    )
}

@Composable
private fun ChipEstado(estado: EstadoFiltro, marcado: Boolean, onAlternar: () -> Unit) {
    Surface(
        checked = marcado,
        onCheckedChange = { onAlternar() },
        shape = CircleShape,
        color = if (marcado) estado.color else Superficie,
        contentColor = if (marcado) Color.White else estado.color,
        modifier = Modifier.semantics { role = Role.Checkbox }
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 40.dp)
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (marcado) {
                Icon(imageVector = IconoCheck, contentDescription = null, modifier = Modifier.size(14.dp))
            }
            Text(
                text = estado.nombre,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp)
            )
        }
    }
}

@Composable
private fun GrillaTipos(
    tipos: List<TipoReporte>,
    filtro: FiltroReportes,
    onAlternar: (TipoReporte) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        tipos.chunked(2).forEach { fila ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                fila.forEach { tipo ->
                    TarjetaTipo(
                        tipo = tipo,
                        marcado = tipo in filtro.tipos,
                        onAlternar = { onAlternar(tipo) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (fila.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun TarjetaTipo(
    tipo: TipoReporte,
    marcado: Boolean,
    onAlternar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colores = tipo.familia.colores
    Surface(
        checked = marcado,
        onCheckedChange = { onAlternar() },
        shape = RoundedCornerShape(20.dp),
        color = if (marcado) colores.lleno else Superficie,
        contentColor = if (marcado) Color.White else colores.texto,
        modifier = modifier.semantics { role = Role.Checkbox }
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 60.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .background(if (marcado) Color.White.copy(alpha = 0.2f) else colores.suave, CircleShape)
            ) {
                Icon(imageVector = tipo.icono, contentDescription = null, modifier = Modifier.size(20.dp))
            }
            Text(
                text = tipo.nombre,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp, lineHeight = 20.sp),
                modifier = Modifier.weight(1f)
            )
            if (marcado) {
                Icon(imageVector = IconoCheck, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}

private val EstadoFiltro.color: Color
    get() = estado?.color ?: Neutro900

private val TipoReporte.icono: ImageVector
    get() = when (this) {
        TipoReporte.INCENDIO -> TipoEmergencia.INCENDIO.icono
        TipoReporte.HUMO -> TipoEmergencia.HUMO.icono
        TipoReporte.BACHE -> TipoProblema.BACHE.icono
        TipoReporte.ALUMBRADO -> TipoProblema.ALUMBRADO.icono
        TipoReporte.BASURA -> TipoProblema.BASURA.icono
        TipoReporte.FUGA_DE_AGUA -> TipoProblema.FUGA_DE_AGUA.icono
    }

private val IconoFiltro = iconoDeLinea("Filtro", 2.25f, "M3 5h18l-7 8v6l-4 2v-8z")

private val IconoQuitar = iconoDeLinea("Quitar", 3f, "M18 6L6 18", "M6 6l12 12")
