package com.rramprasad.feature.settings.ui

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/**
 * UI state for the Settings screen.
 */
data class SettingsUiState(
    val showLogoutConfirmation: Boolean = false
)

/**
 * ViewModel managing state and user interactions on the Settings screen.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    /**
     * Opens the logout confirmation dialog.
     */
    fun onLogoutClicked() {
        _uiState.update { it.copy(showLogoutConfirmation = true) }
    }

    /**
     * Dismisses the logout confirmation dialog without logging out.
     */
    fun onDismissLogoutDialog() {
        _uiState.update { it.copy(showLogoutConfirmation = false) }
    }

    /**
     * Closes the logout confirmation dialog and invokes [onLogout].
     */
    fun onConfirmLogout(onLogout: () -> Unit) {
        _uiState.update { it.copy(showLogoutConfirmation = false) }
        onLogout()
    }
}
