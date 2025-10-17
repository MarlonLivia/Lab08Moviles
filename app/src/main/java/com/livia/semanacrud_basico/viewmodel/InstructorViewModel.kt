package com.leon.semanacrud_basico.viewmodel


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.livia.semanacrud_basico.data.db.AppDatabase
import com.livia.semanacrud_basico.data.model.Instructor
import com.livia.semanacrud_basico.repository.InstructorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InstructorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: InstructorRepository

    // Estado observable con lista de instructores
    val instructors: StateFlow<List<Instructor>>

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)

        instructors = repository.getAll()
            .map { it } // en este ejemplo no transformamos, pero se puede filtrar/ordenar
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoHora: Double) {
        val inst = Instructor(
            apellido = apellido,
            nombre = nombre,
            horasDictadas = horas,
            pagoPorHora = pagoHora
        )

        viewModelScope.launch {
            repository.insert(inst)
        }
    }
}
