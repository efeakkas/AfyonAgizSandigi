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
}
