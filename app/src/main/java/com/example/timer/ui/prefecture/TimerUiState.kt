package com.example.timer.ui.prefecture

import com.example.timer.ui.prefecture.TimerViewModel

/**
 * TimerUiState UIの状態保持
 *
 * @param timeMillis: 経過時間 (ミリ秒)
 * @param isRunning:  タイマー動作中かどうか
 */
data class TimerUiState (
    val timeMillis: Long = 0L,
    val isRunning: Boolean = false,
){
    val formattedTime: String
        get() = format(timeMillis)

}


// 時間フォーマット
fun format(ms: Long): String{
    val minutes = ms / 1000 / 60
    val seconds = ms / 1000 % 60
    val millis = (ms % 1000) / 10
    return "%02d:%02d.%02d".format(minutes, seconds, millis)
}