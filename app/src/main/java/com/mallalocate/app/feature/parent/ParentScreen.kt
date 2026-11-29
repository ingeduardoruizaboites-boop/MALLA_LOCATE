package com.mallalocate.app.feature.parent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mallalocate.app.design.theme.ElectricCyan
import com.mallalocate.app.design.theme.WarningAmber

@Composable
fun ParentScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cabecera
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Modo PADRE", color = ElectricCyan, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            TextButton(onClick = onBack) { Text("Salir") }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Tarjeta de estado
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Row(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(WarningAmber))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Estado de vinculación", fontWeight = FontWeight.Bold)
                    Text("Desvinculado / Buscando...", fontSize = 14.sp, color = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Botón gigante de LOCALIZAR
        Button(
            onClick = { /* TODO: Iniciar búsqueda BLE */ },
            modifier = Modifier.size(200.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan)
        ) {
            Text("LOCALIZAR", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.background)
        }

        Spacer(modifier = Modifier.weight(1f))

        Text("El teléfono HIJO sonará cuando se conecte.", color = Color.Gray, fontSize = 12.sp)
    }
}
