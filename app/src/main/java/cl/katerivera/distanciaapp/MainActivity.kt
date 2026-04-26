package cl.katerivera.distanciaapp

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import cl.katerivera.distanciaapp.ui.theme.DistanciaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DistanciaAppTheme {
                PantallaDistancia()
            }
        }
    }
}

fun calcularDistancia(
    lat1: Double,
    lon1: Double,
    lat2: Double,
    lon2: Double
): Double {
    val radioTierra = 6371.0

    val diferenciaLatitud = Math.toRadians(lat2 - lat1)
    val diferenciaLongitud = Math.toRadians(lon2 - lon1)

    val a = Math.sin(diferenciaLatitud / 2) * Math.sin(diferenciaLatitud / 2) +
            Math.cos(Math.toRadians(lat1)) *
            Math.cos(Math.toRadians(lat2)) *
            Math.sin(diferenciaLongitud / 2) * Math.sin(diferenciaLongitud / 2)

    val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))

    return radioTierra * c
}

fun calcularEnvio(monto: Double, distancia: Double): Double {
    return when {
        monto >= 50000 -> 0.0
        monto >= 25000 -> distancia * 150
        else -> distancia * 300
    }
}

@SuppressLint("MissingPermission")
fun obtenerUbicacionYCalcular(
    fusedLocationClient: com.google.android.gms.location.FusedLocationProviderClient,
    monto: Double,
    actualizarMensaje: (String) -> Unit
) {
    fusedLocationClient.lastLocation
        .addOnSuccessListener { location: Location? ->
            if (location != null) {
                val latitudPlaza = -33.8078
                val longitudPlaza = -70.7417

                val distancia = calcularDistancia(
                    location.latitude,
                    location.longitude,
                    latitudPlaza,
                    longitudPlaza
                )

                val envio = calcularEnvio(monto, distancia)

                actualizarMensaje(
                    "Latitud actual: %.6f\nLongitud actual: %.6f\nDistancia: %.2f km\nCosto envío: %.0f pesos"
                        .format(
                            location.latitude,
                            location.longitude,
                            distancia,
                            envio
                        )
                )
            } else {
                actualizarMensaje("No se pudo obtener la ubicación actual.")
            }
        }
        .addOnFailureListener {
            actualizarMensaje("Ocurrió un error al obtener la ubicación.")
        }
}

@Composable
fun PantallaDistancia() {
    val contexto = LocalContext.current
    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(contexto)
    }

    var mensaje by remember {
        mutableStateOf("Presiona el botón para calcular la distancia")
    }

    val monto = 30000.0

    val lanzadorPermiso = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) {
            obtenerUbicacionYCalcular(
                fusedLocationClient = fusedLocationClient,
                monto = monto,
                actualizarMensaje = { mensaje = it }
            )
        } else {
            mensaje = "El permiso de ubicación fue rechazado."
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = mensaje)

            Button(
                onClick = {
                    val permisoConcedido =
                        ContextCompat.checkSelfPermission(
                            contexto,
                            Manifest.permission.ACCESS_FINE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED

                    if (permisoConcedido) {
                        obtenerUbicacionYCalcular(
                            fusedLocationClient = fusedLocationClient,
                            monto = monto,
                            actualizarMensaje = { mensaje = it }
                        )
                    } else {
                        lanzadorPermiso.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    }
                }
            ) {
                Text("Calcular distancia")
            }
        }
    }
}