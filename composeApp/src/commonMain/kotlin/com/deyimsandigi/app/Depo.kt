package com.deyimsandigi.app

/** Ayarları ve favorileri telefonda saklar. Android ve iOS kendi saklama yöntemini verir. */
interface Depo {
    fun oku(anahtar: String): String
    fun yaz(anahtar: String, metin: String)
}

private const val YORE = "yore"
private const val FAVORILER = "favoriler"

/** Kayıt yoksa ya da tanınmıyorsa Afyonkarahisar ile başlar. */
fun Depo.yoreOku(): Yore = Yore.entries.find { it.name == oku(YORE) } ?: Yore.AFYON

fun Depo.yoreYaz(yore: Yore) = yaz(YORE, yore.name)

/** Uygulamadan çıkarılmış sözler favorilerden de düşer. */
fun Depo.favorileriOku(): Set<String> {
    val kayitli = oku(FAVORILER).split('\n').toSet()
    return butunSozler.map { it.kimlik }.filter { it in kayitli }.toSet()
}

fun Depo.favorileriYaz(favoriler: Set<String>) = yaz(FAVORILER, favoriler.joinToString("\n"))
