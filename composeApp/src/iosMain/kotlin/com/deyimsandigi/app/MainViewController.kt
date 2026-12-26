package com.deyimsandigi.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.window.ComposeUIViewController
import platform.Foundation.NSUserDefaults

private object IosDepo : Depo {
    override fun oku(anahtar: String) = NSUserDefaults.standardUserDefaults.stringForKey(anahtar).orEmpty()
    override fun yaz(anahtar: String, metin: String) = NSUserDefaults.standardUserDefaults.setObject(metin, anahtar)
}

/** iOS uygulaması ekranı buradan açar. */
fun MainViewController() = ComposeUIViewController { Tema { App(IosDepo) } }

@Composable
actual fun GeriTusu(geri: () -> Unit) = Unit
