package com.example.kreedascout.presentation.logger

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {
    private val _timeMillis = MutableStateFlow(0L)
    val timeMillis = _timeMillis.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning = _isRunning.asStateFlow()

    private val _laps = MutableStateFlow<List<Long>>(emptyList())
    val laps = _laps.asStateFlow()

    private var job: Job? = null
    private var startTime = 0L

    fun start() {
        if (_isRunning.value) return
        _isRunning.value = true
        startTime = System.currentTimeMillis() - _timeMillis.value
        job = viewModelScope.launch {
            while (_isRunning.value) {
                _timeMillis.value = System.currentTimeMillis() - startTime
                delay(10L)
            }
        }
    }

    fun stop() {
        _isRunning.value = false
        job?.cancel()
    }

    fun lap() {
        if (_isRunning.value) {
            _laps.value = _laps.value + _timeMillis.value
        }
    }

    fun reset() {
        stop()
        _timeMillis.value = 0L
        _laps.value = emptyList()
    }

    fun formatTime(millis: Long): String {
        val minutes = (millis / 1000) / 60
        val seconds = (millis / 1000) % 60
        val hundredths = (millis % 1000) / 10
        return String.format("%02d:%02d.%02d", minutes, seconds, hundredths)
    }
}
