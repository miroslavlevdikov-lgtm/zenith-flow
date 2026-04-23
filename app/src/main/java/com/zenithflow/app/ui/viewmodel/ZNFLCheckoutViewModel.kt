package com.zenithflow.app.ui.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zenithflow.app.data.entity.ZNFLBookingEntity
import com.zenithflow.app.data.repository.ZNFLBookingRepository
import com.zenithflow.app.ui.state.ZNFLDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class ZNFLCheckoutViewModel(
    private val bookingRepository: ZNFLBookingRepository,
) : ViewModel() {
    private val _bookingState = MutableStateFlow<ZNFLDataUiState<ZNFLBookingEntity>>(ZNFLDataUiState.Empty)
    val orderState: StateFlow<ZNFLDataUiState<ZNFLBookingEntity>>
        get() = _bookingState.asStateFlow()

    private val _emailInvalidState = MutableStateFlow(false)
    val emailInvalidState: StateFlow<Boolean>
        get() = _emailInvalidState.asStateFlow()

    var customerFirstName by mutableStateOf("")
        private set

    var customerLastName by mutableStateOf("")
        private set

    var customerEmail by mutableStateOf("")
        private set

    fun updateCustomerFirstName(input: String) {
        customerFirstName = input
    }

    fun updateCustomerLastName(input: String) {
        customerLastName = input
    }

    fun updateCustomerEmail(input: String) {
        customerEmail = input
        if (_emailInvalidState.value) {
            _emailInvalidState.value = false
        }
    }

    fun placeBooking(serviceId: Int) {
        viewModelScope.launch {
            if (isEmailValid()) {
                _emailInvalidState.update { false }
                val booking = ZNFLBookingEntity(
                    serviceId = serviceId,
                    bookingNumber = generateBookingsNumber(),
                    customerFirstName = customerFirstName,
                    customerLastName = customerLastName,
                    customerEmail = customerEmail,
                    timestamp = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES),
                )

                bookingRepository.save(booking)
                _bookingState.update { ZNFLDataUiState.Populated(data = booking) }
            } else {
                _emailInvalidState.update { true }
            }
        }
    }

    private fun isEmailValid(): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(customerEmail).matches()
    }

    private fun generateBookingsNumber(): String {
        val chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
        return (1..8)
            .map { chars.random() }
            .joinToString("")
    }
}