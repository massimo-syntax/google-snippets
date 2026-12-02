package com.example.audionotes.audionotes.presentation.audnotes.models

import com.example.audionotes.R
import com.example.audionotes.core.utils.UiText

data class MoodChipContent(
    val iconsRes: List<Int> = emptyList(),
    val title: UiText = UiText.StringResource(R.string.all_moods)
)