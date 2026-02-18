package com.erick.dragonz.di

import com.erick.dragonz.data.local.DragonBallApi
import com.erick.dragonz.ui.characterDetailScreen.CharacterDetailViewModel
import com.erick.dragonz.ui.characterScreen.CharactersViewModel
import com.erick.dragonz.ui.creditsScreen.CreditsViewModel
import com.erick.dragonz.ui.navigation.NavigationViewModel
import com.erick.dragonz.ui.versusScreen.VersusViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.serialization.json.Json
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    single {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
            encodeDefaults = true
            explicitNulls = false
        }
    }
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }
    single { CoroutineScope(SupervisorJob() + Dispatchers.Default) }

    single { DragonBallApi(get()) }

    viewModelOf(::NavigationViewModel)
    viewModelOf(::CharactersViewModel)
    viewModelOf(::CharacterDetailViewModel)
    viewModelOf(::VersusViewModel)
    viewModelOf(::CreditsViewModel)
}

fun initKoin(appDeclaration: (KoinApplication.() -> Unit)? = null) {
    startKoin {
        appDeclaration?.invoke(this)
        modules(sharedModule, platformModule)
    }
}