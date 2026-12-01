package com.example.audionotes.audionotes.presentation.audnotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class AudnotesViewModel : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(AudnotesState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                /** Load initial data here **/
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = AudnotesState()
        )

    fun onAction(action: AudnotesAction) {
        when (action) {
            AudnotesAction.OnFabClick -> {

            }
            AudnotesAction.OnFabLongClick -> {}
            AudnotesAction.OnMoodChipClick -> {}
            is AudnotesAction.OnRemoveFilters -> {}
            AudnotesAction.OnTopicChipClick -> {}
            AudnotesAction.OnSettingsClick -> {}
        }
    }

}
