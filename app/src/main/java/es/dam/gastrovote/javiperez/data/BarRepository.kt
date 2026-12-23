package es.dam.gastrovote.javiperez.data

import android.content.Context
import androidx.room.withTransaction
import es.dam.gastrovote.javiperez.data.local.GastroDatabase
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.BarWithReviews
import kotlinx.coroutines.flow.Flow
import es.dam.gastrovote.javiperez.utils.getJsonBars

class BarRepository(context: Context) {
    private val appContext = context.applicationContext
    private val database = GastroDatabase.getInstance(appContext)
    private val dao = database.barDao()

    // Flow is synchronous, we use the coroutine in the .collect in the viewModel
    // So functions with Flow should not have "suspend"
    fun getBars(): Flow<List<Bar>> = dao.getBars()
    fun getBarsWithReviews(): Flow<List<BarWithReviews>> = dao.getBarsWithReviews()
    fun getBarById(id: Int): Flow<BarWithReviews?> = dao.getBarById(id)
    suspend fun getBarsCount(): Int = dao.countBars()
    suspend fun updateFavourite(id: Int, isFavourite: Boolean) = dao.updateFavourite(id, isFavourite)

    fun getFavouriteBars(): Flow<List<Bar>> = dao.getFavouriteBars()

    suspend fun loadBars(context: Context) {
        database.withTransaction {
            if (dao.countBars() == 0) {
                val bars = getJsonBars(context)
                dao.insertBars(bars)
            }
        }
    }
}