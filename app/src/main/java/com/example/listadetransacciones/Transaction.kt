package com.example.listadetransacciones
import java.time.LocalDateTime

class Transaction (
    val description: String,
    val amount: Double,
    val dateTime: LocalDateTime
)