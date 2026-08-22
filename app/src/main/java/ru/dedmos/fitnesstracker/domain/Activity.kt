package ru.dedmos.fitnesstracker.domain

data class Activity(
    val id: Int,
    val distant: Long,
    val timer: Long,
    val start: Long,
    val finish: Long,
    val createdAt: Long,
    val type: String,
    val comments: List<String>
)
