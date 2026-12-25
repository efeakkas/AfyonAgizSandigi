package com.deyimsandigi.app

enum class Tur(val ad: String) {
    KELIME("Kelime"),
    DEYIM("Deyim"),
}

/** @param derlemeYeri Ana kaynaktaki sözlerin derlendiği yer. Söz başka yerdense kaydına ayrıca `yer` yazılır. */
enum class Yore(val ad: String, val derlemeYeri: String, val kaynak: Kaynak) {
    AFYON("Afyonkarahisar", "İlçeler ve merkez", Kaynak.KARAOGLU_ALAN),
    DENIZLI("Denizli", "Tavas, Çağırgan", Kaynak.BUKE),
    KAHRAMANMARAS("Kahramanmaraş", "Türkoğlu", Kaynak.KIRIK),
    KONYA("Konya", "Derebucak, Gencek", Kaynak.GURSOY),
    MALATYA("Malatya", "Malatya yöresi", Kaynak.GULSEREN),
    RIZE("Rize", "Merkez, Ketenli köyü", Kaynak.YILMAZCAL_ALTUNSU),
}

/**
 * @param anlam  Günümüz Türkçesiyle anlamı
 * @param ornek  Uygulama için yazılmış örnek cümle
 * @param yer    Sözün kaydedildiği ilçe ya da köy
 * @param kavram Aynı şeye başka yörede ne dendiğini bulmak için ortak ad: "kelebek" gibi
 */
data class Soz(
    val yore: Yore,
    val tur: Tur,
    val soz: String,
    val anlam: String,
    val ornek: String,
    val yer: String,
    val kaynak: Kaynak,
    val kavram: String? = null,
) {
    /** Aynı söz iki yörede de olabilir; favoriler bu yüzden yöreyle birlikte saklanır. */
    val kimlik: String get() = "${yore.name}:$soz"
}

/** Yöre dosyalarındaki `kelime(...)` ve `deyim(...)` satırlarını listeye çevirir. */
class SozListesi(private val yore: Yore) {
    internal val sozler = mutableListOf<Soz>()

    fun kelime(
        soz: String, anlam: String, ornek: String,
        kavram: String? = null, yer: String = yore.derlemeYeri, kaynak: Kaynak = yore.kaynak,
    ) { sozler += Soz(yore, Tur.KELIME, soz, anlam, ornek, yer, kaynak, kavram) }

    fun deyim(
        soz: String, anlam: String, ornek: String,
        kavram: String? = null, yer: String = yore.derlemeYeri, kaynak: Kaynak = yore.kaynak,
    ) { sozler += Soz(yore, Tur.DEYIM, soz, anlam, ornek, yer, kaynak, kavram) }
}

fun yoreSozleri(yore: Yore, icerik: SozListesi.() -> Unit): List<Soz> = SozListesi(yore).apply(icerik).sozler

val butunSozler: List<Soz> = afyon + denizli + kahramanmaras + konya + malatya + rize

private val yoreyeGore: Map<Yore, List<Soz>> = butunSozler.groupBy { it.yore }

fun sozler(yore: Yore): List<Soz> = yoreyeGore.getValue(yore)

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

/** Aynı kavramın öbür yörelerdeki karşılıkları. */
fun digerYorelerde(s: Soz): List<Soz> =
    if (s.kavram == null) emptyList() else butunSozler.filter { it.kavram == s.kavram && it.yore != s.yore }
