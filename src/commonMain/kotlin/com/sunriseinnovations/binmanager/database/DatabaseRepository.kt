package com.sunriseinnovations.binmanager.database

data class DatabaseUser(
    val name: String,
)

data class DatabaseCustomer(
    val name: String,
)

interface DatabaseRepository {
    suspend fun getUser(): DatabaseUser?

    suspend fun setUser(user: DatabaseUser)

    suspend fun clearUser()

    suspend fun getCustomers(): List<DatabaseCustomer>

    suspend fun replaceCustomers(customers: List<DatabaseCustomer>)

    suspend fun clear()
}
