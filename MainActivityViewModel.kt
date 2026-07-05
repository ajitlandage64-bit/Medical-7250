package com.medstore.erp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medstore.erp.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class MainActivityUiState(
    val isDarkTheme: Boolean = false,
    val isDynamicColor: Boolean = false
)

/**
 * Drives the app-wide theme (dark mode / dynamic color) from the persisted
 * settings row so a preference change made in the Settings module later is
 * reflected immediately, without MainActivity needing to know about Room.
 */
@HiltViewModel
class MainActivityViewModel @Inject constructor(
    settingsRepository: SettingsRepository
) : ViewModel() {

    val uiState: StateFlow<MainActivityUiState> = settingsRepository.observeSettings()
        .map { settings ->
            MainActivityUiState(
                isDarkTheme = settings.isDarkThemeEnabled,
                isDynamicColor = settings.isDynamicColorEnabled
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = MainActivityUiState()
        )
}
