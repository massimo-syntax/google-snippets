package com.example.audionotes.audionotes.presentation.audnotes.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.audionotes.audionotes.presentation.audnotes.models.DaySection
import com.example.audionotes.audionotes.presentation.audnotes.models.RelativePosition
import com.example.audionotes.audionotes.presentation.audnotes.models.TrackSizeInfo
import com.example.audionotes.audionotes.presentation.previews.PreviewModels
import com.example.audionotes.core.presentation.designsystem.theme.AudioNotesTheme
import com.example.audionotes.core.utils.UiText
import java.time.Instant
import java.time.ZonedDateTime


@Composable
fun AudnoteList(
    sections: List<DaySection>,
    onPlayClick: (audnoteId: Int) -> Unit,
    onPauseClick: () -> Unit,
    onTrackSizeAvailable: (TrackSizeInfo) -> Unit,
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp)
    ) {
        sections.forEachIndexed { sectionIndex, (dateHeader, echos) ->
            stickyHeader {
                if(sectionIndex > 0) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
                Text(
                    text = dateHeader.asString().uppercase(),
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            itemsIndexed(
                items = echos,
                key = { _, echo -> echo.id }
            ) { index, echo ->
                TimeLineItem(
                    audnoteUi = echo,
                    relativePosition = when {
                        index == 0 && echos.size == 1 -> RelativePosition.SINGLE_ENTRY
                        index == 0 -> RelativePosition.FIRST
                        echos.lastIndex == index -> RelativePosition.LAST
                        else -> RelativePosition.IN_BETWEEN
                    },
                    onPlayClick = { onPlayClick(echo.id) },
                    onPauseClick = onPauseClick,
                    onTrackSizeAvailable = onTrackSizeAvailable
                )
            }
        }
    }
}


@Preview(
    showBackground = true
)
@Composable
private fun AudnoteListPreview() {
    AudioNotesTheme  {
        val todaysAudnotes = remember {
            (1..3).map {
                PreviewModels.audnoteUi.copy(
                    id = it,
                    recordedAt = Instant.now()
                )
            }
        }
        val yesterdaysAudnotes = remember {
            (4..6).map {
                PreviewModels.audnoteUi.copy(
                    id = it,
                    recordedAt = ZonedDateTime.now().minusDays(1).toInstant()
                )
            }
        }
        val AudnotesFrom2DaysAgo = remember {
            (7..9).map {
                PreviewModels.audnoteUi.copy(
                    id = it,
                    recordedAt = ZonedDateTime.now().minusDays(2).toInstant()
                )
            }
        }
        val sections = remember {
            listOf(
                DaySection(
                    dateHeader = UiText.Dynamic("Today"),
                    audnotes = todaysAudnotes
                ),
                DaySection(
                    dateHeader = UiText.Dynamic("Yesterday"),
                    audnotes = yesterdaysAudnotes
                ),
                DaySection(
                    dateHeader = UiText.Dynamic("2026/12/5"),
                    audnotes = AudnotesFrom2DaysAgo
                ),
            )
        }

        AudnoteList(
            sections = sections,
            onPauseClick = {},
            onPlayClick = {},
            onTrackSizeAvailable = {}
        )
    }
}