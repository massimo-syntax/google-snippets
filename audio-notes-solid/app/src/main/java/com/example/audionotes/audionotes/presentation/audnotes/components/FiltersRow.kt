@file:OptIn(ExperimentalLayoutApi::class)
package com.example.audionotes.audionotes.presentation.audnotes.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.audionotes.R
import com.example.audionotes.audionotes.presentation.audnotes.AudnotesAction
import com.example.audionotes.audionotes.presentation.audnotes.models.AudnoteFilterChip
import com.example.audionotes.audionotes.presentation.audnotes.models.MoodChipContent
import com.example.audionotes.audionotes.presentation.moodsconfig.MoodsConfig
import com.example.audionotes.core.presentation.designsystem.chips.MultiChoiceChip
import com.example.audionotes.core.presentation.designsystem.dropdowns.Selectable
import com.example.audionotes.core.presentation.designsystem.dropdowns.SelectableDropDownOptionsMenu
import com.example.audionotes.core.utils.UiText

@Composable
fun FiltersRow(
    moodChipContent: MoodChipContent,
    hasActiveMoodFilters: Boolean,
    selectedFilterChip: AudnoteFilterChip?,
    moods: List<Selectable<MoodsConfig>>,
    topicChipTitle: UiText,
    hasActiveTopicFilters: Boolean,
    topics: List<Selectable<String>>,
    onAction: (AudnotesAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    // display string resource
    val context = LocalContext.current

    val configuration = LocalConfiguration.current

    var dropDownOffset by remember { mutableStateOf(IntOffset.Zero) }
    val dropDownMaxHeight = (configuration.screenHeightDp / 3).dp

    FlowRow(
        modifier = modifier
            .padding(16.dp)
            // give right offset to dropdown
            .onGloballyPositioned{
                dropDownOffset = IntOffset(
                    0,
                    // directly under FlowRow
                    it.size.height
                )
            },
        verticalArrangement = Arrangement.Center,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        MultiChoiceChip(
            // text of selected moods, "All Moods" if none
            displayText = moodChipContent.title.asString(),
            onClick = {
                onAction(AudnotesAction.OnMoodChipClick)
            },
            leadingContent = {
                // if one or more is currently selected
                if (moodChipContent.iconsRes.isNotEmpty()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy((-4).dp),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        moodChipContent.iconsRes.forEach { iconRes ->
                            Image(
                                imageVector = ImageVector.vectorResource(iconRes),
                                contentDescription = moodChipContent.title.asString(),
                                modifier = Modifier
                                    .height(16.dp)
                            )
                        }
                    }
                }
            },
            isClearVisible = hasActiveMoodFilters,
            isDropDownVisible = selectedFilterChip == AudnoteFilterChip.MOODS, // any of MOODS, is not null, (MOODS or TOPICS) until now
            // active filters are been selected, or chip is currently "clicked" (show dropdown)
            isHighlighted = hasActiveMoodFilters || selectedFilterChip == AudnoteFilterChip.MOODS,
            onClearButtonClick = {
                onAction(AudnotesAction.OnRemoveFilters(AudnoteFilterChip.MOODS))
            },
            dropDownMenu = {
                SelectableDropDownOptionsMenu(
                    items = moods, // List<Selectable<MoodsConfig>>
                    // (T) -> String,
                    // MoodsConfig.title, every item displayed in the menu lazy list, as title = UiText.StringResource(R.string.one_of_the_mood_names)
                    itemDisplayText = { mood -> mood.title.asString(context) },
                    onDismiss = {
                        onAction(AudnotesAction.OnDismissMoodDropDown)
                    },
                    key = { mood -> mood.title.asString(context) },
                    onItemClick = { mood ->
                        onAction(AudnotesAction.OnFilterByMoodClick(mood.item))
                    },
                    dropDownOffset = dropDownOffset,
                    maxDropDownHeight = dropDownMaxHeight,
                    leadingIcon = { mood ->
                        Image(
                            imageVector = ImageVector.vectorResource(mood.iconSet.fill),
                            contentDescription = mood.title.asString(),
                        )
                    }
                )
            }
        )

        MultiChoiceChip(
            displayText = topicChipTitle.asString(),
            onClick = {
                onAction(AudnotesAction.OnTopicChipClick)
            },
            isClearVisible = hasActiveTopicFilters,
            isDropDownVisible = selectedFilterChip == AudnoteFilterChip.TOPICS,
            isHighlighted = hasActiveTopicFilters || selectedFilterChip == AudnoteFilterChip.TOPICS,
            onClearButtonClick = {
                onAction(AudnotesAction.OnRemoveFilters(AudnoteFilterChip.TOPICS))
            },
            dropDownMenu = {
                if (topics.isEmpty()) {
                    SelectableDropDownOptionsMenu(
                        items = listOf(
                            Selectable(
                                item = stringResource(R.string.you_don_t_have_any_topics_yet),
                                selected = false
                            )
                        ),
                        itemDisplayText = { it },
                        onDismiss = {
                            onAction(AudnotesAction.OnDismissTopicDropDown)
                        },
                        key = { it },
                        onItemClick = {},
                        dropDownOffset = dropDownOffset,
                        maxDropDownHeight = dropDownMaxHeight
                    )
                } else {
                    SelectableDropDownOptionsMenu(
                        items = topics,
                        itemDisplayText = { topic -> topic },
                        onDismiss = {
                            onAction(AudnotesAction.OnDismissTopicDropDown)
                        },
                        key = { topic -> topic },
                        onItemClick = { topic ->
                            onAction(AudnotesAction.OnFilterByTopicClick(topic.item))
                        },
                        dropDownOffset = dropDownOffset,
                        maxDropDownHeight = dropDownMaxHeight,
                        leadingIcon = { topic ->
                            Image(
                                imageVector = ImageVector.vectorResource(R.drawable.hashtag),
                                contentDescription = topic,
                            )
                        }
                    )
                }
            }
        )
    }
}
