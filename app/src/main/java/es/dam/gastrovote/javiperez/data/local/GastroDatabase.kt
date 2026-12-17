package es.dam.gastrovote.javiperez.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import es.dam.gastrovote.javiperez.data.local.dao.AchievementDao
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.Review
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.data.local.dao.BarDao
import es.dam.gastrovote.javiperez.data.local.dao.ReviewDao

@Database(entities = [Bar::class, Review::class, Achievement::class], version = 5)
abstract class GastroDatabase : RoomDatabase() {
    abstract fun barDao(): BarDao
    abstract fun reviewDao(): ReviewDao
    abstract fun achievementDao(): AchievementDao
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