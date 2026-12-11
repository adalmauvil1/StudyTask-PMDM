package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(
    task: StudyTask,
    modifier: Modifier = Modifier,
    onToggle: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(task.title, style = MaterialTheme.typography.headlineMedium)
            Text(task.subject)
            Text(if (task.done) "Completada" else "Pendiente")
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = task.done, onCheckedChange = { onToggle() })
                Text(if (task.done) "Completada" else "Pendiente", Modifier.weight(1f))
                TextButton(onClick = onDelete) { Text("Eliminar") }
            }
        }
    }
}

@Composable
fun HomeScreen(
    tasks: List<StudyTask>,
    modifier: Modifier = Modifier,
    onToggle: (StudyTask) -> Unit = {},
    onDelete: (StudyTask) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Agenda", style = MaterialTheme.typography.headlineMedium)
        Text("Pendientes: ${tasks.count { !it.done }} · Completadas: ${tasks.count { it.done }}")
        if (tasks.isEmpty()) Text("No hay tareas")
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tasks, key = { it.id }) { task ->
                TaskCard(
                    task = task,
                    onToggle = { onToggle(task) },
                    onDelete = { onDelete(task) }
                )
            }
        }
    }
}