package com.zenithflow.app.ui.composable.screen.servicedetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import com.zenithflow.app.R
import com.zenithflow.app.data.model.ServiceModel

private val serviceImageUrls = mapOf(
    1 to "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800",
    2 to "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=800",
    3 to "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=800",
    4 to "https://images.unsplash.com/photo-1486312338219-ce68d2c6f44d?w=800",
    5 to "https://images.unsplash.com/photo-1563986768494-4dee2763ff3f?w=800",
    6 to "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
    7 to "https://images.unsplash.com/photo-1551434678-e076c223a692?w=800",
    8 to "https://images.unsplash.com/photo-1518770660439-4636190af475?w=800",
)

private fun serviceImageModel(service: ServiceModel): Any =
    serviceImageUrls[service.id] ?: service.imageRes
import com.zenithflow.app.ui.composable.shared.SPRBTContentWrapper
import com.zenithflow.app.ui.composable.shared.SPRBTEmptyView
import com.zenithflow.app.ui.state.ZNFLDataUiState
import com.zenithflow.app.ui.theme.ZenithEmerald
import com.zenithflow.app.ui.theme.ZenithNavy
import com.zenithflow.app.ui.viewmodel.ZNFLServiceDetailsViewModel

@Composable
fun ServiceDetailsScreen(
    serviceId: Int,
    modifier: Modifier = Modifier,
    viewModel: ZNFLServiceDetailsViewModel = koinViewModel(),
    onNavigateToCheckout: (serviceId: Int) -> Unit,
) {
    val serviceState by viewModel.serviceState.collectAsState()
    LaunchedEffect(Unit) { viewModel.observeServiceById(serviceId) }
    ServiceDetailsContent(
        serviceState = serviceState,
        modifier = modifier,
        onNavigateToCheckout = onNavigateToCheckout
    )
}

@Composable
private fun ServiceDetailsContent(
    serviceState: ZNFLDataUiState<ServiceModel>,
    modifier: Modifier = Modifier,
    onNavigateToCheckout: (Int) -> Unit
) {
    SPRBTContentWrapper(
        dataState = serviceState,
        dataPopulated = {
            val service = (serviceState as ZNFLDataUiState.Populated).data
            ServicesDetailsPopulated(service = service, onNavigateToCheckout = onNavigateToCheckout)
        },
        dataEmpty = {
            SPRBTEmptyView(
                primaryText = stringResource(R.string.service_details_state_empty_primary_text),
                modifier = Modifier.fillMaxSize()
            )
        },
    )
}

@Composable
private fun ServicesDetailsPopulated(
    service: ServiceModel,
    modifier: Modifier = Modifier,
    onNavigateToCheckout: (Int) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Box {
            AsyncImage(
                model = serviceImageModel(service),
                contentDescription = service.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 20.dp, bottom = 16.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(ZenithEmerald)
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Text(
                    service.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = ZenithNavy,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                service.name,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = ZenithNavy,
                    textAlign = TextAlign.Start
                )
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "From £${"%.0f".format(service.price)}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = ZenithEmerald,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
                Text(
                    "  ·  ${service.durationMinutes} min",
                    style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                service.description,
                style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
            )
            if (service.features.isNotEmpty()) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    "WHAT'S INCLUDED",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = ZenithNavy,
                        letterSpacing = 1.5.sp
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                service.features.forEach { feature ->
                    Row(
                        modifier = Modifier.padding(vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(ZenithEmerald.copy(alpha = 0.15f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.TaskAlt,
                                null,
                                tint = ZenithEmerald,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            feature,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(start = 12.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
            FilledTonalButton(
                onClick = { onNavigateToCheckout(service.id) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = ZenithNavy,
                    contentColor = ZenithEmerald
                ),
            ) {
                Icon(
                    Icons.Rounded.RocketLaunch,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.size(8.dp))
                Text(
                    stringResource(R.string.button_book_consultation_text).uppercase(),
                    style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.sp)
                )
            }
        }
    }
}
