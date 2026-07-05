package com.medstore.erp.di

import android.content.Context
import androidx.room.Room
import com.medstore.erp.data.local.AppDatabase
import com.medstore.erp.data.local.dao.AppSettingsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        )
            // Feature modules will ship real migrations; fallback only guards
            // early development builds before the first production release.
            .fallbackToDestructiveMigrationOnDowngrade()
            .build()

    @Provides
    @Singleton
    fun provideAppSettingsDao(database: AppDatabase): AppSettingsDao =
        database.appSettingsDao()
}
