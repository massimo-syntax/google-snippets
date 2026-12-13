package com.example.audionotes.audionotes.presentation.audnotes

import com.example.audionotes.R
import com.example.audionotes.audionotes.presentation.audnotes.models.AudioCaptureMethod
import com.example.audionotes.audionotes.presentation.audnotes.models.AudnoteFilterChip
import com.example.audionotes.audionotes.presentation.audnotes.models.DaySection
import com.example.audionotes.audionotes.presentation.audnotes.models.MoodChipContent
import com.example.audionotes.audionotes.presentation.audnotes.models.RecordingState
import com.example.audionotes.audionotes.presentation.model.AudNoteUi
import com.example.audionotes.audionotes.presentation.model.MoodsConfig
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable.Companion.asUnselectedItems
import com.example.audionotes.core.utils.UiText
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.time.Duration

data class AudnotesState(
    val audnotes: Map<UiText, List<AudNoteUi>> = emptyMap(),
    val hasAudnotesRecorded: Boolean = false,
    val hasActiveTopicFilters: Boolean = false,
    val hasActiveMoodFilters: Boolean = false,
    val isLoadingData: Boolean = false,
    val currentCaptureMethod: AudioCaptureMethod? = null,
    val recordingElapsedDuration: Duration = Duration.ZERO,
    val moods: List<Selectable<MoodsConfig>> = emptyList(),
    val topics: List<Selectable<String>> = listOf("Love", "Happy", "Work").asUnselectedItems(),
    val moodChipContent: MoodChipContent = MoodChipContent(),
    val selectedFilterChip: AudnoteFilterChip? = null,
    val topicChipTitle: UiText = UiText.StringResource(R.string.all_topics),
    val recordingState: RecordingState = RecordingState.NOT_RECORDING

){
    val daySections = audnotes
        .toList()
        .map { (dateHeader, audnote) ->
            DaySection(dateHeader, audnote)
        }

    // returns recordingElapsedDuration as human readable string
    val formattedRecordDuration: String
        get() {
            val minutes = (recordingElapsedDuration.inWholeMinutes % 60).toInt()
            val seconds = (recordingElapsedDuration.inWholeSeconds % 60).toInt()
            val centiseconds = ((recordingElapsedDuration.inWholeMilliseconds % 1000) / 10.0).roundToInt()

            return String.format(
                locale = Locale.US,
                format = "%02d:%02d:%02d",
                minutes, seconds, centiseconds
            )
        }
}