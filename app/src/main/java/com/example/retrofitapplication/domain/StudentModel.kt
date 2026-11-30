package com.example.retrofitapplication.domain

data class StudentModel(
    val id: Int? = null,
    val title: String,
    val body: String,
    val userId: Int = 1 // Техническое поле для сервера
)
