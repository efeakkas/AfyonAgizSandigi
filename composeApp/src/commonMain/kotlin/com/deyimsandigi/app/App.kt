package com.deyimsandigi.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

/** Telefonun geri tuşu. iOS'ta böyle bir tuş olmadığı için orada bir şey yapmaz. */
@Composable
expect fun GeriTusu(geri: () -> Unit)

@OptIn(ExperimentalTime::class)
private fun bugununGunu(): Long =
    (Clock.System.now().epochSeconds + 3 * 3600) / 86_400 // Türkiye saati (UTC+3)

private enum class Sekme(val ad: String, val simge: ImageVector) {
    DEYIMLER("Deyimler", Simgeler.liste),
    TEST("Test", Simgeler.test),
    FAVORILER("Favoriler", Simgeler.kalpDolu),
}

@Composable
fun App(depo: Depo) {
    var sekme by rememberSaveable { mutableStateOf(Sekme.DEYIMLER) }
    var acikSoz by rememberSaveable { mutableStateOf<String?>(null) }
    var kaynaklarAcik by rememberSaveable { mutableStateOf(false) }
    var sorgu by rememberSaveable { mutableStateOf("") }
    var tur by rememberSaveable { mutableStateOf<Tur?>(null) }
    var testNo by rememberSaveable { mutableStateOf(Random.nextInt()) }
    var cevaplar by rememberSaveable { mutableStateOf("") }
    var favoriler by remember { mutableStateOf(favorileriCoz(depo.oku())) }
    val konum = rememberLazyListState()
    val ac = { d: Deyim -> acikSoz = d.soz }

    val acik = deyimler.find { it.soz == acikSoz }
    val altSayfa = acik != null || kaynaklarAcik

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            if (!altSayfa) NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer) {
                Sekme.entries.forEach { s ->
                    NavigationBarItem(
                        selected = s == sekme,
                        onClick = { sekme = s },
                        icon = { Icon(s.simge, contentDescription = null) },
                        label = { Text(s.ad) },
                    )
                }
            }
        },
    ) { bosluk ->
        Box(Modifier.padding(bosluk).consumeWindowInsets(bosluk)) {
            when {
                acik != null -> {
                    GeriTusu { acikSoz = null }
                    DetayEkrani(acik, acik.soz in favoriler, {
                        favoriler = if (acik.soz in favoriler) favoriler - acik.soz else favoriler + acik.soz
                        depo.yaz(favorileriYaz(favoriler))
                    }) { acikSoz = null }
                }
                kaynaklarAcik -> {
                    GeriTusu { kaynaklarAcik = false }
                    KaynaklarEkrani { kaynaklarAcik = false }
                }
                else -> {
                    if (sekme != Sekme.DEYIMLER) GeriTusu { sekme = Sekme.DEYIMLER }
                    when (sekme) {
                        Sekme.DEYIMLER -> ListeEkrani(
                            sorgu, { sorgu = it }, tur, { tur = it }, konum, { kaynaklarAcik = true }, ac,
                        )
                        Sekme.TEST -> TestEkrani(
                            testNo, cevaplar, { cevaplar += it }, { cevaplar = ""; testNo = Random.nextInt() }, ac,
                        )
                        Sekme.FAVORILER -> FavorilerEkrani(deyimler.filter { it.soz in favoriler }, ac)
                    }
                }
            }
        }
    }
}

@Composable
private fun FavorilerEkrani(liste: List<Deyim>, ac: (Deyim) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item { Baslik("Favoriler") }
        if (liste.isEmpty()) {
            item {
                Text(
                    "Henüz favorin yok. Bir deyimi açıp sağ üstteki kalbe dokununca burada görünür.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        items(liste, key = { it.soz }) { DeyimKarti(it) { ac(it) } }
    }
}

@Composable
private fun KaynaklarEkrani(geri: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        GeriDugmesi(geri)
        Column(Modifier.padding(4.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Baslik("Kaynaklar")
            kaynaklar.forEach { (baslik, metin) -> Bolum(baslik, metin) }
        }
    }
}

@Composable
internal fun Baslik(metin: String) =
    Text(metin, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

@Composable
private fun GeriDugmesi(geri: () -> Unit) {
    TextButton(onClick = geri, contentPadding = PaddingValues(horizontal = 4.dp)) {
        Text("‹ Geri", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun ListeEkrani(
    sorgu: String,
    sorguDegisti: (String) -> Unit,
    tur: Tur?,
    turDegisti: (Tur?) -> Unit,
    konum: LazyListState,
    kaynaklariAc: () -> Unit,
    ac: (Deyim) -> Unit,
) {
    val sonuc = remember(sorgu, tur) { ara(deyimler, sorgu, tur) }
    val gunun = remember { gununDeyimi(deyimler, bugununGunu()) }

    LazyColumn(
        state = konum,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Baslik("Deyim Sandığı")
        }
        if (sorgu.isBlank() && tur == null) {
            item { GununKarti(gunun) { ac(gunun) } }
        }
        item {
            OutlinedTextField(
                value = sorgu,
                onValueChange = sorguDegisti,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Deyim veya anlam ara") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                trailingIcon = if (sorgu.isEmpty()) null else {
                    { TextButton(onClick = { sorguDegisti("") }) { Text("Sil", color = MaterialTheme.colorScheme.secondary) } }
                },
            )
        }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                (listOf<Tur?>(null) + Tur.entries).forEach { t ->
                    FilterChip(
                        selected = t == tur,
                        onClick = { turDegisti(t) },
                        label = { Text(t?.ad ?: "Tümü") },
                    )
                }
            }
        }
        if (sonuc.isEmpty()) {
            item {
                Text(
                    "Bu aramayla eşleşen deyim yok. Daha kısa bir sözcük deneyin.",
                    Modifier.padding(vertical = 24.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        items(sonuc, key = { it.soz }) { DeyimKarti(it) { ac(it) } }
        item {
            TextButton(onClick = kaynaklariAc) { Text("Kaynaklar", color = MaterialTheme.colorScheme.secondary) }
        }
    }
}

@Composable
private fun GununKarti(d: Deyim, tikla: () -> Unit) {
    Card(
        onClick = tikla,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Günün deyimi", style = MaterialTheme.typography.labelLarge)
            Text(d.soz, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(d.anlam, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
internal fun DeyimKarti(d: Deyim, tikla: () -> Unit) {
    Card(
        onClick = tikla,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(d.soz, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                d.anlam,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(d.dil ?: d.tur.ad, style = MaterialTheme.typography.labelMedium, color = turRengi(d.tur))
        }
    }
}

@Composable
private fun DetayEkrani(d: Deyim, favori: Boolean, favoriDegisti: () -> Unit, geri: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            GeriDugmesi(geri)
            IconButton(onClick = favoriDegisti) {
                Icon(
                    if (favori) Simgeler.kalpDolu else Simgeler.kalpBos,
                    contentDescription = if (favori) "Favorilerden çıkar" else "Favorilere ekle",
                    tint = MaterialTheme.colorScheme.tertiary,
                )
            }
        }
        Column(Modifier.padding(4.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(d.dil ?: d.tur.ad, style = MaterialTheme.typography.labelLarge, color = turRengi(d.tur))
                Text(d.soz, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            }
            d.birebir?.let { Bolum("Kelimesi kelimesine", it) }
            Bolum("Anlamı", d.anlam)
            Bolum(if (d.tur == Tur.BASKA_DIL) "Türkçedeki karşılığı" else "Bugün nasıl deriz?", d.bugun)
            Bolum("Örnek", d.ornek, italik = true)
            d.koken?.let { Bolum(if (d.tur == Tur.ESKI_DIL) "Sözcüklerin anlamı" else "Nereden geliyor?", it) }
            if (d.koken != null) {
                Text(
                    d.kaynak?.let { "Kaynak: $it" }
                        ?: "Bu açıklama için henüz yazılı kaynak eklenmedi.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun Bolum(baslik: String, metin: String, italik: Boolean = false) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(baslik, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(
            metin,
            style = MaterialTheme.typography.bodyLarge,
            fontStyle = if (italik) FontStyle.Italic else FontStyle.Normal,
        )
    }
}

@Composable
private fun turRengi(tur: Tur): Color = when (tur) {
    Tur.UNUTULAN -> MaterialTheme.colorScheme.tertiary
    Tur.ESKI_DIL -> MaterialTheme.colorScheme.onSurfaceVariant
    Tur.BASKA_DIL -> MaterialTheme.colorScheme.secondary
}
