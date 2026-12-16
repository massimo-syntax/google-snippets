package com.example.audionotes.audionotes.presentation.audnotes

import com.example.audionotes.audionotes.presentation.audnotes.models.AudnoteFilterChip
import com.example.audionotes.audionotes.presentation.audnotes.models.TrackSizeInfo
import com.example.audionotes.audionotes.presentation.model.MoodsConfig

sealed interface AudnotesAction {
    data object OnMoodChipClick: AudnotesAction
    data object OnTopicChipClick: AudnotesAction
    data object OnFabClick: AudnotesAction
    data object OnRequestPermissionQuickRecording: AudnotesAction
    data object OnSettingsClick: AudnotesAction
    data class OnRemoveFilters(val filterType: AudnoteFilterChip): AudnotesAction
    data object OnDismissMoodDropDown: AudnotesAction
    data class OnFilterByMoodClick(val mood: MoodsConfig): AudnotesAction
    data object OnDismissTopicDropDown: AudnotesAction
    data class OnFilterByTopicClick(val topic: String): AudnotesAction
    data object OnAudioPermissionGranted : AudnotesAction

    data class OnTrackSizeAvailable(val trackSizeInfo: TrackSizeInfo): AudnotesAction
    data class OnPlayClick(val echoId: Int): AudnotesAction
    data object OnPauseAudioClick : AudnotesAction

    data object OnCompleteRecording: AudnotesAction
    data object OnResumeRecordingClick: AudnotesAction
    data object OnPauseRecordingClick: AudnotesAction
    data object OnCancelRecording: AudnotesAction
    data object OnStartRecordingLongClick: AudnotesAction
}
