package com.erick.dragonz.ui.characterScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erick.dragonz.data.local.DragonBallApi
import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.DragonBallResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharactersViewModel(private val api: DragonBallApi) : ViewModel() {
    private val _state = MutableStateFlow<CharactersState>(CharactersState.Loading)
    val state = _state.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters(page: Int = 1) {
        viewModelScope.launch {
            _state.value = CharactersState.Loading
            try {
                val response = api.getCharacters(page = page)
                _state.value = CharactersState.Success(response)
            } catch (e: Exception) {
                _state.value = CharactersState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}

sealed class CharactersState {
    object Loading : CharactersState()
    data class Success(val data: DragonBallResponse<Character>) : CharactersState()
    data class Error(val message: String) : CharactersState()
}