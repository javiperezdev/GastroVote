package es.dam.gastrovote.javiperez.domain

fun unlockedAchievementIds(distinctBars: Int, favourites: Int, totalBars: Int): List<Int> = buildList {
    if (distinctBars >= 1) add(1)
    if (distinctBars >= 3) add(2)
    if (favourites >= 3) add(3)
    if (totalBars > 0 && distinctBars >= totalBars) add(4)
}
