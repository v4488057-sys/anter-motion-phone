package app.anter.motion.ui.adaptive

import androidx.compose.runtime.getValue
import app.anter.motion.globalState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import app.anter.motion.platform.PlatformFeatures

object DeskLayout {
    var detected by globalState { mutableStateOf(false) }

    var allowed by globalState { mutableStateOf(true) }

    var keyboard by globalState { mutableStateOf(false) }

    var mouse by globalState { mutableStateOf(false) }

    var escaping = false

    val on: Boolean get() = PlatformFeatures.desktop || detected && allowed

    val keys: Boolean get() = PlatformFeatures.desktop || keyboard

    val pointer: Boolean get() = on || mouse
}

val deskLayout: Boolean get() = DeskLayout.on
