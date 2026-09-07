package ru.dedmos.fitnesstracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addUser(user: UserDbModel)

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): UserDbModel

    @Query("SELECT * FROM users WHERE login = :login")
    suspend fun getUserByLogin(login: String): UserDbModel?

    @Query("SELECT * FROM users WHERE login = :login AND password = :password")
    suspend fun login(
        login: String,
        password: String
    ): UserDbModel?
}