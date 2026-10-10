package ru.dedmos.fitnesstracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.Activity
@Dao
interface ActivityDao {

    @Transaction
    @Query("SELECT * FROM activities WHERE userId = :userId ORDER BY createdAt")
    fun getAllActivity(userId: Int): Flow<List<ActivityDbModel>>

    @Query("SELECT * FROM activities WHERE id = :id")
    suspend fun getActivity(id: Int): ActivityDbModel

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addActivity(activity: ActivityDbModel)


    @Query("UPDATE activities set comments = :comment WHERE id =:id ")
    suspend fun setComments(comment: String, id: Int)




}