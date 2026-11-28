package com.example.weekplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.weekplanner.WeekPlannerApp
import com.example.weekplanner.data.Tip
import com.example.weekplanner.data.TipsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TipsUiState(
    val isLoading: Boolean = true,
    val tips: List<Tip> = emptyList(),
    val error: String? = null
)

class TipsViewModel(private val repository: TipsRepository) : ViewModel() {

    private val _state = MutableStateFlow(TipsUiState())
    val state: StateFlow<TipsUiState> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = TipsUiState(isLoading = true)
            _state.value = try {
                TipsUiState(isLoading = false, tips = repository.getTips())
            } catch (e: Exception) {
                TipsUiState(isLoading = false, error = e.message ?: "Network error")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as WeekPlannerApp
                TipsViewModel(app.container.tipsRepository)
            }
        }
    }
}