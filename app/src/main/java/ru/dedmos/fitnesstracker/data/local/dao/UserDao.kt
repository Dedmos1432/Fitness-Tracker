package ru.dedmos.fitnesstracker.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.dedmos.fitnesstracker.data.local.entity.UserDbModel

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addUser(user: UserDbModel)

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): UserDbModel?

    @Query("SELECT * FROM users WHERE login = :login")
    suspend fun getUserByLogin(login: String): UserDbModel?

    @Query("UPDATE users SET login = :login WHERE id = :id")
    suspend fun updateLogin(login: String, id: Int)

    @Query("UPDATE users SET name = :name WHERE id = :id")
    suspend fun updateName(name: String, id: Int)

    @Query("UPDATE users SET password = :password WHERE id = :id")
    suspend fun updatePassword(password: String, id: Int)
}
