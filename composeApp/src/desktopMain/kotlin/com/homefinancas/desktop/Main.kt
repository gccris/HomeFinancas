package com.homefinancas.desktop

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.homefinancas.shared.MainScreen

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "HomeFinancas") {
        MainScreen()
    }
}
