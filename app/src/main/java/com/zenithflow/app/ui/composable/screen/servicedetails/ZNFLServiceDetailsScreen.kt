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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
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
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import com.zenithflow.app.R
import com.zenithflow.app.data.model.ServiceModel
import com.zenithflow.app.ui.composable.shared.SPRBTContentWrapper
import com.zenithflow.app.ui.composable.shared.SPRBTEmptyView
import com.zenithflow.app.ui.state.ZNFLDataUiState
import com.zenithflow.app.ui.theme.BackgroundWhite
import com.zenithflow.app.ui.theme.BlueAccent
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
        AsyncImage(
            model = service.imageRes,
            contentDescription = service.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
        )
        Column(modifier = Modifier.padding(20.dp)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(BlueAccent.copy(alpha = 0.12f))
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Text(
                    service.category,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = BlueAccent,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                service.name,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Text(
                    "From £${"%.0f".format(service.price)}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = BlueAccent,
                        fontWeight = FontWeight.Bold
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
                    "What's Included",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = BlueAccent
                    )
                )
                Spacer(modifier = Modifier.height(10.dp))
                service.features.forEach { feature ->
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            null,
                            tint = BlueAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            feature,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(start = 10.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
            Button(
                onClick = { onNavigateToCheckout(service.id) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BlueAccent,
                    contentColor = BackgroundWhite
                ),
            ) {
                Text(
                    stringResource(R.string.button_book_consultation_text),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}
