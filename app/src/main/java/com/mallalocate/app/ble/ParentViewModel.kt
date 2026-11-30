package com.mallalocate.app.ble

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import android.os.Build
import android.widget.Toast
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ParentViewModel : ViewModel() {
    private val _isScanning = MutableStateFlow(false)
    val isScanning = _isScanning.asStateFlow()

    private val _foundDevices = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    val foundDevices = _foundDevices.asStateFlow()

    private var scanCallback: ScanCallback? = null
    private var bluetoothGatt: BluetoothGatt? = null // Evita que Android borre la conexión de la memoria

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

            val filter = android.bluetooth.le.ScanFilter.Builder()
                .setServiceUuid(android.os.ParcelUuid(BleConstants.SERVICE_UUID))
                .build()

            scanCallback = object : ScanCallback() {
                override fun onScanResult(callbackType: Int, result: ScanResult?) {
                    super.onScanResult(callbackType, result)
                    val device = result?.device ?: return
                    val currentList = _foundDevices.value.toMutableList()
                    if (currentList.none { it.address == device.address }) {
                        currentList.add(device)
                        _foundDevices.value = currentList
                    }
                }
            }
            scanner.startScan(listOf(filter), settings, scanCallback)
            _isScanning.value = true
        }
    }

    @SuppressLint("MissingPermission")
    fun connectAndSendAlarm(context: Context, device: BluetoothDevice) {
        Toast.makeText(context, "Conectando y enviando comando...", Toast.LENGTH_SHORT).show()
        
        bluetoothGatt = device.connectGatt(context, false, object : BluetoothGattCallback() {
            override fun onConnectionStateChange(gatt: BluetoothGatt, status: Int, newState: Int) {
                if (newState == BluetoothProfile.STATE_CONNECTED) {
                    gatt.discoverServices()
                }
            }

            override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {
                val service = gatt.getService(BleConstants.SERVICE_UUID)
                val characteristic = service?.getCharacteristic(BleConstants.CHARACTERISTIC_UUID)
                if (characteristic != null) {
                    val payload = "START_ALARM".toByteArray(Charsets.UTF_8)
                    
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        // Android 13+ requiere esta nueva forma de enviar datos
                        gatt.writeCharacteristic(characteristic, payload, BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT)
                    } else {
                        // Android 12 y anteriores usan la forma clásica
                        characteristic.value = payload
                        gatt.writeCharacteristic(characteristic)
                    }
                }
            }
        })
    }
}
