package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TrainingDao {
    @Insert
    suspend fun addTrainingProgram(program: TrainingProgram)

    @Query("SELECT * FROM training_programs ORDER BY title ASC")
    fun getAllTrainingPrograms(): Flow<List<TrainingProgram>>
}
