package com.example.audionotes.audionotes.presentation.audnotes


interface AudnotesEvent {
    data object RequestAudioPermission: AudnotesEvent
    data object RecordingTooShort: AudnotesEvent
    data object OnDoneRecording: AudnotesEvent

}