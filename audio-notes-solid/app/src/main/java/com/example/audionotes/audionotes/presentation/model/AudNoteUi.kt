package com.example.audionotes.audionotes.presentation.model

import com.example.audionotes.audionotes.presentation.audnotes.models.PlaybackState
import com.example.audionotes.audionotes.presentation.util.toReadableTime
import java.time.Instant as JavaInstant
import kotlin.time.Duration

data class AudNoteUi(
    val id: Int,
    val title: String,
    val mood: MoodsConfig,
    val recordedAt: JavaInstant,
    val note: String?,
    val topics: List<String>,
    val amplitudes: List<Float>,
    val playbackTotalDuration: Duration,
    val playbackCurrentDuration: Duration = Duration.ZERO,
    val playbackState: PlaybackState = PlaybackState.STOPPED
) {
    val formattedRecordedAt = recordedAt.toReadableTime()
    val playbackRatio = (playbackCurrentDuration / playbackTotalDuration).toFloat()
}