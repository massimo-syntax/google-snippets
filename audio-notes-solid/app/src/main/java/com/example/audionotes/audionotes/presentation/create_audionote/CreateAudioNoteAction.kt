package com.example.audionotes.audionotes.presentation.create_audionote

import com.example.audionotes.audionotes.presentation.audnotes.models.TrackSizeInfo
import com.example.audionotes.audionotes.presentation.model.MoodsConfig


sealed interface CreateEchoAction {
    data object OnNavigateBackClick: CreateEchoAction
    data class OnTitleTextChange(val text: String): CreateEchoAction
    data class OnAddTopicTextChange(val text: String): CreateEchoAction
    data class OnNoteTextChange(val text: String): CreateEchoAction
    data object OnSelectMoodClick: CreateEchoAction
    data object OnDismissMoodSelector: CreateEchoAction
    data class OnMoodClick(val moodUi: MoodsConfig): CreateEchoAction
    data object OnConfirmMood: CreateEchoAction
    data class OnTopicClick(val topic: String): CreateEchoAction
    data object OnDismissTopicSuggestions: CreateEchoAction
    data object OnCancelClick: CreateEchoAction
    data object OnSaveClick: CreateEchoAction
    data object OnCreateNewTopicClick: CreateEchoAction
    data object OnPlayAudioClick: CreateEchoAction
    data object OnPauseAudioClick: CreateEchoAction
    data class OnTrackSizeAvailable(val trackSizeInfo: TrackSizeInfo): CreateEchoAction
    data class OnRemoveTopicClick(val topic: String): CreateEchoAction
    data object OnGoBack: CreateEchoAction
    data object OnDismissConfirmLeaveDialog: CreateEchoAction
}