package com.deyimsandigi.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import kotlin.random.Random

/** Telefonun geri tuşu. iOS'ta böyle bir tuş olmadığı için orada bir şey yapmaz. */
@Composable
expect fun GeriTusu(geri: () -> Unit)

private enum class Sekme(val ad: String, val simge: ImageVector) {
    SOZLER("Sözler", Simgeler.liste),
    TEST("Test", Simgeler.test),
    FAVORILER("Favoriler", Simgeler.kalpDolu),
    AYARLAR("Ayarlar", Simgeler.ayarlar),
}

@Composable
fun App(depo: Depo) {
    var yore by remember { mutableStateOf(depo.yoreOku()) }
    var favoriler by remember { mutableStateOf(depo.favorileriOku()) }
    var sekme by rememberSaveable { mutableStateOf(Sekme.SOZLER) }
    var acikKimlik by rememberSaveable { mutableStateOf<String?>(null) }
    var kaynaklarAcik by rememberSaveable { mutableStateOf(false) }
    var sorgu by rememberSaveable { mutableStateOf("") }
    var tur by rememberSaveable { mutableStateOf<Tur?>(null) }
    var testNo by rememberSaveable { mutableStateOf(Random.nextInt()) }
    var cevaplar by rememberSaveable { mutableStateOf("") }
    // Yöre değişince liste en baştan başlar.
    val konum = key(yore) { rememberLazyListState() }

    val ac = { s: Soz -> acikKimlik = s.kimlik }
    val yeniTest = { cevaplar = ""; testNo = Random.nextInt() }
    val acik = butunSozler.find { it.kimlik == acikKimlik }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            if (acik == null && !kaynaklarAcik) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer) {
                    Sekme.entries.forEach { s ->
                        NavigationBarItem(
                            selected = s == sekme,
                            onClick = { sekme = s },
                            icon = { Icon(s.simge, contentDescription = null) },
                            label = { Text(s.ad, maxLines = 1, softWrap = false) },
                        )
                    }
                }
            }
        },
    ) { bosluk ->
        Box(Modifier.padding(bosluk).consumeWindowInsets(bosluk)) {
            when {
                acik != null -> {
                    GeriTusu { acikKimlik = null }
                    DetayEkrani(
                        s = acik,
                        favori = acik.kimlik in favoriler,
                        favoriDegisti = {
                            favoriler = if (acik.kimlik in favoriler) favoriler - acik.kimlik else favoriler + acik.kimlik
                            depo.favorileriYaz(favoriler)
                        },
                        ac = ac,
                        geri = { acikKimlik = null },
                    )
                }
                kaynaklarAcik -> {
                    GeriTusu { kaynaklarAcik = false }
                    KaynaklarEkrani { kaynaklarAcik = false }
                }
                else -> {
                    if (sekme != Sekme.SOZLER) GeriTusu { sekme = Sekme.SOZLER }
                    when (sekme) {
                        Sekme.SOZLER -> ListeEkrani(
                            yore, sorgu, { sorgu = it }, tur, { tur = it }, konum, { sekme = Sekme.AYARLAR }, ac,
                        )
                        Sekme.TEST -> TestEkrani(yore, testNo, cevaplar, { cevaplar += it }, yeniTest, ac)
                        Sekme.FAVORILER -> FavorilerEkrani(butunSozler.filter { it.kimlik in favoriler }, ac)
                        Sekme.AYARLAR -> AyarlarEkrani(
                            yore = yore,
                            yoreDegisti = {
                                if (it != yore) {
                                    yore = it
                                    depo.yoreYaz(it)
                                    sorgu = ""
                                    tur = null
                                    yeniTest()
                                }
                            },
                            kaynaklariAc = { kaynaklarAcik = true },
                        )
                    }
                }
            }
        }
    }
}
