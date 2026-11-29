package com.mallalocate.app.ble

import android.annotation.SuppressLint
import android.bluetooth.BluetoothManager
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ParentViewModel : ViewModel() {
    private val _isScanning = MutableStateFlow(false)
    val isScanning = _isScanning.asStateFlow()

    private val _foundDevices = MutableStateFlow<List<String>>(emptyList())
    val foundDevices = _foundDevices.asStateFlow()

    private var scanCallback: ScanCallback? = null

    @SuppressLint("MissingPermission")
    fun toggleScanning(context: Context) {
        val bluetoothManager = context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
        val adapter = bluetoothManager.adapter ?: return
        val scanner = adapter.bluetoothLeScanner ?: return

        if (_isScanning.value) {
            scanner.stopScan(scanCallback)
            _isScanning.value = false
        } else {
            _foundDevices.value = emptyList()
            val settings = ScanSettings.Builder()
                .setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY)
                .build()

            // AQUI ESTA LA MAGIA: El filtro para que solo vea nuestro servicio
            val filter = android.bluetooth.le.ScanFilter.Builder()
                .setServiceUuid(android.os.ParcelUuid(BleConstants.SERVICE_UUID))
                .build()

            scanCallback = object : ScanCallback() {
                override fun onScanResult(callbackType: Int, result: ScanResult?) {
                    super.onScanResult(callbackType, result)
                    val device = result?.device ?: return
                    val name = device.name ?: device.address
                    val currentList = _foundDevices.value.toMutableList()
                    if (!currentList.contains(name)) {
                        currentList.add(name)
                        _foundDevices.value = currentList
                    }
                }
            }
            scanner.startScan(listOf(filter), settings, scanCallback)
            _isScanning.value = true
        }
    }
}
