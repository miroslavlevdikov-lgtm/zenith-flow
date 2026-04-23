package com.zenithflow.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zenithflow.app.data.model.ServiceModel
import com.zenithflow.app.data.repository.ZNFLServiceRepository
import com.zenithflow.app.ui.state.ZNFLDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ZNFLServiceViewModel(
    private val serviceRepository: ZNFLServiceRepository
) : ViewModel() {
    private val _servicesState =
        MutableStateFlow<ZNFLDataUiState<List<ServiceModel>>>(ZNFLDataUiState.Initial)
    val servicesState: StateFlow<ZNFLDataUiState<List<ServiceModel>>>
        get() = _servicesState.asStateFlow()

    init {
        observeServices()
    }

    private fun observeServices() {
        viewModelScope.launch {
            serviceRepository.observeAll().collect { services ->
                _servicesState.update {
                    ZNFLDataUiState.from(services)
                }
            }
        }
    }
}