package com.medstore.erp.data.repository

import com.medstore.erp.data.local.dao.AppSettingsDao
import com.medstore.erp.data.local.entity.AppSettingsEntity
import com.medstore.erp.di.IoDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Thin repository over [AppSettingsDao]. It guarantees the singleton settings
 * row exists (so every module can safely `observeSettings()` from app start
 * without null-checking) and is the seam the Settings and Backup/Restore
 * modules will build on in later steps.
 */
@Singleton
class SettingsRepository @Inject constructor(
    private val appSettingsDao: AppSettingsDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) {

    /** Emits the current settings, seeding sensible defaults on first launch. */
    fun observeSettings(): Flow<AppSettingsEntity> =
        appSettingsDao.observeSettings().map { it ?: AppSettingsEntity() }

    suspend fun getSettingsOnce(): AppSettingsEntity = withContext(ioDispatcher) {
        appSettingsDao.getSettingsOnce() ?: AppSettingsEntity().also {
            appSettingsDao.insertDefault(it)
        }
    }

    suspend fun ensureDefaultsSeeded() = withContext(ioDispatcher) {
        appSettingsDao.insertDefault(AppSettingsEntity())
    }

    suspend fun updateSettings(settings: AppSettingsEntity) = withContext(ioDispatcher) {
        appSettingsDao.update(settings)
    }

    suspend fun nextInvoiceNumber(): String = withContext(ioDispatcher) {
        val current = getSettingsOnce()
        appSettingsDao.incrementInvoiceNumber()
        "${current.invoicePrefix}-${current.nextInvoiceNumber}"
    }

    suspend fun recordBackup(epochMillis: Long, uri: String?) = withContext(ioDispatcher) {
        appSettingsDao.recordBackup(epochMillis, uri)
    }
}
