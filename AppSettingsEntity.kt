package com.medstore.erp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Singleton-style row holding store-wide configuration used across every module
 * (store profile, invoice numbering, tax defaults, backup timestamps, etc.).
 * Feature modules added in later steps will introduce their own entities;
 * this one belongs to the foundation because Settings/Backup/Restore and the
 * Dashboard header all read from it immediately on app start.
 */
@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val storeName: String = "My Medical Store",
    val storeAddress: String = "",
    val storePhone: String = "",
    val gstNumber: String = "",
    val licenseNumber: String = "",
    val invoicePrefix: String = "INV",
    val nextInvoiceNumber: Int = 1,
    val defaultTaxPercent: Double = 0.0,
    val lowStockThreshold: Int = 10,
    val currencySymbol: String = "₹",
    val isDarkThemeEnabled: Boolean = false,
    val isDynamicColorEnabled: Boolean = false,
    val lastBackupEpochMillis: Long? = null,
    val lastBackupUri: String? = null
) {
    companion object {
        const val SINGLETON_ID = 1
    }
}
