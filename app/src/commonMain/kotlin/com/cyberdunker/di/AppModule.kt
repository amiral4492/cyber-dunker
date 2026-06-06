package com.cyberdunker.di

import com.cyberdunker.data.local.DataStoreManager
import com.cyberdunker.data.repository.GameRepository
import com.cyberdunker.domain.usecases.*
import com.cyberdunker.viewmodel.GameViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val commonModule = module {
    single { DataStoreManager(get()) }
    single { GameRepository(get()) }
    factory { PerformDunkUseCase() }
    factory { PurchaseUpgradeUseCase() }
    factory { AutoHackerUseCase() }
    factory { PrestigeUseCase() }
    viewModel { GameViewModel(get(), get(), get(), get(), get()) }
}
