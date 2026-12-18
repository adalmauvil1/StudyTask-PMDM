package es.mjsplayground.pmdm.studytask.data.repository

import es.mjsplayground.pmdm.studytask.data.dao.TaskDao
import es.mjsplayground.pmdm.studytask.data.model.StudyTask
import kotlinx.coroutines.flow.Flow
import javax.security.auth.Subject

class RoomTaskRepository(private val taskDao: TaskDao){

    suspend fun observeAll(): Flow<List<StudyTask>> = taskDao.observeAll()

    suspend fun add(title: String, subject: String){
        taskDao.insert(StudyTask(title = title, subject =  subject))
    }

    suspend fun toggle(id: Long, boolean: Boolean){
        taskDao.toggle(id, boolean)
    }

    suspend fun delete(id: Long){
        taskDao.deleteById(id)
    }

}
