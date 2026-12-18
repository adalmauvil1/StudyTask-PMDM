package es.mjsplayground.pmdm.studytask.ui.viewModel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.mjsplayground.pmdm.studytask.data.database.StudyTaskDatabase
import es.mjsplayground.pmdm.studytask.data.model.StudyTask
import es.mjsplayground.pmdm.studytask.data.repository.RoomTaskRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RoomTaskUiState(
    val tasks: List<StudyTask> = emptyList(),
    val isLoading: Boolean = true,
    val readError: String? = null,
    val isSaving: Boolean = false,
    val saveCompleted: Boolean = false,
    val writeError: String? = null
)

class RoomTaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = StudyTaskDatabase.getDatabase(application.applicationContext).taskDao()
    private val roomTaskRepository = RoomTaskRepository(dao)

    private val state = MutableStateFlow(RoomTaskUiState())
    val stateRead: StateFlow<RoomTaskUiState> = state.asStateFlow()

    private suspend fun refresh() {
        state.update { it.copy(tasks = roomTaskRepository.observeAll() as List<StudyTask>) }
    }


    fun add(title: String, subject: String): Boolean {
        if (title.isBlank() || subject.isBlank()) {
            state.update { it.copy(writeError = "Título y asignatura son obligatorios") }
            return false
        }
        if (state.value.isSaving) return false

        state.update { it.copy(isSaving = true, saveCompleted = false, writeError = null) }

        viewModelScope.launch {
            try {
                roomTaskRepository.add(title.trim(), subject.trim())
                state.update { it.copy(isSaving = false, saveCompleted = true) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state.update {
                    it.copy(
                        isSaving = false,
                        saveCompleted = false,
                        writeError = "No se pudo guardar"
                    )
                }
            }
        }
        return true
    }

    fun toggle(id: Long, done: Boolean) {
        if (state.value.isSaving) return
        state.update { it.copy(isSaving = true, saveCompleted = false, writeError = null) }

        viewModelScope.launch {
            try {
                roomTaskRepository.toggle(id, done)
                state.update { it.copy(isSaving = false, saveCompleted = true) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state.update {
                    it.copy(
                        isSaving = false,
                        saveCompleted = false,
                        writeError = "No se pudo cambiar"
                    )
                }
            }
        }
    }

    fun delete(id: Long) {
        if (state.value.isSaving) return
        state.update { it.copy(isSaving = true, saveCompleted = false, writeError = null) }

        viewModelScope.launch {
            try {
                roomTaskRepository.delete(id)
                state.update { it.copy(isSaving = false, saveCompleted = true) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                state.update {
                    it.copy(
                        isSaving = false,
                        saveCompleted = false,
                        writeError = "No se pudo eliminar"
                    )
                }
            }
        }
    }

    fun consumeSaveCompleted() {
        state.update { it.copy(saveCompleted = false) }
    }

    fun clearWriteError() {
        state.update { it.copy(writeError = null) }
    }


    init {
        viewModelScope.launch {
            roomTaskRepository.observeAll()
                .catch { error ->
                    Log.e("StudyTask", "Error de lectura", error)
                    state.update {
                        it.copy(isLoading = false,
                            readError = "No se pudieron leer las tareas.")
                    }
                }
                .collect { tasks ->
                    state.update {
                        it.copy(tasks = tasks, isLoading = false, readError = null)
                    }
                }
            }
        }
    }