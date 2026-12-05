package com.example.audionotes.audionotes.presentation.audnotes.models

import com.example.audionotes.audionotes.presentation.model.AudNoteUi
import com.example.audionotes.core.utils.UiText

data class DaySection(
    val dateHeader: UiText,
    val audnotes: List<AudNoteUi>
)
