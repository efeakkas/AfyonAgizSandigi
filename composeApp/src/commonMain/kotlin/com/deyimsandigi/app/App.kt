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
    HAKKINDA("Hakkında", Simgeler.bilgi),
}

@Composable
fun App(depo: Depo) {
    var favoriler by remember { mutableStateOf(depo.favorileriOku()) }
    var sekme by rememberSaveable { mutableStateOf(Sekme.SOZLER) }
    var acikSoz by rememberSaveable { mutableStateOf<String?>(null) }
    var kaynaklarAcik by rememberSaveable { mutableStateOf(false) }
    var sorgu by rememberSaveable { mutableStateOf("") }
    var tur by rememberSaveable { mutableStateOf<Tur?>(null) }
    var testNo by rememberSaveable { mutableStateOf(Random.nextInt()) }
    var cevaplar by rememberSaveable { mutableStateOf("") }
    val konum = rememberLazyListState()

    val ac = { s: Soz -> acikSoz = s.soz }
    val yeniTest = { cevaplar = ""; testNo = Random.nextInt() }
    val acik = sozler.find { it.soz == acikSoz }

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
                    GeriTusu { acikSoz = null }
                    DetayEkrani(
                        s = acik,
                        favori = acik.soz in favoriler,
                        favoriDegisti = {
                            favoriler = if (acik.soz in favoriler) favoriler - acik.soz else favoriler + acik.soz
                            depo.favorileriYaz(favoriler)
                        },
                        geri = { acikSoz = null },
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
                            sorgu, { sorgu = it }, tur, { tur = it }, konum, ac,
                        )
                        Sekme.TEST -> TestEkrani(testNo, cevaplar, { cevaplar += it }, yeniTest, ac)
                        Sekme.FAVORILER -> FavorilerEkrani(sozler.filter { it.soz in favoriler }, ac)
                        Sekme.HAKKINDA -> HakkindaEkrani { kaynaklarAcik = true }
                    }
                }
            }
        }
    }
}
