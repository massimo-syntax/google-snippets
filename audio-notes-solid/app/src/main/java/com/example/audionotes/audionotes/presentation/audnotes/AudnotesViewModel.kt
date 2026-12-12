package com.example.audionotes.audionotes.presentation.audnotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.audionotes.R
import com.example.audionotes.audionotes.domain.recording.VoiceRecorder
import com.example.audionotes.audionotes.presentation.audnotes.models.AudioCaptureMethod
import com.example.audionotes.audionotes.presentation.audnotes.models.AudnoteFilterChip
import com.example.audionotes.audionotes.presentation.audnotes.models.MoodChipContent
import com.example.audionotes.audionotes.presentation.model.MoodsConfig
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable
import com.example.audionotes.core.utils.UiText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber

class AudnotesViewModel(
    private val voiceRecorder: VoiceRecorder
) : ViewModel() {

    private var hasLoadedInitialData = false

    // Those flows would then come from room
    private val selectedMoodFilters = MutableStateFlow<List<MoodsConfig>>(emptyList())
    private val selectedTopicFilters = MutableStateFlow<List<String>>(emptyList())

    private val eventChannel = Channel<AudnotesEvent>()
    val events = eventChannel.receiveAsFlow()


    private val _state = MutableStateFlow(AudnotesState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                observeFilters()
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = AudnotesState()
        )

    private fun requestAudioPermission() = viewModelScope.launch {
        eventChannel.send(AudnotesEvent.RequestAudioPermission)
    }

    fun onAction(action: AudnotesAction) {
        when (action) {
            AudnotesAction.OnFabClick -> {
                requestAudioPermission()
                _state.update { it.copy(
                    currentCaptureMethod = AudioCaptureMethod.STANDARD
                ) }
            }
            AudnotesAction.OnFabLongClick -> {
                requestAudioPermission()
                _state.update { it.copy(
                    currentCaptureMethod = AudioCaptureMethod.QUICK
                ) }
            }
            AudnotesAction.OnSettingsClick -> {}

            is AudnotesAction.OnRemoveFilters -> {
                when (action.filterType) {
                    AudnoteFilterChip.MOODS -> selectedMoodFilters.update { emptyList() }
                    AudnoteFilterChip.TOPICS -> selectedTopicFilters.update { emptyList() }
                }
            }

            AudnotesAction.OnTopicChipClick -> {
                _state.update {
                    it.copy(
                        selectedFilterChip = AudnoteFilterChip.TOPICS
                    )
                }
            }

            AudnotesAction.OnMoodChipClick -> {
                _state.update {
                    it.copy(
                        selectedFilterChip = AudnoteFilterChip.MOODS
                    )
                }
            }

            AudnotesAction.OnDismissTopicDropDown,
            AudnotesAction.OnDismissMoodDropDown -> {
                _state.update {
                    it.copy(
                        selectedFilterChip = null
                    )
                }
            }

            is AudnotesAction.OnFilterByMoodClick -> {
                toggleMoodFilter(action.mood)
            }

            is AudnotesAction.OnFilterByTopicClick -> {
                toggleTopicFilter(action.topic)
            }

            AudnotesAction.OnPauseAudioClick -> {}
            is AudnotesAction.OnPlayClick -> {}
            is AudnotesAction.OnTrackSizeAvailable -> {}
            AudnotesAction.OnAudioPermissionGranted -> {
                Timber.d("Recoding started")
            }

            AudnotesAction.OnCancelRecording -> {

            }

            AudnotesAction.OnCompleteRecording -> {

            }
            AudnotesAction.OnPauseRecordingClick -> {

            }
            AudnotesAction.OnResumeRecordingClick -> {

            }
        }
    }

    private fun toggleMoodFilter(mood: MoodsConfig) {
        selectedMoodFilters.update { selectedMoods ->
            if (mood in selectedMoods) {
                selectedMoods - mood
            } else {
                selectedMoods + mood
            }
        }
    }

    private fun toggleTopicFilter(topic: String) {
        selectedTopicFilters.update { selectedTopics ->
            if (topic in selectedTopics) {
                selectedTopics - topic
            } else {
                selectedTopics + topic
            }
        }
    }

    private fun observeFilters() {
        combine(
            selectedTopicFilters,
            selectedMoodFilters
        ) { selectedTopics, selectedMoods ->
            _state.update {
                it.copy(
                    topics = it.topics.map { selectableTopic ->
                        Selectable(
                            item = selectableTopic.item,
                            selected = selectedTopics.contains(selectableTopic.item)
                        )
                    },
                    moods = MoodsConfig.entries.map { moodConfig ->
                        Selectable(
                            item = moodConfig,
                            selected = selectedMoods.contains(moodConfig)
                        )
                    },
                    hasActiveMoodFilters = selectedMoods.isNotEmpty(),
                    hasActiveTopicFilters = selectedTopics.isNotEmpty(),
                    topicChipTitle = selectedTopics.deriveTopicsToText(),
                    moodChipContent = selectedMoods.asMoodChipContent()
                )
            }
        }.launchIn(viewModelScope)
    }

    private fun List<String>.deriveTopicsToText(): UiText {
        return when (size) {
            0 -> UiText.StringResource(R.string.all_topics)
            1 -> UiText.Dynamic(this.first())
            2 -> UiText.Dynamic("${this.first()}, ${this.last()}")
            else -> {
                val extraElementCount = size - 2
                UiText.Dynamic("${this.first()}, ${this[1]} +$extraElementCount")
            }
        }
    }

    private fun List<MoodsConfig>.asMoodChipContent(): MoodChipContent {
        if (this.isEmpty()) {
            return MoodChipContent()
        }

        val icons = this.map { it.iconSet.fill }
        val names = this.map { it.name.lowercase().replaceFirstChar { char -> char.uppercase() } }

        val title = when (size) {
            1 -> this.first().title
            2 -> UiText.Dynamic("${names.first()}, ${names.last()}")
            else -> {
                val extraElementCount = size - 2
                UiText.Dynamic("${names.first()}, ${names[1]} +$extraElementCount")
            }
        }

        return MoodChipContent(
            iconsRes = icons,
            title = title
        )
    }

}
