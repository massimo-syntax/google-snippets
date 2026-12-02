package com.example.audionotes.audionotes.presentation.audnotes

import com.example.audionotes.R
import com.example.audionotes.audionotes.presentation.audnotes.models.AudnoteFilterChip
import com.example.audionotes.audionotes.presentation.audnotes.models.MoodChipContent
import com.example.audionotes.audionotes.presentation.moodsconfig.MoodsConfig
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable.Companion.asUnselectedItems
import com.example.audionotes.core.utils.UiText

data class AudnotesState(
    val hasAudnotesRecorded: Boolean = false,
    val hasActiveTopicFilters: Boolean = false,
    val hasActiveMoodFilters: Boolean = false,
    val isLoadingData: Boolean = false,

    val moods: List<Selectable<MoodsConfig>> = emptyList(),
    val topics: List<Selectable<String>> = listOf("Love", "Happy", "Work").asUnselectedItems(),
    val moodChipContent: MoodChipContent = MoodChipContent(),
    val selectedFilterChip: AudnoteFilterChip? = null,
    val topicChipTitle: UiText = UiText.StringResource(R.string.all_topics)
)