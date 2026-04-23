package com.zenithflow.app.data.repository

import com.zenithflow.app.data.datastore.SPRBTOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class SPRBTOnboardingRepo(
    private val sprbtOnboardingStoreManager: SPRBTOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return sprbtOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            sprbtOnboardingStoreManager.setOnboardedState(state)
        }
    }
}