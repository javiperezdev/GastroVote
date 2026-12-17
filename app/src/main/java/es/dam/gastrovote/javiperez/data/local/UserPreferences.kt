package es.dam.gastrovote.javiperez.data.local

import android.content.Context
import androidx.core.content.edit

const val FILE_NAME = "user_preferences" // file from the device
const val KEY_USERNAME = "username"
const val KEY_NOTIFICATIONS = "notifications_enabled"

class UserPreferences(context: Context) {
    private val preferences = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    var username: String
        get() = preferences.getString(KEY_USERNAME, "").orEmpty()
        set(value) = preferences.edit { putString(KEY_USERNAME, value) }

    var notificationsEnabled: Boolean
        get() = preferences.getBoolean(KEY_NOTIFICATIONS, true)
        set(value) = preferences.edit { putBoolean(KEY_NOTIFICATIONS, value) }
}