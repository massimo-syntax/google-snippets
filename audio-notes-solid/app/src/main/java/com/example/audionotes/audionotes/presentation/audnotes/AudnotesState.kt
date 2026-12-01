package com.example.audionotes.audionotes.presentation.audnotes

data class AudnotesState(
    val hasAudnotesRecorded: Boolean = false,
    val hasActiveTopicFilters: Boolean = false,
    val hasActiveMoodFilters: Boolean = false,
    val isLoadingData: Boolean = false,
)
