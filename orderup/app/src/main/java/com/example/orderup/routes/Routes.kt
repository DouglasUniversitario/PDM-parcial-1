package com.example.orderup.routes

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey{

    @Serializable
    data object Menu : Routes()
    @Serializable
    data class Detail (
        val id:String
    ) : Routes()

}