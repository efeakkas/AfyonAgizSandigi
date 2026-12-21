package com.deyimsandigi.app

/** Favorileri telefonda saklar. Android ve iOS kendi saklama yöntemini verir. */
interface Depo {
    fun oku(): String
    fun yaz(metin: String)
}

fun favorileriCoz(metin: String): Set<String> = metin.split('\n').filter { it.isNotBlank() }.toSet()

fun favorileriYaz(favoriler: Set<String>): String = favoriler.joinToString("\n")
