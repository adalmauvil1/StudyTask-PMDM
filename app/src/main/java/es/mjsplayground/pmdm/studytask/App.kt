package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier


@Composable
fun App(){
    var tasks by remember { mutableStateOf(sampleTasks()) }
    Scaffold { padding ->
        Box(Modifier.padding(padding)) {
            HomeScreen(
                tasks = tasks,
                onToggle = { task ->
                    tasks = tasks.map { if (it.id == task.id) it.copy(done = !it.done) else it }
                },
                onDelete = { task ->
                    tasks = tasks.filter { it.id != task.id }
                }
            )
        }
    }
}