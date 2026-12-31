package com.sunriseinnovations.binmanager.database

import app.cash.sqldelight.db.SqlDriver

interface DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}

internal const val DATABASE_NAME = "binmanager.db"
