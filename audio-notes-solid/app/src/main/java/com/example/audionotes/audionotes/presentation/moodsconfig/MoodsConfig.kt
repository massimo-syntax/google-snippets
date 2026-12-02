package com.example.audionotes.audionotes.presentation.moodsconfig

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.audionotes.R
import com.example.audionotes.core.presentation.designsystem.theme.Excited25
import com.example.audionotes.core.presentation.designsystem.theme.Excited35
import com.example.audionotes.core.presentation.designsystem.theme.Excited80
import com.example.audionotes.core.presentation.designsystem.theme.Neutral25
import com.example.audionotes.core.presentation.designsystem.theme.Neutral35
import com.example.audionotes.core.presentation.designsystem.theme.Neutral80
import com.example.audionotes.core.presentation.designsystem.theme.Peaceful25
import com.example.audionotes.core.presentation.designsystem.theme.Peaceful35
import com.example.audionotes.core.presentation.designsystem.theme.Peaceful80
import com.example.audionotes.core.presentation.designsystem.theme.Sad25
import com.example.audionotes.core.presentation.designsystem.theme.Sad35
import com.example.audionotes.core.presentation.designsystem.theme.Sad80
import com.example.audionotes.core.presentation.designsystem.theme.Stressed25
import com.example.audionotes.core.presentation.designsystem.theme.Stressed35
import com.example.audionotes.core.presentation.designsystem.theme.Stressed80
import com.example.audionotes.core.utils.UiText

enum class MoodsConfig(
    val iconSet: MoodIcons,
    val colorSet: MoodColorSet,
    val title: UiText
) {
    STRESSED(
        iconSet = MoodIcons(
            fill = R.drawable.emoji_stressed,
            outline = R.drawable.emoji_stressed_outline
        ),
        colorSet = MoodColorSet(
            vivid = Stressed80,
            desaturated = Stressed35,
            faded = Stressed25
        ),
        title = UiText.StringResource(R.string.stressed)
    ),
    SAD(
        iconSet = MoodIcons(
            fill = R.drawable.emoji_sad,
            outline = R.drawable.emoji_sad_outline
        ),
        colorSet = MoodColorSet(
            vivid = Sad80,
            desaturated = Sad35,
            faded = Sad25
        ),
        title = UiText.StringResource(R.string.sad)
    ),
    NEUTRAL(
        iconSet = MoodIcons(
            fill = R.drawable.emoji_neutral,
            outline = R.drawable.emoji_neutral_outline
        ),
        colorSet = MoodColorSet(
            vivid = Neutral80,
            desaturated = Neutral35,
            faded = Neutral25
        ),
        title = UiText.StringResource(R.string.neutral)
    ),
    PEACEFUL(
        iconSet = MoodIcons(
            fill = R.drawable.emoji_peaceful,
            outline = R.drawable.emoji_peaceful_outline
        ),
        colorSet = MoodColorSet(
            vivid = Peaceful80,
            desaturated = Peaceful35,
            faded = Peaceful25
        ),
        title = UiText.StringResource(R.string.peaceful)
    ),
    EXCITED(
        iconSet = MoodIcons(
            fill = R.drawable.emoji_excited,
            outline = R.drawable.emoji_excited_outline
        ),
        colorSet = MoodColorSet(
            vivid = Excited80,
            desaturated = Excited35,
            faded = Excited25
        ),
        title = UiText.StringResource(R.string.excited)
    )
}

data class MoodIcons(
    @DrawableRes val fill: Int,
    @DrawableRes val outline: Int
)

data class MoodColorSet(
    val vivid: Color,
    val desaturated: Color,
    val faded: Color
)
