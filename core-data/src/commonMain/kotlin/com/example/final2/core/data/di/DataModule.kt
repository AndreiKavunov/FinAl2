package com.example.final2.core.data.di

import org.koin.dsl.module
import com.example.final2.core.data.repository.FaceRepository
import com.example.final2.core.data.repository.FaceRepositoryImpl

val dataModule = module {
    single<FaceRepository> { FaceRepositoryImpl() }
}