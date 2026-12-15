package es.mjsplayground.pmdm.studytask.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.mjsplayground.pmdm.studytask.data.model.StudyTask

@Composable
fun TaskCard(
    task: StudyTask,
    modifier: Modifier = Modifier,
    onToggle: () -> Unit = {},
    onDelete: () -> Unit = {},
    onDetalle: () -> Unit = {}
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(task.title, style = MaterialTheme.typography.headlineMedium)
            Text(task.subject)
            Text(if (task.done) "Completada" else "Pendiente")
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = task.done, onCheckedChange = { onToggle() })
                Text(if (task.done) "Completada" else "Pendiente", Modifier.weight(1f))
                Button(onDetalle) {Text("Detalle") }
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
    onDelete: (StudyTask) -> Unit = {},
    onDetalle: (StudyTask) -> Unit = {},
    onNuevaTarea: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Agenda", style = MaterialTheme.typography.headlineMedium)
        Text("Pendientes: ${tasks.count { !it.done }} · Completadas: ${tasks.count { it.done }}")
        Button(onClick = onNuevaTarea) { Text("Nueva tarea") }
        if (tasks.isEmpty()) Text("No hay tareas")
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tasks, key = { it.id }) { task ->
                TaskCard(
                    task = task,
                    onToggle = { onToggle(task) },
                    onDelete = { onDelete(task) },
                    onDetalle = { onDetalle(task)}
                )
            }
        }
    }
}

@Composable
fun DetailScreen(task: StudyTask?, onBack: () -> Unit){
    Column(Modifier.padding(16.dp)) {
        if (task == null) Text("Tarea no encontrada") else {
            Text(task.title)
            Text("Asignatura: ${task.subject}")
            Text(if (task.done) "Completada" else "Pendiente")
        }
        Button(onClick = onBack) { Text("Volver") }
    }
}

@Composable
fun NewScreen(
    onBack: () -> Unit,
    onSave: (StudyTask) -> Unit
) {
    var titulo by rememberSaveable() { mutableStateOf("") }
    var asignatura by rememberSaveable() { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = asignatura,
            onValueChange = { asignatura = it },
            label = { Text("Asignatura") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(onBack) { Text("Volver") }
        if (titulo.isEmpty() || asignatura.isEmpty()){

        } else {
            Button(onClick = {
                val nuevaTarea = StudyTask(
                    id = System.currentTimeMillis(),
                    title = titulo,
                    subject = asignatura,
                    done = false
                )
                onSave(nuevaTarea)
            }) {
                Text("Guardar")
            }
        }
    }
}