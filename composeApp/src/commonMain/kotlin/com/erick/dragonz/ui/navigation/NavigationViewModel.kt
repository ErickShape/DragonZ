package com.erick.dragonz.ui.navigation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NavigationViewModel : ViewModel(){

    private val _resolvedStartDestination = MutableStateFlow<String?>(null)
    val resolvedStartDestination: StateFlow<String?> = _resolvedStartDestination.asStateFlow()

}