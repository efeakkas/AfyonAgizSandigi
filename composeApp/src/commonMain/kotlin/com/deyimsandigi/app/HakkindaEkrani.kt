package com.deyimsandigi.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp

@Composable
internal fun HakkindaEkrani(kaynaklariAc: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Baslik("Hakkında")
        Text(
            "Afyon Ağız Sandığı, Afyonkarahisar merkez ve ilçelerinin ağzında unutulmaya yüz tutan kelime ve " +
                "deyimleri bugünün Türkçesiyle açıklar.",
        )
        Text(
            "Şu anda ${sozler.count { it.tur == Tur.KELIME }} kelime ve ${sozler.count { it.tur == Tur.DEYIM }} deyim var. " +
                "Uygulama internet bağlantısı olmadan çalışır ve kişisel veri toplamaz.",
        )
        OutlinedButton(onClick = kaynaklariAc, modifier = Modifier.fillMaxWidth()) {
            Text("Kaynakları gör", color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
internal fun KaynaklarEkrani(geri: () -> Unit) {
    val tarayici = LocalUriHandler.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        GeriDugmesi(geri)
        Column(Modifier.padding(4.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Baslik("Kaynaklar")
            icerikNotlari.forEach { (baslik, metin) -> Bolum(baslik, metin) }
            AltBaslik("Yayınlar")
            Kaynak.entries.forEach { k ->
                Column {
                    Text(k.kunye, style = MaterialTheme.typography.bodyMedium)
                    TextButton(
                        // Telefonda tarayıcı yoksa bağlantı açılmaz ama uygulama kapanmaz.
                        onClick = { runCatching { tarayici.openUri(k.adres) } },
                        contentPadding = PaddingValues(0.dp),
                    ) { Text("Yayını aç", color = MaterialTheme.colorScheme.secondary) }
                }
            }
        }
    }
}
