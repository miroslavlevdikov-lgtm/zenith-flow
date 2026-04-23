package com.zenithflow.app.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.zenithflow.app.ui.state.ZNFLDataUiState

@Composable
fun <T> SPRBTContentWrapper(
    modifier: Modifier = Modifier,
    dataState: ZNFLDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is ZNFLDataUiState.Populated -> {
                dataPopulated()
            }

            ZNFLDataUiState.Empty -> {
                dataEmpty()
            }

            ZNFLDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}