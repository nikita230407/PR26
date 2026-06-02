package com.example.pr26.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ProfileUiState(
    val email: String = "",
    val password: String = "",
    val name: String = "Вадим",
    val phone: String = "+7 999 120-26-26",
    val address: String = "Новосибирск, Красный проспект",
    val addressDraft: String = "Новосибирск, Красный проспект",
    val isEditingAddress: Boolean = false,
    val pushEnabled: Boolean = true,
    val saleAlertsEnabled: Boolean = true,
    val bonusPoints: Int = 740,
    val ordersCount: Int = 6
)

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun setUser(email: String, password: String) {
        _uiState.value = _uiState.value.copy(email = email, password = password)
    }

    fun updateName(value: String) {
        _uiState.value = _uiState.value.copy(name = value)
    }

    fun updatePhone(value: String) {
        _uiState.value = _uiState.value.copy(phone = value)
    }

    fun updateAddress(value: String) {
        _uiState.value = _uiState.value.copy(addressDraft = value)
    }

    fun startAddressEdit() {
        val current = _uiState.value
        _uiState.value = current.copy(
            addressDraft = current.address,
            isEditingAddress = true
        )
    }

    fun cancelAddressEdit() {
        val current = _uiState.value
        _uiState.value = current.copy(
            addressDraft = current.address,
            isEditingAddress = false
        )
    }

    fun saveAddress() {
        val current = _uiState.value
        _uiState.value = current.copy(
            address = current.addressDraft,
            isEditingAddress = false
        )
    }

    fun togglePush() {
        _uiState.value = _uiState.value.copy(pushEnabled = !_uiState.value.pushEnabled)
    }

    fun toggleSaleAlerts() {
        _uiState.value = _uiState.value.copy(saleAlertsEnabled = !_uiState.value.saleAlertsEnabled)
    }
}
