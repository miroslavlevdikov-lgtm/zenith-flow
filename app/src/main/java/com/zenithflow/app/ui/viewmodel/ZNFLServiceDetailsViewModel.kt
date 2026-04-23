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

class ZNFLServiceDetailsViewModel(
    private val serviceRepository: ZNFLServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<ZNFLDataUiState<ServiceModel>>(ZNFLDataUiState.Initial)
    val serviceState: StateFlow<ZNFLDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun observeServiceById(id: Int){
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    ZNFLDataUiState.from(service)
                }
            }
        }
    }
}