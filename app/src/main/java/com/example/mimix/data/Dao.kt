package com.example.mimix.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface Dao {
    @Insert
    suspend fun insertItems(hightScoreEntity: HightScoreEntity)

    @Query("SELECT * FROM hight_score_table ORDER BY hightScore DESC")
    fun getItems(): Flow<List<HightScoreEntity>>

    @Query("SELECT COUNT(*) FROM hight_score_table")
    suspend fun getRecordsCount(): Int

    @Query("SELECT MIN(hightScore) FROM hight_score_table")
    suspend fun getLowestScore(): Int?

    @Query("DELETE FROM hight_score_table WHERE hightScore = (SELECT MIN(hightScore) FROM hight_score_table)")
    suspend fun deleteLowestScore()
}