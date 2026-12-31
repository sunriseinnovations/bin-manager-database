package com.sunriseinnovations.binmanager.database

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SqlDelightDatabaseRepository(
    private val database: BinManagerDatabase,
) : DatabaseRepository {
    override suspend fun getUser(): DatabaseUser? = withContext(Dispatchers.Default) {
        database.binManagerDatabaseQueries.selectUser().executeAsOneOrNull()?.let { entity ->
            DatabaseUser(name = entity.name)
        }
    }

    override suspend fun setUser(user: DatabaseUser) = withContext(Dispatchers.Default) {
        database.binManagerDatabaseQueries.upsertUser(user.name)
        Unit
    }

    override suspend fun clearUser() = withContext(Dispatchers.Default) {
        database.binManagerDatabaseQueries.deleteUser()
        Unit
    }

    override suspend fun getCustomers(): List<DatabaseCustomer> = withContext(Dispatchers.Default) {
        database.binManagerDatabaseQueries.selectCustomers().executeAsList().map { entity ->
            DatabaseCustomer(name = entity.name)
        }
    }

    override suspend fun replaceCustomers(customers: List<DatabaseCustomer>) = withContext(Dispatchers.Default) {
        database.binManagerDatabaseQueries.transaction {
            database.binManagerDatabaseQueries.deleteCustomers()
            customers.forEach { customer ->
                database.binManagerDatabaseQueries.insertCustomer(customer.name)
            }
        }
        Unit
    }

    override suspend fun clear() = withContext(Dispatchers.Default) {
        database.binManagerDatabaseQueries.transaction {
            database.binManagerDatabaseQueries.deleteUser()
            database.binManagerDatabaseQueries.deleteCustomers()
        }
        Unit
    }
}

internal fun createDatabase(driverFactory: DatabaseDriverFactory): BinManagerDatabase {
    return BinManagerDatabase(driverFactory.createDriver())
}
