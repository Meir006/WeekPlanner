package com.example.weekplanner.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.weekplanner.WeekPlannerApp
import com.example.weekplanner.data.PlanRepository
import com.example.weekplanner.data.Task
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PlanUiState(
    val plans: List<String> = emptyList(),
    val openedName: String? = null,
    val openedTasks: List<Task> = emptyList(),
    val message: String? = null
)

class PlanViewModel(private val repository: PlanRepository) : ViewModel() {

    private val _state = MutableStateFlow(PlanUiState())
    val state = _state.asStateFlow()

    fun savePlan(dayIndex: Int) = safeLaunch("Could not save plan") {
        val saved = repository.savePlan(dayIndex)
        showMessage(if (saved) "Plan saved" else "No tasks to save")
    }

    fun loadPlans() = safeLaunch("Could not load plans") {
        val plans = repository.listPlans()
        _state.update { it.copy(plans = plans, openedName = null, openedTasks = emptyList()) }
    }

    fun togglePlan(name: String) = safeLaunch("Could not read plan") {
        if (_state.value.openedName == name) {
            _state.update { it.copy(openedName = null, openedTasks = emptyList()) }
        } else {
            val tasks = repository.readPlan(name)
            _state.update { it.copy(openedName = name, openedTasks = tasks) }
        }
    }

    fun exportPlan(name: String, uri: Uri) = safeLaunch("Export failed") {
        repository.exportPlan(name, uri)
        showMessage("Plan exported")
    }

    fun clearMessage() = _state.update { it.copy(message = null) }

    private fun showMessage(text: String) = _state.update { it.copy(message = text) }

    private fun safeLaunch(error: String, block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                showMessage(error)
            }
        }
    }

    fun importDay(dayIndex: Int, uri: Uri) = safeLaunch("Import failed") {
        val count = repository.importDay(dayIndex, uri)
        showMessage("Imported tasks: $count")
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as WeekPlannerApp
                PlanViewModel(app.container.planRepository)
            }
        }
    }
}