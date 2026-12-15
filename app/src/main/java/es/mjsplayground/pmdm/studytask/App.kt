package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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


@Composable
fun App(){
    var tasks by remember { mutableStateOf(sampleTasks()) }
    val nav = rememberNavController()
    Scaffold { padding ->
        NavHost(nav, startDestination = Home, modifier = Modifier.padding(16.dp)){
            composable<Home>{
                HomeScreen(
                    tasks,
                    onToggle = { task ->
                        tasks = tasks.map { if (it.id == task.id) it.copy(done = !it.done) else it }
                    },
                    onDelete = { task -> tasks = tasks.filter { (it.id != task.id) } },
                    onDetalle = { nav.navigate(Detail(it.id)) },
                    onNuevaTarea = { nav.navigate(NewTask) }

                )
            }
            composable<NewTask> {
                NewScreen(onBack = { nav.popBackStack() }, { task ->
                    tasks = tasks + task
                    nav.popBackStack()
                })
            }

            composable<Detail> { entry ->
                val id = entry.toRoute<Detail>().id
                DetailScreen(tasks.find { it.id == id }, onBack = { nav.popBackStack() })
            }
        }
    }
}