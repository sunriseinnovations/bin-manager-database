package com.sunriseinnovations.binmanager.database

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SqlDelightDatabaseRepositoryTest {
    private lateinit var driver: JdbcSqliteDriver
    private lateinit var repository: SqlDelightDatabaseRepository

    @BeforeTest
    fun setUp() {
        driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        BinManagerDatabase.Schema.create(driver)
        repository = SqlDelightDatabaseRepository(BinManagerDatabase(driver))
    }

    @AfterTest
    fun tearDown() {
        driver.close()
    }

    @Test
    fun setUserPersistsAndClearUserRemovesIt() = runTest {
        repository.setUser(DatabaseUser(name = "driver"))

        assertEquals(DatabaseUser(name = "driver"), repository.getUser())

        repository.clearUser()

        assertNull(repository.getUser())
    }

    @Test
    fun replaceCustomersStoresTheLatestList() = runTest {
        repository.replaceCustomers(
            listOf(
                DatabaseCustomer(name = "first"),
                DatabaseCustomer(name = "second"),
            ),
        )
        repository.replaceCustomers(
            listOf(
                DatabaseCustomer(name = "third"),
            ),
        )

        assertEquals(
            listOf(DatabaseCustomer(name = "third")),
            repository.getCustomers(),
        )
    }

    @Test
    fun clearRemovesUserAndCustomers() = runTest {
        repository.setUser(DatabaseUser(name = "driver"))
        repository.replaceCustomers(listOf(DatabaseCustomer(name = "first")))

        repository.clear()

        assertNull(repository.getUser())
        assertEquals(emptyList(), repository.getCustomers())
    }
}
