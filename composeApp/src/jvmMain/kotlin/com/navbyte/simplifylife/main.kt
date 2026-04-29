package com.navbyte.simplifylife

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "SimplifyLife",
    ) {
        App()
    }
}