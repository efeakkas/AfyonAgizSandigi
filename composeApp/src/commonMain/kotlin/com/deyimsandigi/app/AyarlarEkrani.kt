package com.deyimsandigi.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
internal fun AyarlarEkrani(yore: Yore, yoreDegisti: (Yore) -> Unit, kaynaklariAc: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Baslik("Ayarlar")
        AltBaslik("Yöre")
        Text(
            "Sözler, günün sözü ve test seçtiğin yöreye göre değişir.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        ) {
            Column(Modifier.selectableGroup()) {
                Yore.entries.forEach { y -> YoreSatiri(y, y == yore) { yoreDegisti(y) } }
            }
        }
        Spacer(Modifier.height(4.dp))
        AltBaslik("Uygulama hakkında")
        Text(
            "Afyon Ağız Sandığı, yöre ağızlarında unutulmaya yüz tutan kelime ve deyimleri bugünün Türkçesiyle " +
                "açıklar. İnternet bağlantısı olmadan çalışır.",
        )
        OutlinedButton(onClick = kaynaklariAc, modifier = Modifier.fillMaxWidth()) {
            Text("Kaynakları gör", color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
private fun YoreSatiri(yore: Yore, secili: Boolean, sec: () -> Unit) {
    val liste = sozler(yore)
    Row(
        Modifier.fillMaxWidth()
            .selectable(selected = secili, role = Role.RadioButton, onClick = sec)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(
            selected = secili,
            onClick = null,
            colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.secondary),
        )
        Column {
            Text(yore.ad, style = MaterialTheme.typography.titleMedium)
            Text(
                "${liste.count { it.tur == Tur.KELIME }} kelime, ${liste.count { it.tur == Tur.DEYIM }} deyim",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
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
