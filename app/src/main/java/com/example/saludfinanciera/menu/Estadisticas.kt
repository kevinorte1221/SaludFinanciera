package com.example.saludfinanciera.menu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.bytebeats.views.charts.bar.BarChart
import me.bytebeats.views.charts.bar.BarChartData
import me.bytebeats.views.charts.pie.PieChart
import me.bytebeats.views.charts.pie.PieChartData

@Composable
fun EstadisticasScreen(
    ingresosTotales: Double,
    gastosTotales: Double,
    ingresos: List<Double>,
    gastos: List<Double>
) {
    val totalIngresos = ingresosTotales
    val totalGastos = gastosTotales
    val total = totalIngresos + totalGastos

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Estadísticas",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // -----------------------------
        // 🔵 GRAFICO CIRCULAR (PIE)
        // -----------------------------
        if (total > 0) {
            val pieData = listOf(
                PieChartData.Slice(
                    value = totalIngresos.toFloat(),
                    color = Color(0xFF4CAF50) // verde ingresos
                ),
                PieChartData.Slice(
                    value = totalGastos.toFloat(),
                    color = Color(0xFFF44336) // rojo gastos
                )
            )

            PieChart(
                pieChartData = PieChartData(slices = pieData),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // -----------------------------
        // 📊 GRAFICO DE BARRAS (INGRESOS)
        // -----------------------------
        Text(
            text = "Ingresos registrados",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (ingresos.isEmpty()) {
            Text("No hay ingresos registrados", color = Color.Gray)
        } else {
            val barDataIngresos = ingresos.mapIndexed { index, value ->
                BarChartData.Bar(
                    label = "Ingreso ${index + 1}",
                    value = value.toFloat(),
                    color = Color(0xFF2196F3)
                )
            }

            BarChart(
                barChartData = BarChartData(bars = barDataIngresos),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )
        }


        Spacer(modifier = Modifier.height(40.dp))

        // -----------------------------
        // 📊 GRAFICO DE BARRAS (GASTOS)
        // -----------------------------
        Text("Gastos registrados", fontSize = 20.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(10.dp))

        if (gastos.isEmpty()) {
            Text("No hay gastos registrados", color = Color.Gray)
        } else {
            val barDataGastos = gastos.mapIndexed { index, value ->
                BarChartData.Bar(
                    label = "Gasto ${index + 1}",
                    value = value.toFloat(),
                    color = Color(0xFFFF9800)
                )
            }

            BarChart(
                barChartData = BarChartData(bars = barDataGastos),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)

            )
        }
    }
}
