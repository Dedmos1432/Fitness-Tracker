package ru.dedmos.fitnesstracker.data

import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.User


fun ActivityDbModel.toEntity() : Activity{
    return Activity(
        id = id,
        distant = distant,
        timer = timer,
        start = start,
        finish = finish,
        createdAt = createdAt,
        comments = comments,
        type = type
    )
}

fun Activity.toDbModel(): ActivityDbModel{
    return ActivityDbModel(
        id = id,
        distant = distant,
        timer = timer,
        start = start,
        finish = finish,
        createdAt = createdAt,
        comments = comments,
        type = type
    )

}

fun List<ActivityDbModel>.toEntity(): List<Activity> {
    return this.map {
        it.toEntity()
    }

}

fun List<Activity>.toDbModel(): List<ActivityDbModel> {
    return this.map {
        it.toDbModel()
    }
}


fun User.toEntity(): UserDbModel {
    return UserDbModel(
        id = id,
        login = login,
        name = name,
        password = password,
        male = male,
        active = active,
    )
}

fun UserDbModel.toDbModel(): User{
    return User(
        id = id,
        login = login,
        name = name,
        password = password,
        male = male,
        active = active
    )

}