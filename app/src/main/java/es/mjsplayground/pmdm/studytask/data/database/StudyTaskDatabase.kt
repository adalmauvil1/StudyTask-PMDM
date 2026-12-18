package es.mjsplayground.pmdm.studytask.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.mjsplayground.pmdm.studytask.data.dao.TaskDao
import es.mjsplayground.pmdm.studytask.data.model.StudyTask

@Database(entities = [StudyTask::class], version = 1)
abstract class StudyTaskDatabase: RoomDatabase(){
    abstract fun taskDao(): TaskDao

    companion object{
        @Volatile
        private var INSTANCE: StudyTaskDatabase? = null

        fun getDatabase(context: Context): StudyTaskDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    StudyTaskDatabase::class.java,
                    "studytask.db"
                ).build().also { INSTANCE = it }
            }
    }

}



