package com.zenithflow.app.ui.composable.screen.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.zenithflow.app.data.entity.ZNFLBookingEntity
import com.zenithflow.app.ui.theme.BlueAccent
import com.zenithflow.app.ui.theme.BackgroundWhite

@Composable
fun CheckoutDialog(booking: ZNFLBookingEntity, onConfirm: () -> Unit) {
    AlertDialog(
        onDismissRequest = onConfirm,
        title = {
            Text("Booking Confirmed!", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, color = BlueAccent),
                textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Booking #${booking.bookingNumber}", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Our consultant will contact you within 24 hours to confirm your session details and schedule the online conference or office visit.",
                    style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant), textAlign = TextAlign.Center)
            }
        },
        confirmButton = {
            Button(onClick = onConfirm, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(48.dp),
                shape = RoundedCornerShape(24.dp), colors = ButtonDefaults.buttonColors(containerColor = BlueAccent, contentColor = BackgroundWhite)) {
                Text("View My Bookings", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp),
    )
}
