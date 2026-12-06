package com.lihan.triply.feature.auth.presentation.di

import com.lihan.triply.feature.auth.domain.validation.EmailValidator
import com.lihan.triply.feature.auth.domain.validation.PasswordValidator
import com.lihan.triply.feature.auth.presentation.login.LoginViewModel
import com.lihan.triply.feature.auth.presentation.register.RegisterViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authPresentationModule = module {
    factoryOf(::EmailValidator)
    factoryOf(::PasswordValidator)
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
}
