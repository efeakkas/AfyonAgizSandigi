package com.deyimsandigi.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
private fun bugununGunu(): Long =
    (Clock.System.now().epochSeconds + 3 * 3600) / 86_400 // Türkiye saati (UTC+3)

@Composable
internal fun ListeEkrani(
    sorgu: String,
    sorguDegisti: (String) -> Unit,
    tur: Tur?,
    turDegisti: (Tur?) -> Unit,
    konum: LazyListState,
    ac: (Soz) -> Unit,
) {
    val liste = remember { alfabetik(sozler) }
    val sonuc = remember(sorgu, tur) { ara(liste, sorgu, tur) }
    val gunun = remember { gununSozu(sozler, bugununGunu()) }

    LazyColumn(
        state = konum,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Baslik("Afyon Ağız Sandığı")
        }
        if (sorgu.isBlank() && tur == null) {
            item { GununKarti(gunun) { ac(gunun) } }
        }
        item {
            OutlinedTextField(
                value = sorgu,
                onValueChange = sorguDegisti,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Söz, anlam veya ilçe ara") },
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
                        label = { Text("${t?.ad ?: "Tümü"} (${liste.count { t == null || it.tur == t }})") },
                    )
                }
            }
        }
        if (sonuc.isEmpty()) {
            item {
                Text(
                    "Bu aramayla eşleşen söz yok. Daha kısa yazmayı deneyin.",
                    Modifier.padding(vertical = 24.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        items(sonuc, key = { it.soz }) { SozKarti(it) { ac(it) } }
    }
}

@Composable
private fun GununKarti(s: Soz, tikla: () -> Unit) {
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
            Text("Günün sözü", style = MaterialTheme.typography.labelLarge)
            Text(s.soz, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(s.anlam, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
internal fun DetayEkrani(
    s: Soz,
    favori: Boolean,
    favoriDegisti: () -> Unit,
    geri: () -> Unit,
) {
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
                Text(
                    s.tur.ad,
                    style = MaterialTheme.typography.labelLarge,
                    color = turRengi(s.tur),
                )
                Baslik(s.soz)
            }
            Bolum("Anlamı", s.anlam)
            Bolum("Örnek", s.ornek, italik = true)
            Bolum("Nerede kaydedilmiş?", s.yer)
            Text(
                "Kaynak: ${s.kaynak.kisa}. Örnek cümle uygulama için yazılmıştır.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
internal fun FavorilerEkrani(liste: List<Soz>, ac: (Soz) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item { Baslik("Favoriler") }
        if (liste.isEmpty()) {
            item {
                Text(
                    "Henüz favorin yok. Bir sözü açıp sağ üstteki kalbe dokununca burada görünür.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        items(liste, key = { it.soz }) { SozKarti(it) { ac(it) } }
    }
}
