package com.example.audionotes.audionotes.presentation.util

import com.example.audionotes.audionotes.domain.recording.RecordingDetails
import com.example.audionotes.navigation.NavigationRoute
import kotlin.time.Duration.Companion.milliseconds

fun RecordingDetails.toCreateAudnoteRoute(): NavigationRoute.CreateAudnote {
    return NavigationRoute.CreateAudnote(
        recordingPath = this.filePath ?: throw IllegalArgumentException(
            "Recording path can't be null."
        ),
        duration = this.duration.inWholeMilliseconds,
        amplitudes = this.amplitudes.joinToString(";")
    )
}


fun NavigationRoute.CreateAudnote.toRecordingDetails(): RecordingDetails {
    return RecordingDetails(
        duration = this.duration.milliseconds,
        amplitudes = this.amplitudes.split(";").map { it.toFloat() },
        filePath = recordingPath
    )
}
