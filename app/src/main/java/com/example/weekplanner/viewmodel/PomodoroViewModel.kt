package com.example.weekplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

const val WORK_SECONDS = 25 * 60
const val BREAK_SECONDS = 5 * 60

data class PomodoroState(
    val secondsLeft: Int = WORK_SECONDS,
    val isRunning: Boolean = false,
    val isWork: Boolean = true,
    val sessions: Int = 0
)

class PomodoroViewModel : ViewModel() {

    private val _state = MutableStateFlow(PomodoroState())
    val state: StateFlow<PomodoroState> = _state

    private var timerJob: Job? = null

    fun start() {
        if (_state.value.isRunning) return
        _state.value = _state.value.copy(isRunning = true)

        timerJob = viewModelScope.launch {
            while (_state.value.secondsLeft > 0) {
                delay(1000)
                _state.value = _state.value.copy(secondsLeft = _state.value.secondsLeft - 1)
            }
            finishPeriod()
        }
    }

    fun pause() {
        timerJob?.cancel()
        _state.value = _state.value.copy(isRunning = false)
    }

    fun reset() {
        timerJob?.cancel()
        _state.value = PomodoroState(sessions = _state.value.sessions)
    }

    private fun finishPeriod() {
        val current = _state.value
        _state.value = if (current.isWork) {
            PomodoroState(
                secondsLeft = BREAK_SECONDS,
                isWork = false,
                sessions = current.sessions + 1
            )
        } else {
            PomodoroState(sessions = current.sessions)
        }
    }
}