package com.zenithflow.app.ui.composable.screen.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import com.zenithflow.app.R
import com.zenithflow.app.ui.theme.ZenithSurface
import com.zenithflow.app.ui.theme.ZenithEmerald
import com.zenithflow.app.ui.theme.ZenithNavy
import com.zenithflow.app.ui.theme.ZenithNavySurface
import com.zenithflow.app.ui.viewmodel.SPRBTSplashVM

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    viewModel: SPRBTSplashVM = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
) {
    val onboardedState by viewModel.onboardedState.collectAsStateWithLifecycle()
    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.8f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(1f, animationSpec = tween(800))
        scale.animateTo(1f, animationSpec = tween(800))
    }
    LaunchedEffect(onboardedState) {
        delay(1500)
        if (onboardedState) onNavigateToHomeScreen() else onNavigateToOnboarding()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(ZenithNavy, ZenithNavySurface))),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = R.drawable.app_icon_big,
                contentDescription = stringResource(R.string.app_name),
                modifier = Modifier
                    .size(120.dp)
                    .alpha(alpha.value)
                    .scale(scale.value),
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = ZenithSurface
                ),
                modifier = Modifier.alpha(alpha.value),
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Premium Technology Advisory",
                style = MaterialTheme.typography.bodyMedium.copy(color = ZenithEmerald),
                modifier = Modifier.alpha(alpha.value),
            )
        }
    }
}
