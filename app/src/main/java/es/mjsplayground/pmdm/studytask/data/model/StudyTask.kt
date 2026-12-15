package es.mjsplayground.pmdm.studytask.data.model

data class StudyTask(val id: Long, val title: String, val subject: String, val done: Boolean = false)

fun sampleTasks(): List<StudyTask> = listOf(
    StudyTask(1, "Tarea 1", "Matemáticas", true),
    StudyTask(2, "Tarea 2", "SGEM", false)
)