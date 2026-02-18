package com.erick.dragonz.ui.versusScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.erick.dragonz.data.local.DragonBallApi
import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.Transformation
import com.erick.dragonz.domain.PowerSystem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class VersusState(
    val characters: List<Character> = emptyList(),
    val player1: Character? = null,
    val player2: Character? = null,
    val trans1: Transformation? = null,
    val trans2: Transformation? = null,
    val power1: Long = 0,
    val power2: Long = 0,
    val isLoading: Boolean = false,
    val whatIfP1: Set<String> = emptySet(),
    val whatIfP2: Set<String> = emptySet()
)

class VersusViewModel(private val api: DragonBallApi) : ViewModel() {

    private val _state = MutableStateFlow(VersusState())
    val state = _state.asStateFlow()

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val response = api.getCharacters(limit = 100)
                _state.update { it.copy(characters = response.items, isLoading = false) }
            } catch (_: Exception) {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    fun selectPlayer1(character: Character) {
        viewModelScope.launch {
            val fullChar = api.getCharacterById(character.id)
            _state.update {
                it.copy(
                    player1 = fullChar,
                    trans1 = null,
                    whatIfP1 = emptySet()
                )
            }
            recalculatePowers()
        }
    }

    fun selectPlayer2(character: Character) {
        viewModelScope.launch {
            val fullChar = api.getCharacterById(character.id)
            _state.update {
                it.copy(
                    player2 = fullChar,
                    trans2 = null,
                    whatIfP2 = emptySet()
                )
            }
            recalculatePowers()
        }
    }

    fun selectTrans1(transformation: Transformation?) {
        _state.update { it.copy(trans1 = transformation) }
        recalculatePowers()
    }

    fun selectTrans2(transformation: Transformation?) {
        _state.update { it.copy(trans2 = transformation) }
        recalculatePowers()
    }




    fun toggleWhatIfP1(option: String) {
        _state.update { state ->
            val current = state.whatIfP1.toMutableSet()

            if (option.contains("kaioken")) {
                current.removeAll { it.contains("kaioken") && it != option }
            }

            if (current.contains(option)) current.remove(option) else current.add(option)
            state.copy(whatIfP1 = current)
        }
        recalculatePowers()
    }

    fun toggleWhatIfP2(option: String) {
        _state.update { state ->
            val current = state.whatIfP2.toMutableSet()

            if (option.contains("kaioken")) {
                current.removeAll { it.contains("kaioken") && it != option }
            }

            if (current.contains(option)) current.remove(option) else current.add(option)
            state.copy(whatIfP2 = current)
        }
        recalculatePowers()
    }


    private fun recalculatePowers() {
        _state.update { state ->
            val p1Str = PowerSystem.calculateWhatIfPower(state.player1?.id ?: 0, state.trans1?.name, state.whatIfP1)
            val p2Str = PowerSystem.calculateWhatIfPower(state.player2?.id ?: 0, state.trans2?.name, state.whatIfP2)

            val p1 = p1Str.replace(",", "").toLongOrNull() ?: 0L
            val p2 = p2Str.replace(",", "").toLongOrNull() ?: 0L

            state.copy(power1 = p1, power2 = p2)
        }
    }

}