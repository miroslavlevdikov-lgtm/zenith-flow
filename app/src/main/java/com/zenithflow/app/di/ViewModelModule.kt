package com.zenithflow.app.di

import com.zenithflow.app.ui.viewmodel.ZNFLBookingViewModel
import com.zenithflow.app.ui.viewmodel.ZNFLCheckoutViewModel
import com.zenithflow.app.ui.viewmodel.SPRBTOnboardingVM
import com.zenithflow.app.ui.viewmodel.ZNFLServiceDetailsViewModel
import com.zenithflow.app.ui.viewmodel.ZNFLServiceViewModel
import com.zenithflow.app.ui.viewmodel.SPRBTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        SPRBTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        SPRBTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ZNFLServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ZNFLServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ZNFLBookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        ZNFLCheckoutViewModel(
            bookingRepository = get(),
        )
    }
}