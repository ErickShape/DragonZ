package com.erick.dragonz.ui.characterDetailScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erick.dragonz.data.local.DragonBallApi
import com.erick.dragonz.data.model.Character
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterDetailViewModel(
    private val api: DragonBallApi
) : ViewModel() {

    private val _state = MutableStateFlow<DetailState>(DetailState.Loading)
    val state = _state.asStateFlow()

    fun loadCharacter(id: Int) {
        viewModelScope.launch {
            _state.value = DetailState.Loading
            try {
                val character = api.getCharacterById(id)
                _state.value = DetailState.Success(character)
            } catch (e: Exception) {
                _state.value = DetailState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}

sealed class DetailState {
    data object Loading : DetailState()
    data class Success(val character: Character) : DetailState()
    data class Error(val message: String) : DetailState()
}