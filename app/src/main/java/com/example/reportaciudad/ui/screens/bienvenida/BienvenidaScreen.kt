package com.example.reportaciudad.ui.screens.bienvenida

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.example.reportaciudad.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.reportaciudad.ui.screens.componentes.iconoDeLinea
import com.example.reportaciudad.ui.theme.Neutro700

@Composable
fun BienvenidaScreen(
    haySesion: Boolean? = false,
    onInicio: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ReportaCiudad",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontSize = 40.sp,
                lineHeight = 40.sp,
                letterSpacing = (-0.025).em
            ),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(40.dp))

        Image(
            painter = painterResource(R.drawable.logo_reportaciudad),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(160.dp)
        )

        Spacer(Modifier.height(64.dp))

        Text(
            text = "Santa Cruz, mirada por todos",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 28.sp,
                lineHeight = 35.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = (-0.02).em
            ),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onInicio,
            enabled = haySesion != null,
            modifier = Modifier
                .defaultMinSize(minHeight = 56.dp)
                .alpha(if (haySesion == null) 0f else 1f),
            contentPadding = PaddingValues(horizontal = 32.dp)
        ) {
            Text(
                text = if (haySesion == true) "Ir al Inicio" else "Iniciar sesión",
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 17.sp)
            )
            Spacer(Modifier.width(12.dp))
            Icon(
                imageVector = FlechaDerecha,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(Modifier.height(32.dp))

        Text(
            text = "App independiente. No está afiliada al Gobierno Autónomo Municipal de Santa Cruz de la Sierra.",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 16.sp),
            color = Neutro700,
            textAlign = TextAlign.Center
        )
    }
}

private val FlechaDerecha = iconoDeLinea("FlechaDerecha", 2.75f, "M5 12h14", "M12 5l7 7-7 7")
