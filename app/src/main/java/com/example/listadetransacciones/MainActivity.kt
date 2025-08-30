package com.example.listadetransacciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TransactionList(transactions = listOf(
                        Transaction("Sueldo mensual", 1500.0, LocalDateTime.of(2025, 8, 28, 9, 0)),
                        Transaction("Compra supermercado", -120.5, LocalDateTime.of(2025, 8, 27, 15, 30)),
                        Transaction("Venta de bicicleta", 250.0, LocalDateTime.of(2025, 8, 25, 10, 45)),
                        Transaction("Cena restaurante", -45.0, LocalDateTime.of(2025, 8, 24, 20, 0)),
                        Transaction("Recarga celular", -10.0, LocalDateTime.of(2025, 8, 23, 18, 15))
                    ))
                }
            }
        }
    }
}
@Composable
fun TransactionItem(transaction: Transaction) {
    val amountColor = if (transaction.amount < 0) Color.Red else Color(0xFF2E7D32) // Verde oscuro

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Fila con descripción e importe alineados
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = transaction.description,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Text(
                    text = if (transaction.amount < 0) "-S/${abs(transaction.amount)}" else "S/${transaction.amount}",
                    color = amountColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = transaction.dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}


@Composable
fun TransactionList(transactions: List<Transaction>) {
    LazyColumn {
        items(transactions) { transaction ->
            TransactionItem(transaction = transaction)
        }
    }
}
