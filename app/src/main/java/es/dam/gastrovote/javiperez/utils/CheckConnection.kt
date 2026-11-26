package es.dam.gastrovote.javiperez.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

enum class ConnectionType {
    WIFI,
    MOBILE,
    NONE
}

internal fun getConnectionType(context: Context): ConnectionType {
    val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val capabilities = cm.getNetworkCapabilities(cm.activeNetwork) ?: return ConnectionType.NONE

    val thereIsInternet = capabilities.hasCapability(
        NetworkCapabilities.NET_CAPABILITY_INTERNET
    )

    if (!thereIsInternet) return ConnectionType.NONE

    return if (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
        ConnectionType.WIFI
    }
    else return ConnectionType.MOBILE
}