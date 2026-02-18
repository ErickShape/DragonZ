package com.erick.dragonz.utils

object Screens{
    const val HOME = "Home"
    const val DETAIL_ROUTE = "detail/{characterId}"
    const val VERSUS = "Versus"
    const val CREDITS = "Credits"
    fun createDetailRoute(id: Int) = "detail/$id"
}