package com.example.audionotes.audionotes.presentation.audnotes

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audionotes.R
import com.example.audionotes.audionotes.domain.recording.RecordingDetails
import com.example.audionotes.audionotes.presentation.audnotes.components.AudnoteList
import com.example.audionotes.core.presentation.designsystem.theme.AudioNotesTheme
import com.example.audionotes.core.presentation.designsystem.theme.bgGradient
import com.example.audionotes.audionotes.presentation.audnotes.components.AudnotesEmptyBackground
import com.example.audionotes.audionotes.presentation.audnotes.components.AudnotesTopBar
import com.example.audionotes.audionotes.presentation.audnotes.components.EchoRecordingSheet
import com.example.audionotes.audionotes.presentation.audnotes.components.FiltersRow
import com.example.audionotes.audionotes.presentation.audnotes.components.QuickRecordFloatingActionButton
import com.example.audionotes.audionotes.presentation.audnotes.models.AudioCaptureMethod
import com.example.audionotes.audionotes.presentation.audnotes.models.RecordingState
import com.example.audionotes.core.utils.ObserveAsEvents
import com.example.audionotes.core.utils.foregroundObserverAsState
import org.koin.compose.viewmodel.koinViewModel
import timber.log.Timber

@Composable
fun AudnotesRoot(
    onNavigateToCreateAudnote: (RecordingDetails) -> Unit,
    viewModel: AudnotesViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if(isGranted && state.currentCaptureMethod == AudioCaptureMethod.STANDARD) {
            // start recording
            viewModel.onAction(AudnotesAction.OnAudioPermissionGranted)
        }
    }

    ObserveAsEvents(viewModel.events) { event ->
        when(event) {
            // fab is pressed
            is AudnotesEvent.RequestAudioPermission -> {
                permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }
            is AudnotesEvent.RecordingTooShort -> {
                Toast.makeText(
                    context,
                    context.getString(R.string.audio_recording_was_too_short),
                    Toast.LENGTH_LONG
                ).show()
            }
            is AudnotesEvent.OnDoneRecording -> {
                Timber.d("Recording successful!")
                onNavigateToCreateAudnote(event.details)
            }
        }
    }

    // when app goes in background stop recording
    val isAppInForeground by foregroundObserverAsState()
    LaunchedEffect(isAppInForeground, state.recordingState) {
        if (state.recordingState == RecordingState.NORMAL_CAPTURE && !isAppInForeground) {
            viewModel.onAction(AudnotesAction.OnPauseRecordingClick)
        }
    }

    AudnotesScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@Composable
fun AudnotesScreen(
    state: AudnotesState,
    onAction: (AudnotesAction) -> Unit,
) {
    val context = LocalContext.current
    Scaffold(
        floatingActionButton = {
            QuickRecordFloatingActionButton(
                onClick = {
                    // open bottom sheet
                    onAction(AudnotesAction.OnFabClick)
                },
                showCancelBubble = state.recordingState == RecordingState.QUICK_CAPTURE,
                onLongPressStart = {
                    // first check if premissin is already granted
                    val hasPermission = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.RECORD_AUDIO
                    ) == PackageManager.PERMISSION_GRANTED
                    if(hasPermission) {
                        onAction(AudnotesAction.OnStartRecordingLongClick)
                    } else {
                        onAction(AudnotesAction.OnRequestPermissionQuickRecording)
                    }

                },
                onLongPressEnd = { recordingCanceled ->
                    // cancel if -> isWithinCancelThreshold
                    if(recordingCanceled){
                        onAction(AudnotesAction.OnCancelRecording)
                    }else{
                        // save
                        onAction(AudnotesAction.OnCompleteRecording)
                    }
                },
            )
        },
        topBar = {
            AudnotesTopBar(
                onSettingsClick = {
                    onAction(AudnotesAction.OnSettingsClick)
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = MaterialTheme.colorScheme.bgGradient
                )
                .padding(innerPadding)
        ) {

            FiltersRow(
                moodChipContent = state.moodChipContent,
                hasActiveMoodFilters = state.hasActiveMoodFilters,
                selectedFilterChip = state.selectedFilterChip,
                moods = state.moods,
                topicChipTitle = state.topicChipTitle,
                hasActiveTopicFilters = state.hasActiveTopicFilters,
                topics = state.topics,
                onAction = onAction,
                modifier = Modifier
                    .fillMaxWidth()
            )


            when {
                state.isLoadingData -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .wrapContentSize(),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                !state.hasAudnotesRecorded -> {
                    AudnotesEmptyBackground(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                }
                else -> {
                    AudnoteList(
                        sections = state.daySections,
                        onPlayClick = {
                            onAction(AudnotesAction.OnPlayClick(it))
                        },
                        onPauseClick = {
                            onAction(AudnotesAction.OnPauseAudioClick)
                        },
                        onTrackSizeAvailable = { trackSizeInfo ->
                            onAction(AudnotesAction.OnTrackSizeAvailable(trackSizeInfo))
                        }

                    )
                }
            }
        }

        if(state.recordingState in listOf(RecordingState.NORMAL_CAPTURE, RecordingState.PAUSED)) {
            EchoRecordingSheet(
                formattedRecordDuration = state.formattedRecordDuration,
                isRecording = state.recordingState == RecordingState.NORMAL_CAPTURE,
                onDismiss = { onAction(AudnotesAction.OnCancelRecording) },
                onPauseClick = { onAction(AudnotesAction.OnPauseRecordingClick) },
                onResumeClick = { onAction(AudnotesAction.OnResumeRecordingClick) },
                onCompleteRecording = { onAction(AudnotesAction.OnCompleteRecording) },
            )
        }

    }
}

@Preview
@Composable
private fun Preview() {
    AudioNotesTheme {
        AudnotesScreen(
            state = AudnotesState(
                isLoadingData = false,
                hasAudnotesRecorded = false
            ),
            onAction = {}
        )
    }
}
