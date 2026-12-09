package es.dam.gastrovote.javiperez.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.data.local.dao.BarDao

@Database(entities = [Bar::class], version = 1)
abstract class GastroDatabase : RoomDatabase() {
    abstract fun barDao(): BarDao
    companion object {
        @Volatile
        private var instancia: GastroDatabase? = null
        fun getInstance(context: Context): GastroDatabase {
            return instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    GastroDatabase::class.java,
                    "gastroDatabase"
                ).build().also { instancia = it }
            }
        }
    }
}