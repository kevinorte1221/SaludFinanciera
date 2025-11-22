package com.example.saludfinanciera.Registro

import android.net.Uri
import android.provider.ContactsContract
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import com.example.saludfinanciera.R
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.saludfinanciera.model.Profile
import com.example.saludfinanciera.ui.theme.SaludFinancieraTheme
import coil.compose.AsyncImage
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults


@Composable
fun HomeScreen(
    profile: Profile,
    onLogoutClick: () -> Unit,
    onUpdateProfile: (String, Uri) -> Unit,
    onAddIngreso: () -> Unit,
    onAddGasto: () -> Unit,
    ingresosTotales: Double = 0.0,
    gastosTotales: Double = 0.0
) {
    var showBottomSheet by remember { mutableStateOf(false) }

    val balance = ingresosTotales - gastosTotales
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        // --- Header con foto + nombre ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = { showBottomSheet = true }) {
                AsyncImage(
                    model = profile.photoUri,
                    contentDescription = "",
                    modifier = Modifier.size(40.dp),
                    contentScale = ContentScale.Crop,
                    fallback = painterResource(id = R.drawable.ic_account)
                )
            }

            Column {
                Text(text = "Hola, ${profile.displayName}")
            }
        }

        Text(
            text = "Inicio",
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            modifier = Modifier.padding(start = 10.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // --- Resumen Financiero ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text("Resumen Financiero", fontWeight = FontWeight.Bold, fontSize = 20.sp)

                Spacer(modifier = Modifier.height(10.dp))

                Text("Ingresos: $${ingresosTotales}")
                Text("Gastos: $${gastosTotales}")
                Text("Balance: $${balance}", fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // --- Botones para agregar ingreso y gasto ---
        Button(
            onClick = onAddIngreso,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
        ) {
            Text("Añadir Ingreso")
        }

        Button(
            onClick = onAddGasto,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Añadir Gasto")
        }

        if (showBottomSheet) {
            BottomSheet(
                dismiss = { showBottomSheet = false },
                onUpdateProfile = onUpdateProfile,
                onLogoutClick = onLogoutClick
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "¿Por que es importante tener una salud financiera?",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier.padding(start = 10.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(text = "La relación entre las finanzas y el bienestar emocional ha sido ampliamente documentada. Autores como Dave Ramsey, conocido por \"La transformación total de su dinero\", destacan que las finanzas desorganizadas generan estrés, conflictos familiares y, en muchos casos, problemas de salud física. Ramsey propone la idea de \"vivir por debajo de tus posibilidades\" para evitar deudas y lograr estabilidad.\n" +
                "\n" +
                "Por otro lado, la psicóloga financiera Dr. Bárbara R. O’Neill, en sus investigaciones, afirma que quienes tienen una planificación financiera sólida experimentan menos ansiedad y más satisfacción personal.")
    }
}



