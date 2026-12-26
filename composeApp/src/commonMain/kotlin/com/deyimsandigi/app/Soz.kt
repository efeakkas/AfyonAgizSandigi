package com.deyimsandigi.app

enum class Tur(val ad: String) {
    KELIME("Kelime"),
    DEYIM("Deyim"),
}

/**
 * @param anlam  Günümüz Türkçesiyle anlamı
 * @param ornek  Uygulama için yazılmış örnek cümle
 * @param yer    Sözün kaydedildiği ilçe
 */
data class Soz(
    val tur: Tur,
    val soz: String,
    val anlam: String,
    val ornek: String,
    val yer: String,
    val kaynak: Kaynak,
)

/** Sozler.kt dosyasındaki `kelime(...)` ve `deyim(...)` satırlarını listeye çevirir. */
class SozListesi {
    val sozler = mutableListOf<Soz>()

    fun kelime(soz: String, anlam: String, ornek: String, yer: String, kaynak: Kaynak = Kaynak.KARAOGLU_ALAN) {
        sozler += Soz(Tur.KELIME, soz, anlam, ornek, yer, kaynak)
    }

    fun deyim(soz: String, anlam: String, ornek: String, yer: String, kaynak: Kaynak) {
        sozler += Soz(Tur.DEYIM, soz, anlam, ornek, yer, kaynak)
    }
}

private val harfler = mapOf(
    'I' to 'i', 'İ' to 'i', 'ı' to 'i', 'ş' to 's', 'ğ' to 'g', 'ç' to 'c',
    'ö' to 'o', 'ü' to 'u', 'â' to 'a', 'î' to 'i', 'û' to 'u',
    '’' to '\'',
)

/** "Üsküdar", "USKUDAR" ve "uskudar" aynı sonucu versin diye harfleri sadeleştirir. */
fun sade(metin: String): String = buildString {
    for (h in metin.trim()) {
        val kucuk = harfler[h] ?: h.lowercaseChar()
        append(harfler[kucuk] ?: kucuk)
    }
}

/** Söz, anlam ve ilçe içinde arar. [tur] null ise hem kelimelere hem deyimlere bakar. */
fun ara(liste: List<Soz>, sorgu: String, tur: Tur?): List<Soz> {
    val s = sade(sorgu)
    return liste.filter { d ->
        (tur == null || d.tur == tur) && listOf(d.soz, d.anlam, d.yer).any { s in sade(it) }
    }
}

private const val ALFABE = "abcçdefgğhıijklmnoöprsştuüvyz"

/** Türk alfabesine göre sıralar: "ç" harfi "c"den, "ş" harfi "s"den sonra gelir. */
fun alfabetik(liste: List<Soz>): List<Soz> = liste.sortedBy { d ->
    d.soz.map { h ->
        val kucuk = when (h) { 'I' -> 'ı'; 'İ' -> 'i'; 'â' -> 'a'; else -> h.lowercaseChar() }
        'a' + (ALFABE.indexOf(kucuk) + 1)
    }.joinToString("")
}

/** Her gün sıradaki sözü verir; liste bitince başa döner. */
fun gununSozu(liste: List<Soz>, gun: Long): Soz = liste[gun.mod(liste.size)]
