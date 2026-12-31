package com.sunriseinnovations.binmanager.database.di

import com.sunriseinnovations.binmanager.database.DatabaseDriverFactory
import com.sunriseinnovations.binmanager.database.IosDatabaseDriverFactory
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual fun databaseDriverModule(): Module = module {
    single<DatabaseDriverFactory> { IosDatabaseDriverFactory() }
}
