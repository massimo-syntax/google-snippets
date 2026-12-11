package com.example.audionotes.di

import com.example.audionotes.audionotes.data.recording.VoiceRecorderImpl
import com.example.audionotes.audionotes.domain.recording.VoiceRecorder
import com.example.audionotes.audionotes.presentation.audnotes.AudnotesViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val audnotesModule = module {
    singleOf(::VoiceRecorderImpl) bind VoiceRecorder::class
    viewModelOf(::AudnotesViewModel)
}