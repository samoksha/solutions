package com.example.solutions.logger

import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier

fun initNapierLogger() {
    Napier.base(DebugAntilog())
}
