package com.lihan.triply.core.data.di

import com.lihan.triply.core.data.local.DataStoreTokenStorage
import com.lihan.triply.core.data.local.TokenStorage
import com.lihan.triply.core.data.network.HttpClientFactory
import com.lihan.triply.core.data.session.DefaultSessionRepository
import com.lihan.triply.core.domain.session.SessionRepository
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

expect val coreDataPlatformModule: Module

val coreDataModule = module {
    includes(coreDataPlatformModule)
    single { HttpClientFactory.create(get()) }
    singleOf(::DataStoreTokenStorage) { bind<TokenStorage>() }
    singleOf(::DefaultSessionRepository) { bind<SessionRepository>() }
}
