package com.livia.semanacrud_basico.data.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.livia.semanacrud_basico.data.model.Instructor
import kotlinx.coroutines.flow.Flow

@Dao
interface InstructorDao {

    @Insert
    suspend fun insert(instructor: Instructor): Long

    @Query("SELECT * FROM instructor ORDER BY apellido ASC")
    fun getAllInstructors(): Flow<List<Instructor>>
}
