package com.example.audionotes.audionotes.presentation.create_audionote

import com.example.audionotes.audionotes.presentation.audnotes.models.PlaybackState
import com.example.audionotes.audionotes.presentation.model.MoodsConfig
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable
import kotlin.time.Duration

data class CreateAudioNoteState(
    val titleText: String = "",
    val addTopicText: String = "",
    val topics: List<String> = listOf("scrotissimo"),//emptyList(),
    val noteText: String = "",
    val showMoodSelector: Boolean = true,
    // default selected mood in the bottom sheet
    val selectedMood: MoodsConfig = MoodsConfig.NEUTRAL,
    val showTopicSuggestions: Boolean = false,
    // the given mood, initially unselected
    val mood: MoodsConfig? = null,
    val searchResults: List<Selectable<String>> = emptyList(),
    // the topic at the bottom of teh dropdown, while typing, not yet already present (in db)
    val showCreateTopicOption: Boolean = false,
    val canSaveEcho: Boolean = false,
    val playbackAmplitudes: List<Float> = List(32) { 0.3f},
    val playbackTotalDuration: Duration = Duration.ZERO,
    val playbackState: PlaybackState = PlaybackState.STOPPED,
    val durationPlayed: Duration = Duration.ZERO,
    val showConfirmLeaveDialog: Boolean = false
) {
    val durationPlayedRatio = (durationPlayed / playbackTotalDuration).toFloat()
}