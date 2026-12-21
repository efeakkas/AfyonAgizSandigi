package com.deyimsandigi.app

enum class Tur(val ad: String) {
    UNUTULAN("Unutulan"),
    ESKI_DIL("Eski dil"),
    BASKA_DIL("Başka diller"),
}

/**
 * @param bugun  Aynı şeyi bugün nasıl söyleriz / Türkçedeki karşılığı
 * @param koken  Hikâyesi veya sözcüklerin açıklaması. Kesin olmayanlar "Rivayete göre" diye başlar.
 * @param dil    Yalnızca başka dillerdeki deyimlerde: "İngilizce" gibi
 * @param birebir Yalnızca başka dillerdeki deyimlerde: kelimesi kelimesine çevirisi
 * @param kaynak  Köken bilgisinin alındığı yayın. Boşsa uygulama "kaynakla doğrulanmadı" diye belirtir.
 */
data class Deyim(
    val soz: String,
    val tur: Tur,
    val anlam: String,
    val ornek: String,
    val bugun: String,
    val koken: String? = null,
    val dil: String? = null,
    val birebir: String? = null,
    val kaynak: String? = null,
)

private val harfler = mapOf(
    'I' to 'i', 'İ' to 'i', 'ı' to 'i', 'ş' to 's', 'ğ' to 'g', 'ç' to 'c',
    'ö' to 'o', 'ü' to 'u', 'â' to 'a', 'î' to 'i', 'û' to 'u', 'à' to 'a', 'é' to 'e',
)

/** "Üsküdar", "USKUDAR" ve "uskudar" aynı sonucu versin diye harfleri sadeleştirir. */
fun sade(metin: String): String = buildString {
    for (h in metin.trim()) {
        val kucuk = harfler[h] ?: h.lowercaseChar()
        append(harfler[kucuk] ?: kucuk)
    }
}

/** [tur] null ise bütün türlerde arar. */
fun ara(liste: List<Deyim>, sorgu: String, tur: Tur?): List<Deyim> {
    val s = sade(sorgu)
    return liste.filter { d ->
        (tur == null || d.tur == tur) &&
            listOfNotNull(d.soz, d.anlam, d.bugun, d.dil, d.birebir).any { s in sade(it) }
    }
}

/** Her gün sıradaki deyimi verir; liste bitince başa döner. */
fun gununDeyimi(liste: List<Deyim>, gun: Long): Deyim = liste[gun.mod(liste.size)]
