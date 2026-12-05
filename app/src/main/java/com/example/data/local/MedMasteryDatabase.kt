package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        NotebookNoteEntity::class,
        VignetteEntity::class,
        VignetteAttemptEntity::class,
        AnkiCardEntity::class,
        TutorMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MedMasteryDatabase : RoomDatabase() {
    abstract fun notebookNoteDao(): NotebookNoteDao
    abstract fun vignetteDao(): VignetteDao
    abstract fun vignetteAttemptDao(): VignetteAttemptDao
    abstract fun ankiCardDao(): AnkiCardDao
    abstract fun tutorMessageDao(): TutorMessageDao

    companion object {
        @Volatile
        private var INSTANCE: MedMasteryDatabase? = null

        fun getInstance(context: Context): MedMasteryDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MedMasteryDatabase::class.java,
                    "med_mastery_pro.db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
