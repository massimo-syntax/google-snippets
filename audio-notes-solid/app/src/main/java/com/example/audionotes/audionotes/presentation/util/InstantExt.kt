package com.example.audionotes.audionotes.presentation.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter


fun Instant.toReadableTime(): String {
    // requres higher api level or desugaring applied in buld.gradle
    val formatter = DateTimeFormatter.ofPattern("HH:mm")
    return this.atZone(ZoneId.systemDefault()).format(formatter)
}