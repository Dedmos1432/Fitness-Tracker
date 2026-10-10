package ru.dedmos.fitnesstracker.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.data.local.entity.ActivityDbModel

@Dao
interface ActivityDao {

    @Query("SELECT * FROM activities WHERE userId = :userId ORDER BY createdAt DESC")
    fun observeActivities(userId: Int): Flow<List<ActivityDbModel>>

    @Query("SELECT * FROM activities WHERE id = :id")
    suspend fun getActivity(id: Int): ActivityDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addActivity(activity: ActivityDbModel)

    @Query("UPDATE activities SET comments = :comment WHERE id = :id")
    suspend fun setComment(comment: String, id: Int)
}
