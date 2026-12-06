package com.lihan.triply.di

import com.lihan.triply.core.data.di.coreDataModule
import com.lihan.triply.feature.auth.data.di.authDataModule
import com.lihan.triply.feature.auth.presentation.di.authPresentationModule
import com.lihan.triply.feature.trips.data.di.tripsDataModule
import com.lihan.triply.feature.trips.presentation.di.tripsPresentationModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            coreDataModule,
            authDataModule,
            authPresentationModule,
            tripsDataModule,
            tripsPresentationModule,
        )
    }
}
