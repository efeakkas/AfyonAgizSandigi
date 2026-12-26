package com.deyimsandigi.app

/** Favorileri telefonda saklar. Android ve iOS kendi saklama yöntemini verir. */
interface Depo {
    fun oku(anahtar: String): String
    fun yaz(anahtar: String, metin: String)
}

private const val FAVORILER = "favoriler"

/** Uygulamadan çıkarılmış sözler favorilerden de düşer. 0.2.0 sürümü sözün başına "AFYON:" yazıyordu. */
fun Depo.favorileriOku(): Set<String> {
    val kayitli = oku(FAVORILER).split('\n').map { it.removePrefix("AFYON:") }.toSet()
    return sozler.map { it.soz }.filter { it in kayitli }.toSet()
}

fun Depo.favorileriYaz(favoriler: Set<String>) = yaz(FAVORILER, favoriler.joinToString("\n"))
