package com.example.mimix.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hight_score_table")
data class HightScoreEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Int? = null,
    val hightScore: Int,
    val data: String
)