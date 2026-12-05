package com.example.audionotes.audionotes.presentation.previews

import com.example.audionotes.audionotes.presentation.audnotes.models.PlaybackState
import com.example.audionotes.audionotes.presentation.model.AudNoteUi
import com.example.audionotes.audionotes.presentation.model.MoodsConfig
import java.time.Instant
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

data object PreviewModels {

    val audnoteUi = AudNoteUi(
        id = 0,
        title = "My audio memo",
        mood = MoodsConfig.STRESSED,
        recordedAt = Instant.now(),
        note = (1..50).map { "Hello" }.joinToString(" "),
        topics = listOf("Love", "Work"),
        amplitudes = (1..30).map { Random.nextFloat() },
        playbackTotalDuration = 250.seconds,
        playbackCurrentDuration = 120.seconds,
        playbackState = PlaybackState.PAUSED
    )
}