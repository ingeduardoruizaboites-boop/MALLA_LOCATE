package com.mallalocate.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mallalocate.app.design.theme.MallaLocateTheme
import com.mallalocate.app.design.theme.ElectricCyan
import com.mallalocate.app.design.theme.SecureGreen
import com.mallalocate.app.feature.parent.ParentScreen
import com.mallalocate.app.feature.child.ChildScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MallaLocateTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") { WelcomeScreen(navController) }
        composable("parent") { ParentScreen(onBack = { navController.popBackStack() }, onNavigateToPairing = { navController.navigate("pairing") }) }
        composable("pairing") { com.mallalocate.app.feature.pairing.ParentPairingScreen(onBack = { navController.popBackStack() }) }
        composable("child") { ChildScreen(onBack = { navController.popBackStack() }, onNavigateToPairing = { navController.navigate("child_pairing") }) }
        composable("child_pairing") { com.mallalocate.app.feature.pairing.ChildPairingScreen(onBack = { navController.popBackStack() }) }
    }
}

@Composable
fun WelcomeScreen(navController: androidx.navigation.NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "MALLA LOCATE",
            color = ElectricCyan,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Selecciona el modo para este dispositivo",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = { navController.navigate("parent") },
            modifier = Modifier.fillMaxWidth().height(64.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan)
        ) {
            Text("Soy PADRE", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate("child") },
            modifier = Modifier.fillMaxWidth().height(64.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SecureGreen)
        ) {
            Text("Soy HIJO", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}
