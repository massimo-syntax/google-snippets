package com.example.audionotes.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.audionotes.audionotes.presentation.audnotes.AudnotesRoot
import com.example.audionotes.audionotes.presentation.util.toCreateAudnoteRoute

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(NavigationRoute.Audnotes)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        modifier = modifier,
        entryProvider = entryProvider {
            entry<NavigationRoute.Audnotes> {
                AudnotesRoot(
                    onNavigateToCreateAudnote = { details ->
                        backStack.add(details.toCreateAudnoteRoute())
                    }
                )
            }
            entry<NavigationRoute.CreateAudnote> {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Create Audnote")
                    }
                }
            }
        }
    )
}
