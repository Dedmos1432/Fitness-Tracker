package ru.dedmos.fitnesstracker.domain

data class User(
    val id: Int,
    val login: String,
    val name: String,
    val password: String,
    val male: Male,
    val active: Boolean = false
)
