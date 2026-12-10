package es.dam.gastrovote.javiperez.utils

import android.content.Context
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.Tapa
import org.json.JSONArray

internal fun getJsonBars(context: Context): List<Bar> {
    val texto = context.assets.open("bars.json").bufferedReader().use { it.readText() }
    val array = JSONArray(texto)
    return (0 until array.length()).map { i ->
        val o = array.getJSONObject(i)
        val tapaObj = o.getJSONObject("tapa")
        Bar(
            id = o.getInt("id"),
            name = o.getString("name"),
            tapa = Tapa(
                tapaId = tapaObj.getInt("id"),
                tapaName = tapaObj.getString("name"),
                description = tapaObj.getString("description"),
                price = tapaObj.getDouble("price"),
                rating = tapaObj.getInt("rating"),
            ),
            phone = o.getString("phone"),
            address = o.getString("address"),
            web = o.getString("web")
        )
    }
}