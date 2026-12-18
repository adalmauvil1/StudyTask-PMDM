package es.mjsplayground.pmdm.studytask.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import es.mjsplayground.pmdm.studytask.data.model.StudyTask
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao{

    @Query("SELECT * FROM tasks ORDER BY id ASC")
     fun observeAll(): Flow<List<StudyTask>>

     @Upsert
      fun insert(tasks: StudyTask): Long

     @Query("UPDATE tasks SET done = :done WHERE id = :id ")
      fun toggle(id: Long, done: Boolean)

     @Query("DELETE FROM tasks WHERE id = :id")
      fun deleteById(id: Long)

}