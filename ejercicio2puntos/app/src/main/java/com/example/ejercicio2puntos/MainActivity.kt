package com.example.ejercicio2puntos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio2puntos.ui.theme.Ejercicio2puntosTheme

// Definición de colores
val Gradiente1 = listOf(Color(0xFF72EAFF),
    Color(0xFF72C2FF),
    Color(0xFF003888))
val Gradiente2 = listOf(Color(0xFFA0B5EB),
    Color(0xFFEA52F8),
    Color(0xFF0066FF))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio2puntosTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    WeatherAppPager()
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WeatherAppPager() {
    // CORRECCIÓN: Se define pageCount como lambda para evitar errores de compilación
    val pagerState = rememberPagerState(pageCount = { 2 })

    VerticalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
        when (page) {
            0 -> Pantalla1()
            1 -> Pantalla2()
        }
    }
}

// --- PANTALLA 1 ---
@Composable
fun Pantalla1() {
    Column(
        modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(Gradiente1)).padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))
        Text("El Salvador", color = Color.White, fontSize = 28.sp)
        Text("25°C", color = Color.White, fontSize = 72.sp, fontWeight = FontWeight.ExtraBold)
        Text("Soleado", color = Color.White.copy(alpha = 0.8f), fontSize = 20.sp)

        Spacer(modifier = Modifier.height(40.dp))

        Icon(Icons.Default.Explore, contentDescription = null, modifier = Modifier.size(120.dp), tint = Color.White)

        Spacer(modifier = Modifier.weight(0.1f))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.2f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(modifier = Modifier.padding(24.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                InfoColumn("HUM", "65%")
                InfoColumn("VIENTO", "12 km/h")
                InfoColumn("LLUVIA", "10%")
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier.width(200.dp)
        ) {
            Text("ACTUALIZAR", color = Color(0xFF003888), fontWeight = FontWeight.Bold)
        }
    }
}

// --- PANTALLA 2 ---
@Composable
fun Pantalla2() {
    Column(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(Gradiente2)).padding(24.dp)) {
        Spacer(modifier = Modifier.height(50.dp))
        Text("El Salvador", color = Color.White, fontSize = 24.sp)
        Text("25°C", color = Color.White, fontSize = 56.sp, fontWeight = FontWeight.Bold)
        Text("Soleado", color = Color.White.copy(alpha = 0.7f), fontSize = 16.sp)

        Spacer(modifier = Modifier.height(24.dp))
        Text("PRONÓSTICO POR HORAS", color = Color.White.copy(0.6f), fontSize = 12.sp)
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            HourItem("Ahora", Icons.Default.WbSunny, "25°")
            HourItem("14:00", Icons.Default.WbSunny, "26°")
            HourItem("16:00", Icons.Default.Cloud, "24°")
            HourItem("18:00", Icons.Default.Cloud, "22°")
            HourItem("20:00", Icons.Default.NightsStay, "20°")
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("DETALLES", color = Color.White.copy(0.6f), fontSize = 12.sp)
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.15f)), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                DetailRow("Humedad", "65%", "Viento", "12 km/h")
                DetailRow("Presión", "1012 hPa", "UV", "5")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("PRONÓSTICO SEMANAL", color = Color.White.copy(0.6f), fontSize = 12.sp)

        Card(modifier = Modifier.fillMaxWidth().weight(1f), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.15f)), shape = RoundedCornerShape(12.dp)) {
            LazyColumn(modifier = Modifier.padding(8.dp)) {
                items(listOf(
                    WeekDay("Lun", Icons.Default.WbSunny, "28° / 22°"),
                    WeekDay("Mar", Icons.Default.Cloud, "27° / 21°"),
                    WeekDay("Mié", Icons.Default.WaterDrop, "26° / 20°"),
                    WeekDay("Jue", Icons.Default.Cloud, "25° / 19°"),
                    WeekDay("Vie", Icons.Default.Cloud, "24° / 18°")
                )) { day -> WeeklyRow(day) }
            }
        }
    }
}

// --- COMPONENTES AUXILIARES ---
@Composable
fun InfoColumn(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, color = Color.White.copy(0.7f), fontSize = 12.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun HourItem(time: String, icon: ImageVector, temp: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(time, color = Color.White, fontSize = 12.sp)
        Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(24.dp), tint = Color.Yellow)
        Text(temp, color = Color.White, fontSize = 14.sp)
    }
}

@Composable
fun DetailRow(l1: String, v1: String, l2: String, v2: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("$l1: $v1", color = Color.White)
        Text("$l2: $v2", color = Color.White)
    }
}

data class WeekDay(val day: String, val icon: ImageVector, val tempRange: String)

@Composable
fun WeeklyRow(day: WeekDay) {
    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(day.day, color = Color.White, modifier = Modifier.width(40.dp))
        Icon(imageVector = day.icon, contentDescription = null, modifier = Modifier.size(24.dp), tint = Color.White)
        Text(day.tempRange, color = Color.White)
    }
}