package com.mallalocate.app.feature.parent

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.Intent
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import android.content.pm.PackageManager
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mallalocate.app.design.theme.ElectricCyan
import com.mallalocate.app.design.theme.WarningAmber
import com.mallalocate.app.util.BluetoothUtils
import com.mallalocate.app.ble.ParentViewModel

@Composable
fun ParentScreen(onBack: () -> Unit, onNavigateToPairing: () -> Unit, viewModel: ParentViewModel = viewModel()) {
    val context = LocalContext.current
    var tienePermisos by remember { mutableStateOf(false) }
    var bluetoothEncendido by remember { mutableStateOf(false) }
    val isScanning by viewModel.isScanning.collectAsState()
    val foundDevices by viewModel.foundDevices.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permisos ->
        tienePermisos = permisos.values.all { it }
        bluetoothEncendido = BluetoothUtils.isBluetoothEnabled(context)
    }

    val enableBtLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        bluetoothEncendido = BluetoothUtils.isBluetoothEnabled(context)
    }

    LaunchedEffect(Unit) {
        val permisosRequeridos = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            arrayOf(Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT)
        } else {
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION)
        }
        
        val todosConcedidos = permisosRequeridos.all {
            ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
        }
        
        if (!todosConcedidos) {
            launcher.launch(permisosRequeridos)
        } else {
            tienePermisos = true
            bluetoothEncendido = BluetoothUtils.isBluetoothEnabled(context)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Modo PADRE", color = ElectricCyan, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            TextButton(onClick = onBack) { Text("Salir") }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Row(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(
                    if (tienePermisos && bluetoothEncendido && isScanning) ElectricCyan else WarningAmber
                ))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = when {
                            !tienePermisos -> "Falta permiso de Bluetooth"
                            !bluetoothEncendido -> "Bluetooth Apagado"
                            isScanning -> "Buscando dispositivo..."
                            else -> "Listo para buscar"
                        }, 
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isScanning) "Buscando señal BLE..." else "Presiona LOCALIZAR",
                        fontSize = 14.sp, color = Color.Gray
                    )
                }
            }
        }

        if (tienePermisos && !bluetoothEncendido) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                val enableBtIntent = Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE)
                enableBtLauncher.launch(enableBtIntent)
            }) {
                Text("Encender Bluetooth")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isScanning || foundDevices.isNotEmpty()) {
            Text("Dispositivos encontrados:", fontWeight = FontWeight.Bold)
            LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
                items(foundDevices) { device ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { viewModel.connectAndSendAlarm(context, device) }) {
                        Text(device.name ?: device.address, modifier = Modifier.padding(16.dp))
                    }
                }
            }
        } else {
            
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onNavigateToPairing,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Text("VINCULAR TELÉFONO HIJO (QR)", color = ElectricCyan, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.weight(1f))
        }

        if (tienePermisos && bluetoothEncendido) {
            Button(
                onClick = { viewModel.toggleScanning(context) },
                modifier = Modifier.fillMaxWidth().height(64.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (isScanning) MaterialTheme.colorScheme.error else ElectricCyan)
            ) {
                Text(if (isScanning) "DETENER BÚSQUEDA" else "LOCALIZAR", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}
