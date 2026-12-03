package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Tantangan: gunakan file SQLite lokal ("catatan.db") agar data bertahan
        // lintas restart di Desktop. Hanya panggil Schema.create(driver) jika
        // file database belum ada supaya tidak error "table already exists" saat dibuka ulang.
        val dbFile = File("catatan.db")
        val isNewDb = !dbFile.exists() || dbFile.length() == 0L
        val driver: SqlDriver = JdbcSqliteDriver("jdbc:sqlite:${dbFile.absolutePath}")
        if (isNewDb) {
            AppDatabase.Schema.create(driver)
        }
        return driver
    }
}
