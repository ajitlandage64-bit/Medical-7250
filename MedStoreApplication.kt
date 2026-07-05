package com.medstore.erp

import android.app.Application
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class MedStoreApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workManagerConfiguration: Configuration

    override val workManagerConfiguration: Configuration
        get() = workManagerConfiguration
}
