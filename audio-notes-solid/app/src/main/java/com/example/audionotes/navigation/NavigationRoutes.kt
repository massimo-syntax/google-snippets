package com.example.audionotes.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface NavigationRoute : NavKey {
    @Serializable
    data object Audnotes : NavigationRoute

    @Serializable
    data class CreateAudnote(
        val recordingPath: String,
        val duration: Long,
        val amplitudes: String
    ) : NavigationRoute
}

typealias NavigationRoutes = NavigationRoute
