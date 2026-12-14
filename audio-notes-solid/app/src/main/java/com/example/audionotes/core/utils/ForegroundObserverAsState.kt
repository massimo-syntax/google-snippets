package com.example.audionotes.core.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.produceState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ProcessLifecycleOwner

@Composable
fun foregroundObserverAsState(): State<Boolean> {
    return produceState(initialValue = true) {
        val observer = LifecycleEventObserver { _, event ->
            when(event) {
                Lifecycle.Event.ON_START -> value = true
                Lifecycle.Event.ON_PAUSE -> value = false
                else -> Unit
            }
        }
        // add observer to process, not to activity (configuration changes...)
        ProcessLifecycleOwner.get().lifecycle.addObserver(observer)

        // removing from composition
        awaitDispose {
            ProcessLifecycleOwner.get().lifecycle.removeObserver(observer)
        }
    }

}