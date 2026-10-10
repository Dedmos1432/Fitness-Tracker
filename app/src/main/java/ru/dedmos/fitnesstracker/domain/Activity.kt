package ru.dedmos.fitnesstracker.domain

data class Activity(
    val userId: Int,
    val id: Int,
    val distant: Double,
    val timer: Long,
    val start: String,
    val finish: String,
    val createdAt: Long,
    val type: ActivityType,
    val comments: String = ""
)