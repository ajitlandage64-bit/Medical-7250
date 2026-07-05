package com.medstore.erp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.medstore.erp.data.local.entity.AppSettingsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppSettingsDao {

    @Query("SELECT * FROM app_settings WHERE id = :id LIMIT 1")
    fun observeSettings(id: Int = AppSettingsEntity.SINGLETON_ID): Flow<AppSettingsEntity?>

    @Query("SELECT * FROM app_settings WHERE id = :id LIMIT 1")
    suspend fun getSettingsOnce(id: Int = AppSettingsEntity.SINGLETON_ID): AppSettingsEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertDefault(settings: AppSettingsEntity)

    @Update
    suspend fun update(settings: AppSettingsEntity)

    @Query("UPDATE app_settings SET nextInvoiceNumber = nextInvoiceNumber + 1 WHERE id = :id")
    suspend fun incrementInvoiceNumber(id: Int = AppSettingsEntity.SINGLETON_ID)

    @Query("UPDATE app_settings SET lastBackupEpochMillis = :epochMillis, lastBackupUri = :uri WHERE id = :id")
    suspend fun recordBackup(epochMillis: Long, uri: String?, id: Int = AppSettingsEntity.SINGLETON_ID)
}
