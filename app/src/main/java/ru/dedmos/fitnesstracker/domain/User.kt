package ru.dedmos.fitnesstracker.domain

data class User(
    val id: Int = 0,
    val login: String,
    val name: String,
    val password: String,
    val male: Male,
)
