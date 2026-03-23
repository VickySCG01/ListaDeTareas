package com.santacruz.listadetareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.room.Room
import com.santacruz.listadetareas.data.AppDatabase
import com.santacruz.listadetareas.data.TaskViewModel
import com.santacruz.listadetareas.data.TaskViewModelFactory
import com.santacruz.listadetareas.data.repository.TaskRepositoryImpl
import com.santacruz.listadetareas.ui.theme.ListaDeTareasTheme
import com.santacruz.listadetareas.ui.theme.TaskApp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {
    private val db by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "tasks_db"
        ).build()
    }

    private val repository by lazy { TaskRepositoryImpl(db.taskDao()) }

    private val viewModel: TaskViewModel by viewModels {
        TaskViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ListaDeTareasTheme {
                TaskApp(viewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPrevia() {
    ListaDeTareasTheme {
        Text("Vista previa")
    }
}