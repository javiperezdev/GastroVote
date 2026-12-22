package es.dam.gastrovote.javiperez.utils

import java.text.DateFormat
import java.util.Date

fun millisToDateString(millis: Long): String {
    return DateFormat.getDateInstance(DateFormat.SHORT).format(Date(millis))
}