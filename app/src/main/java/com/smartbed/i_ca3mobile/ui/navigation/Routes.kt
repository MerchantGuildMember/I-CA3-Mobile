package com.smartbed.i_ca3mobile.ui.navigation

object Routes {
    const val LOGIN = "login"
    const val BEDS = "beds"
    const val DETAIL = "detail/{bedId}"

    fun detailRoute(bedId: String): String = "detail/$bedId"
}