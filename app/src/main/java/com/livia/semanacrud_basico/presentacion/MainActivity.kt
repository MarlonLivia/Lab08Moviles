package com.livia.semanacrud_basico.presentacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.leon.semanacrud_basico.viewmodel.InstructorViewModel
import com.livia.semanacrud_basico.presentacion.screens.InstructorFormScreen
import com.livia.semanacrud_basico.ui.theme.SemanaCrud_basicoTheme
import androidx.activity.viewModels
import com.livia.semanacrud_basico.presentacion.screens.InstructorListScreen

class MainActivity : ComponentActivity() {

    private val viewModel: InstructorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column (modifier = Modifier.padding(8.dp)){
                        InstructorFormScreen(onSave = {apellido, nombre, horas, pago ->
                            viewModel.insertInstructor(apellido,nombre,horas,pago)
                        })
                        InstructorListScreen(viewModel = viewModel )

                    }

                }
            }


        }
    }
}