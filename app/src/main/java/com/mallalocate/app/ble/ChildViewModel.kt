package com.mallalocate.app.ble

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.mallalocate.app.service.BleService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChildViewModel : ViewModel() {
    private val _isAdvertising = MutableStateFlow(false)
    val isAdvertising = _isAdvertising.asStateFlow()

    fun toggleAdvertising(context: Context) {
        if (_isAdvertising.value) {
            context.stopService(Intent(context, BleService::class.java))
            _isAdvertising.value = false
        } else {
            val intent = Intent(context, BleService::class.java)
            ContextCompat.startForegroundService(context, intent)
            _isAdvertising.value = true
        }
    }

    fun stopAlarmLocally(context: Context) {
        val intent = Intent(context, BleService::class.java).apply {
            action = "STOP_ALARM"
        }
        context.startService(intent)
    }
}
