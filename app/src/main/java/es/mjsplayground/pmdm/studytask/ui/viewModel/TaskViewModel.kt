package es.mjsplayground.pmdm.studytask.ui.viewModel

import androidx.lifecycle.ViewModel
import es.mjsplayground.pmdm.studytask.data.model.StudyTask
import es.mjsplayground.pmdm.studytask.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TasksUiState(val tasks: List<StudyTask> = emptyList())

class TasksViewModel : ViewModel() {
    private val repository = TaskRepository()
    private val _uiState = MutableStateFlow(TasksUiState(repository.getAll()))
    val uiState = _uiState.asStateFlow()

    private fun refresh() {
        _uiState.update { it.copy(tasks = repository.getAll()) }
    }
    fun add(title: String, subject: String): Boolean {
        if (title.isBlank() || subject.isBlank()) return false
        repository.add(title.trim(), subject.trim())
        refresh()
        return true
    }
    fun toggle(id: Long) { repository.toggle(id); refresh() }
    fun delete(id: Long) { repository.delete(id); refresh() }
}