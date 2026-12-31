package com.sunriseinnovations.binmanager.database.di

import com.sunriseinnovations.binmanager.database.AndroidDatabaseDriverFactory
import com.sunriseinnovations.binmanager.database.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual fun databaseDriverModule(): Module = module {
    single<DatabaseDriverFactory> { AndroidDatabaseDriverFactory(androidContext()) }
}
