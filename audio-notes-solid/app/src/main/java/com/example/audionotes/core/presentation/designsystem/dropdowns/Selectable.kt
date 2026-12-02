package com.example.audionotes.core.presentation.designsystem.dropdowns


// used for dropdown menues,
// topics dropdown accepts just string
// mood selection dropdown displays items of : enum class MoodsConfig(
//    val iconSet: MoodIcons,
//    val colorSet: MoodColorSet,
//    val title: UiText
//)
data class Selectable<T>(
    val item: T,
    val selected: Boolean
) {
    companion object {
        fun <T> List<T>.asUnselectedItems(): List<Selectable<T>> {
            return map { Selectable(
                item = it,
                selected = false
            ) }
        }
    }
}
