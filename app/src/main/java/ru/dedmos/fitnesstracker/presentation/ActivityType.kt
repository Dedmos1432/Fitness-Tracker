package ru.dedmos.fitnesstracker.presentation

enum class ActivityType(val type: String, val onActive: String = "") {

    RUN("Бег", "Бег"),
    BICYCLE("Велосипед", "На велосипеде")
}