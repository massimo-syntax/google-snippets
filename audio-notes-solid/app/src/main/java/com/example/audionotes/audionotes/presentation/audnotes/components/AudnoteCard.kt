@file:OptIn(ExperimentalLayoutApi::class)
package com.example.audionotes.audionotes.presentation.audnotes.components

import com.example.audionotes.audionotes.presentation.audnotes.models.TrackSizeInfo
import com.example.audionotes.audionotes.presentation.components.MoodPlayer
import com.example.audionotes.audionotes.presentation.model.AudNoteUi
import com.example.audionotes.audionotes.presentation.model.MoodsConfig
import com.example.audionotes.audionotes.presentation.previews.PreviewModels
import com.example.audionotes.core.presentation.designsystem.chips.HashtagChip
import com.example.audionotes.core.presentation.designsystem.theme.AudioNotesTheme
import com.example.audionotes.core.utils.defaultShadow

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AudnoteCard(
    audnoteUi: AudNoteUi,
    onTrackSizeAvailable: (TrackSizeInfo) -> Unit,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier
            .defaultShadow(shape = RoundedCornerShape(8.dp))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = audnoteUi.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = audnoteUi.formattedRecordedAt,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            MoodPlayer(
                moodsConfig = audnoteUi.mood,
                playbackState = audnoteUi.playbackState,
                playerProgress = { audnoteUi.playbackRatio },
                durationPlayed = audnoteUi.playbackCurrentDuration,
                totalPlaybackDuration = audnoteUi.playbackTotalDuration,
                powerRatios = audnoteUi.amplitudes,
                onPlayClick = onPlayClick,
                onPauseClick = onPauseClick,
                onTrackSizeAvailable = onTrackSizeAvailable
            )

            if(!audnoteUi.note.isNullOrBlank()) {
                AudnotesExpandableText(audnoteUi.note)
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                audnoteUi.topics.forEach { topic ->
                    HashtagChip(text = topic)
                }
            }
        }
    }
}

@Preview
@Composable
private fun AudnoteCardPreview() {
    AudioNotesTheme {
        AudnoteCard(
            audnoteUi = PreviewModels.audnoteUi.copy(
                mood = MoodsConfig.EXCITED
            ),
            onTrackSizeAvailable = {},
            onPauseClick = {},
            onPlayClick = {}
        )
    }
}