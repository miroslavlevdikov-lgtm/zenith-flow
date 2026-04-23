package com.zenithflow.app.ui.state

sealed class ZNFLDataUiState<out T> {

    object Initial : ZNFLDataUiState<Nothing>()
    object Empty : ZNFLDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : ZNFLDataUiState<T>()

    companion object {
        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): ZNFLDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}