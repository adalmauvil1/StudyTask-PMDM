package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import es.mjsplayground.pmdm.studytask.data.model.sampleTasks
import es.mjsplayground.pmdm.studytask.ui.navigation.Detail
import es.mjsplayground.pmdm.studytask.ui.navigation.Home
import es.mjsplayground.pmdm.studytask.ui.navigation.NewTask
import es.mjsplayground.pmdm.studytask.ui.screens.DetailScreen
import es.mjsplayground.pmdm.studytask.ui.screens.HomeScreen
import es.mjsplayground.pmdm.studytask.ui.screens.NewScreen
import es.mjsplayground.pmdm.studytask.ui.viewModel.TasksViewModel
import kotlinx.serialization.Serializable

@kotlinx.serialization.Serializable
object Home
@kotlinx.serialization.Serializable
object NewTask
@Serializable
data class Detail(val id: String)
@Composable
fun App(vm: TasksViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val tasks = state.tasks
    val nav = rememberNavController()

    Scaffold { padding ->
        NavHost(nav, startDestination = Home, modifier = Modifier.padding(padding)) {
            composable<Home> {
                HomeScreen(
                    tasks = tasks,
                    onToggle = { task -> vm.toggle(task.id) },
                    onDelete = { task -> vm.delete(task.id) },
                    onNuevaTarea = { nav.navigate(NewTask) },
                    onDetalle = { task -> nav.navigate(Detail(task.id)) }
                )
            }
            composable<NewTask> {
                NewScreen(
                    onSave = { nuevaTarea ->
                        if (vm.add(nuevaTarea.title, nuevaTarea.subject)) {
                            nav.popBackStack()
                        }
                    },
                    onBack = { nav.popBackStack() }
                )
            }
            composable<Detail> { entry ->
                val id = entry.toRoute<Detail>().id
                DetailScreen(
                    task = tasks.find { it.id == id },
                    onBack = { nav.popBackStack() }
                )
            }
        }
    }
}
