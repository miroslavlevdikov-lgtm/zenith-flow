package com.zenithflow.app.ui.composable.screen.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import com.zenithflow.app.R
import com.zenithflow.app.data.entity.ZNFLBookingEntity
import com.zenithflow.app.ui.state.ZNFLDataUiState
import com.zenithflow.app.ui.theme.ZenithEmerald
import com.zenithflow.app.ui.theme.ZenithNavy
import com.zenithflow.app.ui.viewmodel.ZNFLCheckoutViewModel

@Composable
fun CheckoutScreen(
    serviceId: Int,
    modifier: Modifier = Modifier,
    viewModel: ZNFLCheckoutViewModel = koinViewModel(),
    onNavigateToBookingsScreen: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    val bookingState by viewModel.orderState.collectAsStateWithLifecycle()
    val emailInvalidState by viewModel.emailInvalidState.collectAsStateWithLifecycle()
    val isButtonEnabled by remember { derivedStateOf { viewModel.customerFirstName.isNotEmpty() && viewModel.customerLastName.isNotEmpty() && viewModel.customerEmail.isNotEmpty() } }

    if (bookingState is ZNFLDataUiState.Populated) {
        CheckoutDialog(booking = (bookingState as ZNFLDataUiState.Populated<ZNFLBookingEntity>).data, onConfirm = onNavigateToBookingsScreen)
    }
    CheckoutContent(
        customerFirstName = viewModel.customerFirstName, customerLastName = viewModel.customerLastName,
        customerEmail = viewModel.customerEmail, isEmailInvalid = emailInvalidState, modifier = modifier,
        focusManager = focusManager, isButtonEnabled = isButtonEnabled,
        onFirstNameChanged = viewModel::updateCustomerFirstName, onLastNameChanged = viewModel::updateCustomerLastName,
        onEmailChanged = viewModel::updateCustomerEmail, onPlaceBookingButtonClick = { viewModel.placeBooking(serviceId) },
    )
}

@Composable
private fun CheckoutContent(
    customerFirstName: String, customerLastName: String, customerEmail: String, isEmailInvalid: Boolean,
    modifier: Modifier = Modifier, focusManager: FocusManager, isButtonEnabled: Boolean,
    onFirstNameChanged: (String) -> Unit, onLastNameChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit, onPlaceBookingButtonClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            "Reserve Your Session",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = ZenithNavy
            )
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            "Complete the form below and our expert will confirm your session within 24 hours.",
            style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
        )
        Spacer(modifier = Modifier.height(28.dp))
        CheckoutTextField(
            input = customerFirstName, onInputChange = onFirstNameChanged,
            labelText = stringResource(R.string.checkout_text_field_first_name),
            modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )
        Spacer(modifier = Modifier.height(14.dp))
        CheckoutTextField(
            input = customerLastName, onInputChange = onLastNameChanged,
            labelText = stringResource(R.string.checkout_text_field_last_name),
            modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )
        Spacer(modifier = Modifier.height(14.dp))
        CheckoutTextField(
            input = customerEmail, onInputChange = onEmailChanged,
            labelText = stringResource(R.string.checkout_text_field_email),
            modifier = Modifier.fillMaxWidth(), isError = isEmailInvalid,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() })
        )
        if (isEmailInvalid) {
            Text(
                "Please enter a valid email address",
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.error),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
        FilledTonalButton(
            onClick = onPlaceBookingButtonClick,
            enabled = isButtonEnabled,
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = ZenithNavy,
                contentColor = ZenithEmerald,
                disabledContainerColor = MaterialTheme.colorScheme.outline,
                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        ) {
            Icon(Icons.Rounded.Send, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                stringResource(R.string.button_confirm_booking_text).uppercase(),
                style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 1.sp)
            )
        }
    }
}

@Composable
fun CheckoutTextField(
    input: String, onInputChange: (String) -> Unit, labelText: String, modifier: Modifier = Modifier,
    enabled: Boolean = true, isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    OutlinedTextField(
        value = input, onValueChange = onInputChange, modifier = modifier, enabled = enabled,
        label = { Text(text = labelText, style = MaterialTheme.typography.titleSmall) },
        isError = isError, keyboardOptions = keyboardOptions, keyboardActions = keyboardActions, singleLine = true,
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedBorderColor = ZenithEmerald,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedLabelColor = ZenithEmerald,
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = ZenithEmerald,
        )
    )
}
