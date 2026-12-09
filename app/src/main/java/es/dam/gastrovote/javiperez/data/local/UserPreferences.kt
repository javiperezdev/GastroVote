package es.dam.gastrovote.javiperez.data.local

import android.content.Context
import androidx.core.content.edit

const val FILE_NAME = "user_preferences" // file from the device
const val KEY_USERNAME = "username"
const val KEY_NOTIFICATIONS = "notifications_enabled"
const val KEY_REVIEWED_BARS = "reviewed_bars"
const val KEY_FAVOURITE_BARS = "favourite_bars"


class UserPreferences(context: Context) {
    private val preferences = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    var username: String
        get() = preferences.getString(KEY_USERNAME, "").orEmpty()
        set(value) = preferences.edit { putString(KEY_USERNAME, value) }

    var notificationsEnabled: Boolean
        get() = preferences.getBoolean(KEY_NOTIFICATIONS, true)
        set(value) = preferences.edit { putBoolean(KEY_NOTIFICATIONS, value) }

    var reviewedBars: Set<Int>
        get() = ids(KEY_REVIEWED_BARS)
        set(value) = preferences.edit { putStringSet(KEY_REVIEWED_BARS, value.toIds()) }

    var favouriteBars: Set<Int>
        get() = ids(KEY_FAVOURITE_BARS)
        set(value) = preferences.edit { putStringSet(KEY_FAVOURITE_BARS, value.toIds()) }

    // function needed to transform the ids from the file to be used inside our app
    private fun ids(key: String): Set<Int> =
        preferences.getStringSet(key, emptySet<String>()).orEmpty()
            .mapNotNull(String::toIntOrNull)
            .toSet()

    // function needed to save the ids from the business in the app inside the file
    private fun Set<Int>.toIds(): Set<String> = map(Int::toString).toSet()
}
