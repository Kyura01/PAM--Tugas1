package id.ac.itera.ahmad.t1

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas1_123140155",
    ) {
        App()
    }
}