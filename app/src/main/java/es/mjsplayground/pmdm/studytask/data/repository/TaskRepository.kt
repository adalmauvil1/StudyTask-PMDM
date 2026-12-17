package es.mjsplayground.pmdm.studytask.data.repository

import es.mjsplayground.pmdm.studytask.data.model.StudyTask
import es.mjsplayground.pmdm.studytask.data.model.sampleTasks

class TaskRepository{
    private var tasks = sampleTasks()
    private var nextId = (tasks.maxOfOrNull { it.id } ?: 0L) + 1L
    fun getAll(): List<StudyTask> = tasks.toList()
    fun add(title: String, subject: String) {
        tasks = tasks + StudyTask(nextId++, title, subject)
    }
    fun toggle(id: Long) {
        tasks = tasks.map { if (it.id == id) it.copy(done = !it.done) else it }
    }
    fun delete(id: Long) { tasks = tasks.filter { it.id != id } }
}