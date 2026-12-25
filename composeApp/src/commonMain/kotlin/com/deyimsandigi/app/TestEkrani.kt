package com.deyimsandigi.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

const val SORU_SAYISI = 10

data class Soru(val soz: Soz, val secenekler: List<String>) {
    val dogru: Int get() = secenekler.indexOf(soz.anlam)
}

/** Aynı [testNo] hep aynı testi üretir; ekran dönse de sorular değişmez. */
fun testUret(liste: List<Soz>, testNo: Int, adet: Int = SORU_SAYISI): List<Soru> {
    val r = Random(testNo)
    return liste.shuffled(r).take(adet).map { d ->
        // Yanlış şıklar önce aynı türden seçilir; yoksa kelime ile deyim kolayca ayırt edilir.
        val yanlislar = liste.filter { it.anlam != d.anlam }.shuffled(r).sortedBy { it.tur != d.tur }
            .map { it.anlam }.distinct().take(3)
        Soru(d, (yanlislar + d.anlam).shuffled(r))
    }
}

/** [cevaplar]: her soruda seçilen şıkkın numarası, örneğin "0312". */
fun dogruSayisi(sorular: List<Soru>, cevaplar: String): Int =
    cevaplar.indices.count { cevaplar[it].digitToInt() == sorular[it].dogru }

@Composable
internal fun TestEkrani(
    yore: Yore,
    testNo: Int,
    cevaplar: String,
    cevapla: (Int) -> Unit,
    yeniden: () -> Unit,
    ac: (Soz) -> Unit,
) {
    val sorular = remember(yore, testNo) { testUret(sozler(yore), testNo) }
    // Cevaptan sonra kullanıcı "Sıradaki" diyene kadar aynı soruda kalırız.
    var soruNo by rememberSaveable(testNo) { mutableStateOf(cevaplar.length) }

    key(soruNo) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (soruNo >= sorular.size) Sonuc(sorular, cevaplar, yeniden, ac)
            else SoruIcerigi(sorular[soruNo], soruNo, yore, sorular.size, cevaplar.getOrNull(soruNo)?.digitToInt(), cevapla) {
                soruNo++
            }
        }
    }
}

@Composable
private fun SoruIcerigi(soru: Soru, no: Int, yore: Yore, toplam: Int, secilen: Int?, cevapla: (Int) -> Unit, sonraki: () -> Unit) {
    val renk = MaterialTheme.colorScheme
    Text("${yore.ad} · Soru ${no + 1} / $toplam", style = MaterialTheme.typography.labelLarge, color = renk.onSurfaceVariant)
    Text("Bu ${if (soru.soz.tur == Tur.DEYIM) "deyim" else "kelime"} ne anlama gelir?", style = MaterialTheme.typography.bodyLarge)
    Baslik(soru.soz.soz)
    Spacer(Modifier.height(4.dp))
    soru.secenekler.forEachIndexed { i, metin ->
        val dogruSik = secilen != null && i == soru.dogru
        val yanlisSecim = secilen == i && i != soru.dogru
        OutlinedCard(
            onClick = { if (secilen == null) cevapla(i) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.outlinedCardColors(containerColor = renk.surfaceContainer),
            border = BorderStroke(
                if (dogruSik || yanlisSecim) 2.dp else 1.dp,
                when { dogruSik -> renk.secondary; yanlisSecim -> renk.tertiary; else -> renk.outline },
            ),
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(metin, style = MaterialTheme.typography.bodyLarge)
                if (dogruSik) Text("Doğru cevap", color = renk.secondary, style = MaterialTheme.typography.labelLarge)
                if (yanlisSecim) Text("Senin cevabın", color = renk.tertiary, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
    if (secilen != null) {
        Button(onClick = sonraki, modifier = Modifier.fillMaxWidth()) {
            Text(if (no + 1 == toplam) "Sonucu gör" else "Sıradaki soru")
        }
    }
}

@Composable
private fun Sonuc(sorular: List<Soru>, cevaplar: String, yeniden: () -> Unit, ac: (Soz) -> Unit) {
    val dogru = dogruSayisi(sorular, cevaplar)
    Baslik("$dogru / ${sorular.size} doğru")
    Button(onClick = yeniden, modifier = Modifier.fillMaxWidth()) { Text("Yeni test") }
    val yanlislar = sorular.filterIndexed { i, s -> cevaplar[i].digitToInt() != s.dogru }
    if (yanlislar.isEmpty()) {
        Text("Hepsini bildin!", style = MaterialTheme.typography.bodyLarge)
    } else {
        AltBaslik("Tekrar bakmak istersen")
        yanlislar.forEach { s -> SozKarti(s.soz) { ac(s.soz) } }
    }
}
