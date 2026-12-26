package com.deyimsandigi.app

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SozTest {
    private class SahteDepo(vararg kayit: Pair<String, String>) : Depo {
        val kayitlar = mutableMapOf(*kayit)
        override fun oku(anahtar: String) = kayitlar[anahtar].orEmpty()
        override fun yaz(anahtar: String, metin: String) { kayitlar[anahtar] = metin }
    }

    @Test
    fun turkceHarfFarkiAramayiBozmaz() {
        listOf("SINDI", "sındı", "sindi", "  Sındı ").forEach {
            assertEquals("Sındı", ara(sozler, it, null).single().soz)
        }
        assertEquals("Kel Üsü’ye tıraş olmak", ara(sozler, "KEL USU'YE", null).single().soz)
    }

    @Test
    fun anlamVeIlceyleAranir() {
        assertEquals("Belek", ara(sozler, "davetiye", null).single().soz)
        val suhut = ara(sozler, "suhut", null)
        assertTrue(suhut.size > 5 && suhut.all { "Şuhut" in it.yer })
    }

    @Test
    fun turFiltresiCalisir() {
        assertEquals(sozler.size, ara(sozler, "", null).size)
        Tur.entries.forEach { t ->
            val s = ara(sozler, "", t)
            assertTrue(s.size >= 10 && s.all { it.tur == t }, "$t")
        }
        assertTrue(ara(sozler, "makas", Tur.DEYIM).isEmpty())
    }

    @Test
    fun turkAlfabesineGoreSiralar() {
        val liste = alfabetik(sozler).map { it.soz }
        assertTrue(liste.indexOf("Cıngırdaklı arabaya binmek") < liste.indexOf("Çalımı taş yarıyor"))
        assertTrue(liste.indexOf("Seyremek") < liste.indexOf("Sındı"))
        assertTrue(liste.indexOf("Gırak") < liste.indexOf("Golan"))
        assertEquals(sozler.size, liste.size)
    }

    @Test
    fun gununSozuSirayiIzlerVeBasaDoner() {
        assertEquals(sozler[0], gununSozu(sozler, 0))
        assertEquals(sozler[1], gununSozu(sozler, 1))
        assertEquals(sozler[0], gununSozu(sozler, sozler.size.toLong()))
    }

    @Test
    fun verilerEksiksizdir() {
        assertEquals(sozler.size, sozler.map { it.soz }.toSet().size, "Aynı söz iki kez eklenmiş")
        sozler.forEach { s ->
            assertTrue(listOf(s.soz, s.anlam, s.ornek, s.yer).all { it.isNotBlank() && it == it.trim() }, s.soz)
            assertTrue(s.anlam.last() in ".!?”", s.soz)
            assertTrue(s.ornek.last() in ".!?", s.soz)
        }
    }

    @Test
    fun testSorulariGecerlidir() {
        repeat(200) { no ->
            val sorular = testUret(sozler, no)
            assertEquals(SORU_SAYISI, sorular.map { it.soz }.toSet().size)
            sorular.forEach {
                assertEquals(4, it.secenekler.toSet().size)
                assertTrue(it.dogru in 0..3)
            }
            assertEquals(sorular, testUret(sozler, no))
            assertEquals(SORU_SAYISI, dogruSayisi(sorular, sorular.joinToString("") { it.dogru.toString() }))
            assertEquals(0, dogruSayisi(sorular, sorular.joinToString("") { ((it.dogru + 1) % 4).toString() }))
        }
    }

    @Test
    fun favorilerSaklanir() {
        val depo = SahteDepo()
        assertEquals(emptySet(), depo.favorileriOku())
        depo.favorileriYaz(setOf("Sındı", "Belek"))
        assertEquals(setOf("Sındı", "Belek"), depo.favorileriOku())
        // Önceki sürümlerden kalan kayıtlar: Afyon sözleri korunur, çıkarılanlar düşer.
        assertEquals(setOf("Sındı"), SahteDepo("favoriler" to "AFYON:Sındı\nRIZE:Fafatuka\nŞapa oturmak").favorileriOku())
    }
}
