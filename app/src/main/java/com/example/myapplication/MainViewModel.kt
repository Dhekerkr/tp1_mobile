package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class MainViewModel : ViewModel() {

    private val repository = DiceRepository()

    private val _diceState = MutableStateFlow(0)
    val diceState: StateFlow<Int> = _diceState

    private val _onRoll = MutableStateFlow(false)
    val onRoll: StateFlow<Boolean> = _onRoll

    fun roll() {
        viewModelScope.launch {
            _onRoll.value = true
            try {
                repository.generate(10).collect { value ->
                    _diceState.value = value
                }
            } finally {
                _onRoll.value = false
            }
        }
    }
}