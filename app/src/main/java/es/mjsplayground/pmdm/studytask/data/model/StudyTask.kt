package es.mjsplayground.pmdm.studytask.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val subject: String,
    val done: Boolean = false
)

fun sampleTasks(): List<StudyTask> = listOf(
    StudyTask(1, "Repasar Kotlin", "PMDM"),
    StudyTask(2, "Practicar SQL", "ACDA", true)
)