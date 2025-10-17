package com.livia.semanacrud_basico.repository


import com.livia.semanacrud_basico.data.dao.InstructorDao
import com.livia.semanacrud_basico.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {

    suspend fun insert(instructor: Instructor): Long {
        return dao.insert(instructor)
    }

    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()
}
