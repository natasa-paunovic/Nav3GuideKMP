package com.android.nav3guide.navigation


import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route: NavKey {

    @Serializable
    data object TodoList: Route, NavKey

    @Serializable
    data class TodoDetail(val todo: String): Route, NavKey

    @Serializable
    data object Settings: Route, NavKey

    @Serializable
    data object TodoFavourites: Route

    @Serializable
    data object ChangeSetting: Route
}