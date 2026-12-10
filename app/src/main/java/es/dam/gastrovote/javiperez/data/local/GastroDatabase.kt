package es.dam.gastrovote.javiperez.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.data.local.dao.BarDao

@Database(entities = [Bar::class], version = 2)
abstract class GastroDatabase : RoomDatabase() {
    abstract fun barDao(): BarDao
    companion object {
        @Volatile
        private var instance: GastroDatabase? = null
        fun getInstance(context: Context): GastroDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    GastroDatabase::class.java,
                    "gastroDatabase"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build().also { instance = it }
            }
        }
    }
}