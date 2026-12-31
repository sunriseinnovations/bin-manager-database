package com.sunriseinnovations.binmanager.database.di

import com.sunriseinnovations.binmanager.database.DatabaseRepository
import com.sunriseinnovations.binmanager.database.SqlDelightDatabaseRepository
import com.sunriseinnovations.binmanager.database.createDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

internal expect fun databaseDriverModule(): Module

val databaseModule = module {
    includes(databaseDriverModule())
    single { createDatabase(get()) }
    single<DatabaseRepository> { SqlDelightDatabaseRepository(get()) }
}
