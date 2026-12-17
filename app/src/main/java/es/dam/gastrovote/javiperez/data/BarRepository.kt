package es.dam.gastrovote.javiperez.data

import android.content.Context
import es.dam.gastrovote.javiperez.data.local.GastroDatabase
import es.dam.gastrovote.javiperez.domain.model.Bar
import kotlinx.coroutines.flow.Flow
import es.dam.gastrovote.javiperez.utils.getJsonBars

class BarRepository(context: Context) {
    private val dao = GastroDatabase.getInstance(context).barDao()

    // Flow is synchronous, we use the coroutine in the .collect in the viewModel
    // So functions with Flow should not have "suspend"
    fun getBars(): Flow<List<Bar>> = dao.getBars()
    fun getBarById(id: Int): Flow<Bar?> = dao.getBarById(id)
    suspend fun getBarsCount(): Int = dao.countBars()
    suspend fun updateFavourite(id: Int, isFavourite: Boolean) = dao.updateFavourite(id, isFavourite)

    suspend fun loadBars(context: Context) {
        if (dao.countBars() == 0) {
            val bars = getJsonBars(context)
            dao.insertBars(bars)
        }
    }
}