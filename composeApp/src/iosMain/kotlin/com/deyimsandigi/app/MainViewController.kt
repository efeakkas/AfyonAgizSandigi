package com.deyimsandigi.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.window.ComposeUIViewController

/** iOS uygulaması ekranı buradan açacak. */
fun MainViewController() = ComposeUIViewController { Tema { App() } }

@Composable
actual fun GeriTusu(geri: () -> Unit) = Unit
