package com.lihan.triply.feature.trips.presentation.di

import com.lihan.triply.feature.trips.presentation.list.TripListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val tripsPresentationModule = module {
    viewModelOf(::TripListViewModel)
}
