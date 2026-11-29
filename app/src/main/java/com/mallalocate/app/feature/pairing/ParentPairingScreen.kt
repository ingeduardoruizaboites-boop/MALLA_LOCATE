package com.mallalocate.app.feature.pairing

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import com.mallalocate.app.design.theme.ElectricCyan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

@Composable
fun ParentPairingScreen(onBack: () -> Unit) {
    // Generamos un token único para esta sesión de vinculación
    val pairingToken = remember { UUID.randomUUID().toString() }
    var qrBitmap by remember { mutableStateOf<Bitmap?>(null) }

    LaunchedEffect(pairingToken) {
        withContext(Dispatchers.Default) {
            val size = 512
            val bits = QRCodeWriter().encode(pairingToken, BarcodeFormat.QR_CODE, size, size)
            val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
            for (x in 0 until size) {
                for (y in 0 until size) {
                    bmp.setPixel(x, y, if (bits[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
                }
            }
            qrBitmap = bmp
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp).background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Vincular HIJO", color = ElectricCyan, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            TextButton(onClick = onBack) { Text("Cancelar") }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Muestra este código al teléfono HIJO para vincularlos.",
            color = Color.Gray,
            fontSize = 16.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        if (qrBitmap != null) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.size(300.dp)) {
                Image(
                    bitmap = qrBitmap!!.asImageBitmap(),
                    contentDescription = "Código QR de vinculación",
                    modifier = Modifier.fillMaxSize().padding(16.dp)
                )
            }
        } else {
            CircularProgressIndicator(color = ElectricCyan)
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Token de sesión:\n$pairingToken",
            color = Color.DarkGray,
            fontSize = 12.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}
