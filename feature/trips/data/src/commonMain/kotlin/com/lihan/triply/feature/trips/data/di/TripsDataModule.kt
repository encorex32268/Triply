package com.lihan.triply.feature.trips.data.di

import com.lihan.triply.feature.trips.data.repository.MockTripsRepository
import com.lihan.triply.feature.trips.domain.repository.TripsRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val tripsDataModule = module {
    singleOf(::MockTripsRepository) { bind<TripsRepository>() }
}
