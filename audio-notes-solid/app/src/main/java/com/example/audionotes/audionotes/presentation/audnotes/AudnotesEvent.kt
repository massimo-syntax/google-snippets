package com.example.audionotes.audionotes.presentation.audnotes

import com.example.audionotes.audionotes.domain.recording.RecordingDetails


interface AudnotesEvent {
    data object RequestAudioPermission: AudnotesEvent
    data object RecordingTooShort: AudnotesEvent
    data class OnDoneRecording(val details: RecordingDetails): AudnotesEvent

}