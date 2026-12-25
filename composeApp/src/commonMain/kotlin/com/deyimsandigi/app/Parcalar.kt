package com.deyimsandigi.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Birden çok ekranda kullanılan parçalar.

@Composable
internal fun Baslik(metin: String) = Text(
    metin,
    Modifier.semantics { heading() },
    style = MaterialTheme.typography.headlineMedium,
    fontWeight = FontWeight.Bold,
)

@Composable
internal fun AltBaslik(metin: String) = Text(
    metin,
    Modifier.semantics { heading() },
    style = MaterialTheme.typography.titleMedium,
    fontWeight = FontWeight.SemiBold,
)

@Composable
internal fun GeriDugmesi(geri: () -> Unit) {
    TextButton(onClick = geri, contentPadding = PaddingValues(horizontal = 4.dp)) {
        Text("‹ Geri", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
internal fun Bolum(baslik: String, metin: String, italik: Boolean = false) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(baslik, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(
            metin,
            style = MaterialTheme.typography.bodyLarge,
            fontStyle = if (italik) FontStyle.Italic else FontStyle.Normal,
        )
    }
}

/** @param yoreGoster Farklı yörelerin sözleri yan yanaysa yörenin adı da yazılır. */
@Composable
internal fun SozKarti(s: Soz, yoreGoster: Boolean = false, tikla: () -> Unit) {
    Card(
        onClick = tikla,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(s.soz, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                s.anlam,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                if (yoreGoster) "${s.tur.ad} · ${s.yore.ad}" else s.tur.ad,
                style = MaterialTheme.typography.labelMedium,
                color = turRengi(s.tur),
            )
        }
    }
}

@Composable
internal fun turRengi(tur: Tur): Color = when (tur) {
    Tur.KELIME -> MaterialTheme.colorScheme.secondary
    Tur.DEYIM -> MaterialTheme.colorScheme.tertiary
}
