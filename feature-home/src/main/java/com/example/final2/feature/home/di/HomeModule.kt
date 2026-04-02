package com.example.final2.feature.home.di

import com.example.final2.feature.home.commonMain.HomeScreenModel
import org.koin.dsl.module

val homeModule = module {
    factory { HomeScreenModel(get()) }
}
