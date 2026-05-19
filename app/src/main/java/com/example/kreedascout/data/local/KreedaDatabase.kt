package com.example.kreedascout.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.kreedascout.data.local.dao.AthleteDao
import com.example.kreedascout.data.local.dao.TrialDao
import com.example.kreedascout.data.local.entity.AthleteEntity
import com.example.kreedascout.data.local.entity.TrialEntity

@Database(entities = [AthleteEntity::class, TrialEntity::class], version = 2, exportSchema = false)
abstract class KreedaDatabase : RoomDatabase() {

    abstract fun athleteDao(): AthleteDao
    abstract fun trialDao(): TrialDao

    companion object {
        @Volatile
        private var INSTANCE: KreedaDatabase? = null

        fun getDatabase(context: Context): KreedaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    KreedaDatabase::class.java,
                    "kreeda_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
