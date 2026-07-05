package com.medstore.erp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.medstore.erp.data.local.dao.AppSettingsDao
import com.medstore.erp.data.local.entity.AppSettingsEntity

/**
 * Single source of truth for local persistence. Entities/DAOs for Inventory,
 * Billing, Purchase, Customer, Supplier, Reports and Accounting will be added
 * to the `entities` array (with a matching version bump + migration) as each
 * module is built in the following steps. Keeping one database (rather than
 * one per module) is what makes cross-module joins/reports and a single
 * Backup & Restore file possible later.
 */
@Database(
    entities = [
        AppSettingsEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun appSettingsDao(): AppSettingsDao

    companion object {
        const val DATABASE_NAME = "medstore_erp.db"
    }
}
