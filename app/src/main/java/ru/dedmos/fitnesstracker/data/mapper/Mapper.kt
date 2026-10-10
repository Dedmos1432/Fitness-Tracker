package ru.dedmos.fitnesstracker.data.mapper

import ru.dedmos.fitnesstracker.data.local.entity.ActivityDbModel
import ru.dedmos.fitnesstracker.data.local.entity.UserDbModel
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.User

fun ActivityDbModel.toDomain(): Activity = Activity(
    userId = userId,
    id = id,
    distant = distant,
    timer = timer,
    start = start,
    finish = finish,
    createdAt = createdAt,
    type = type,
    comments = comments
)

fun Activity.toDbModel(): ActivityDbModel = ActivityDbModel(
    id = id,
    userId = userId,
    distant = distant,
    timer = timer,
    start = start,
    finish = finish,
    createdAt = createdAt,
    type = type,
    comments = comments
)

fun List<ActivityDbModel>.toDomain(): List<Activity> = map { it.toDomain() }

fun UserDbModel.toDomain(): User = User(
    id = id,
    login = login,
    name = name,
    password = password,
    male = male
)

fun User.toDbModel(): UserDbModel = UserDbModel(
    id = id,
    login = login,
    name = name,
    password = password,
    male = male
)
