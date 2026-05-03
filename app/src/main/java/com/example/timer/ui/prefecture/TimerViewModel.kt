package com.example.timer.ui.prefecture

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * TimerViewModel Start / Stop / Reset のイベント処理
 */
class TimerViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState

    private var timerJob: Job? = null

    // タイマー開始
    fun onStart() {
        if (_uiState.value.isRunning) return

        _uiState.update { it.copy(isRunning = true) }

        timerJob = viewModelScope.launch {
            while (_uiState.value.isRunning) {
                delay(10)
                _uiState.update { it.copy(timeMillis = it.timeMillis + 10) }
            }
        }

    }

    // タイマー停止
    fun onStop() {
        if (!_uiState.value.isRunning) return

        _uiState.update { it.copy(isRunning = false) }

        timerJob?.cancel()
    }

    // タイマーを0に戻す
    fun onReset(){
        if(!_uiState.value.isRunning){
            _uiState.update { it.copy(timeMillis = 0L) }
        }
    }


}