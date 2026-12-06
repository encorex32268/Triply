package com.lihan.triply.feature.auth.data.di

import com.lihan.triply.feature.auth.data.remote.AuthRemoteDataSource
import com.lihan.triply.feature.auth.data.remote.KtorAuthRemoteDataSource
import com.lihan.triply.feature.auth.data.repository.DefaultAuthRepository
import com.lihan.triply.feature.auth.domain.repository.AuthRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val authDataModule = module {
    singleOf(::KtorAuthRemoteDataSource) { bind<AuthRemoteDataSource>() }
    singleOf(::DefaultAuthRepository) { bind<AuthRepository>() }
}
