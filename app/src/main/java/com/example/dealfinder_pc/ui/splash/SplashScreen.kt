package com.example.dealfinder_pc.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.dealfinder_pc.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

/**
 * Pantalla de carga con el logotipo. Aparece con un pequeño fundido, se mantiene [duracionMs]
 * y desaparece; al terminar llama a [onFinished] para que la aplicación abra la pantalla siguiente.
 */
@Composable
fun SplashScreen(onFinished: () -> Unit, duracionMs: Long = 1800L) {
    val alfa = remember { Animatable(0f) }
    val escala = remember { Animatable(0.92f) }
    val alTerminar by rememberUpdatedState(onFinished)

    LaunchedEffect(Unit) {
        launch { escala.animateTo(1f, tween(450)) }
        alfa.animateTo(1f, tween(450))
        delay(duracionMs.milliseconds)
        alfa.animateTo(0f, tween(250))
        alTerminar()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.logotipo_dealfinder),
            contentDescription = stringResource(R.string.app_name),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .scale(escala.value)
                .alpha(alfa.value)
        )
    }
}
