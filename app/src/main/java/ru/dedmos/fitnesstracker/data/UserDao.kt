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
    @Query("UPDATE users SET login = :login WHERE id = :id")
    suspend fun setLogin(login: String, id: Int)
    @Query("UPDATE users SET name = :name WHERE id = :id")
    suspend fun setNickname(name: String,id: Int)
    @Query("SELECT login FROM users")
    suspend fun getAllLogins(): List<String>
    @Query("UPDATE users SET password = :password WHERE id = :id")
    suspend fun setPassword(password: String, id: Int)

}