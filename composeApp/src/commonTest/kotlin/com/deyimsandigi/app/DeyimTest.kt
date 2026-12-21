package com.deyimsandigi.app

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DeyimTest {
    @Test
    fun turkceHarfFarkiAramayiBozmaz() {
        listOf("İPE UN", "ipe un", "IPE UN", "  İpe Un ").forEach {
            assertEquals("İpe un sermek", ara(deyimler, it, null).single().soz)
        }
        assertEquals("Zıvanadan çıkmak", ara(deyimler, "ZIVANADAN CIK", null).single().soz)
        assertEquals("Şapa oturmak", ara(deyimler, "sapa otur", null).single().soz)
    }

    @Test
    fun turFiltresiCalisir() {
        assertEquals(deyimler.size, ara(deyimler, "", null).size)
        Tur.entries.forEach { t ->
            val s = ara(deyimler, "", t)
            assertTrue(s.isNotEmpty() && s.all { it.tur == t })
        }
        assertTrue(ara(deyimler, "almanca", Tur.UNUTULAN).isEmpty())
        assertEquals(2, ara(deyimler, "almanca", null).size)
    }

    @Test
    fun gununDeyimiSirayiIzlerVeBasaDoner() {
        assertEquals(deyimler[0], gununDeyimi(deyimler, 0))
        assertEquals(deyimler[1], gununDeyimi(deyimler, 1))
        assertEquals(deyimler[0], gununDeyimi(deyimler, deyimler.size.toLong()))
    }

    @Test
    fun verilerEksiksizdir() {
        assertEquals(deyimler.size, deyimler.map { it.soz }.toSet().size, "Aynı deyim iki kez eklenmiş")
        deyimler.forEach { d ->
            assertTrue(listOf(d.soz, d.anlam, d.ornek, d.bugun).all { it.isNotBlank() }, d.soz)
            assertEquals(d.tur == Tur.BASKA_DIL, d.dil != null && d.birebir != null, d.soz)
        }
    }

    @Test
    fun testSorulariGecerlidir() {
        repeat(200) { no ->
            val sorular = testUret(deyimler, no)
            assertEquals(SORU_SAYISI, sorular.map { it.deyim }.toSet().size)
            sorular.forEach {
                assertEquals(4, it.secenekler.toSet().size)
                assertTrue(it.dogru in 0..3)
            }
            assertEquals(sorular, testUret(deyimler, no))
            assertEquals(SORU_SAYISI, dogruSayisi(sorular, sorular.joinToString("") { it.dogru.toString() }))
            assertEquals(0, dogruSayisi(sorular, sorular.joinToString("") { ((it.dogru + 1) % 4).toString() }))
        }
    }

    @Test
    fun favorilerKaydedilipGeriOkunur() {
        val secilen = setOf("Derdini Marko Paşa'ya anlat", "Şapa oturmak")
        assertEquals(secilen, favorileriCoz(favorileriYaz(secilen)))
        assertEquals(emptySet(), favorileriCoz(""))
        assertEquals(emptySet(), favorileriCoz(favorileriYaz(emptySet())))
    }
}
