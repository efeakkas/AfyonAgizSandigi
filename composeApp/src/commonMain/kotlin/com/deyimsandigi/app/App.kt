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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

/** Telefonun geri tuşu. iOS'ta böyle bir tuş olmadığı için orada bir şey yapmaz. */
@Composable
expect fun GeriTusu(geri: () -> Unit)

@OptIn(ExperimentalTime::class)
private fun bugununGunu(): Long =
    (Clock.System.now().epochSeconds + 3 * 3600) / 86_400 // Türkiye saati (UTC+3)

@Composable
fun App() {
    var acikSoz by rememberSaveable { mutableStateOf<String?>(null) }
    var sorgu by rememberSaveable { mutableStateOf("") }
    var tur by rememberSaveable { mutableStateOf<Tur?>(null) }
    val konum = rememberLazyListState()

    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.safeDrawingPadding()) {
            val acik = deyimler.find { it.soz == acikSoz }
            if (acik == null) {
                ListeEkrani(sorgu, { sorgu = it }, tur, { tur = it }, konum) { acikSoz = it.soz }
            } else {
                GeriTusu { acikSoz = null }
                DetayEkrani(acik) { acikSoz = null }
            }
        }
    }
}

@Composable
private fun ListeEkrani(
    sorgu: String,
    sorguDegisti: (String) -> Unit,
    tur: Tur?,
    turDegisti: (Tur?) -> Unit,
    konum: LazyListState,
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
            Text(
                "Deyim Sandığı",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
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
private fun DeyimKarti(d: Deyim, tikla: () -> Unit) {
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
private fun DetayEkrani(d: Deyim, geri: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TextButton(onClick = geri, contentPadding = PaddingValues(horizontal = 4.dp)) {
            Text("‹ Geri", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.titleMedium)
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
