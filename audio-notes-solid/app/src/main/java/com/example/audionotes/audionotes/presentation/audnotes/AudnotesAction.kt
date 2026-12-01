package com.example.audionotes.audionotes.presentation.audnotes

import com.example.audionotes.audionotes.presentation.audnotes.models.AudnoteFilterChip

sealed interface AudnotesAction {
    data object OnMoodChipClick: AudnotesAction
    data object OnTopicChipClick: AudnotesAction
    data object OnFabClick: AudnotesAction
    data object OnFabLongClick: AudnotesAction
    data object OnSettingsClick: AudnotesAction
    data class OnRemoveFilters(val filterType: AudnoteFilterChip): AudnotesAction
}
