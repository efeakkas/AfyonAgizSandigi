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
        val afyon = sozler(Yore.AFYON)
        listOf("SINDI", "sındı", "sindi", "  Sındı ").forEach {
            assertEquals("Sındı", ara(afyon, it, null).single().soz)
        }
        assertEquals("Kel Üsü’ye tıraş olmak", ara(afyon, "KEL USU'YE", null).single().soz)
        assertEquals("Âleyzaman", ara(sozler(Yore.KONYA), "aleyzaman", null).single().soz)
    }

    @Test
    fun anlamVeIlceyleAranir() {
        val afyon = sozler(Yore.AFYON)
        assertEquals("Belek", ara(afyon, "davetiye", null).single().soz)
        val suhut = ara(afyon, "suhut", null)
        assertTrue(suhut.size > 5 && suhut.all { "Şuhut" in it.yer })
    }

    @Test
    fun herYoreYalnizcaKendiSozleriniVerir() {
        Yore.entries.forEach { y ->
            val liste = sozler(y)
            assertTrue(liste.all { it.yore == y })
            Tur.entries.forEach { t ->
                val s = ara(liste, "", t)
                assertTrue(s.size >= 10 && s.all { it.tur == t }, "$y $t")
            }
        }
        assertTrue(ara(sozler(Yore.AFYON), "fafatuka", null).isEmpty())
        assertEquals(butunSozler.size, Yore.entries.sumOf { sozler(it).size })
    }

    @Test
    fun turkAlfabesineGoreSiralar() {
        val liste = alfabetik(sozler(Yore.AFYON)).map { it.soz }
        assertTrue(liste.indexOf("Cıngırdaklı arabaya binmek") < liste.indexOf("Çalımı taş yarıyor"))
        assertTrue(liste.indexOf("Seyremek") < liste.indexOf("Sındı"))
        assertTrue(liste.indexOf("Gırak") < liste.indexOf("Golan"))
        assertEquals(sozler(Yore.AFYON).toSet().size, liste.size)
    }

    @Test
    fun gununSozuSirayiIzlerVeBasaDoner() {
        val liste = sozler(Yore.RIZE)
        assertEquals(liste[0], gununSozu(liste, 0))
        assertEquals(liste[1], gununSozu(liste, 1))
        assertEquals(liste[0], gununSozu(liste, liste.size.toLong()))
    }

    @Test
    fun verilerEksiksizdir() {
        assertEquals(butunSozler.size, butunSozler.map { it.kimlik }.toSet().size, "Aynı söz bir yöreye iki kez eklenmiş")
        butunSozler.forEach { s ->
            assertTrue(listOf(s.soz, s.anlam, s.ornek, s.yer).all { it.isNotBlank() && it == it.trim() }, s.kimlik)
            assertTrue(s.anlam.last() in ".!?”", s.kimlik)
            assertTrue(s.ornek.last() in ".!?", s.kimlik)
        }
    }

    @Test
    fun ortakKavramlarEnAzIkiYoredeVardir() {
        val kavramli = butunSozler.filter { it.kavram != null }
        assertTrue(kavramli.isNotEmpty())
        kavramli.forEach { assertTrue(digerYorelerde(it).isNotEmpty(), "${it.kimlik}: ${it.kavram}") }
        val rizeKelebek = sozler(Yore.RIZE).single { it.soz == "Fafatuka" }
        assertEquals(listOf("Elepenek"), digerYorelerde(rizeKelebek).map { it.soz })
    }

    @Test
    fun testSorulariGecerlidir() {
        Yore.entries.forEach { y ->
            repeat(100) { no ->
                val sorular = testUret(sozler(y), no)
                assertEquals(SORU_SAYISI, sorular.map { it.soz }.toSet().size)
                sorular.forEach {
                    assertEquals(4, it.secenekler.toSet().size)
                    assertTrue(it.dogru in 0..3)
                    assertEquals(y, it.soz.yore)
                }
                assertEquals(sorular, testUret(sozler(y), no))
                assertEquals(SORU_SAYISI, dogruSayisi(sorular, sorular.joinToString("") { it.dogru.toString() }))
                assertEquals(0, dogruSayisi(sorular, sorular.joinToString("") { ((it.dogru + 1) % 4).toString() }))
            }
        }
    }

    @Test
    fun yoreSecimiSaklanir() {
        val depo = SahteDepo()
        assertEquals(Yore.AFYON, depo.yoreOku())
        depo.yoreYaz(Yore.RIZE)
        assertEquals(Yore.RIZE, depo.yoreOku())
        assertEquals(Yore.AFYON, SahteDepo("yore" to "BILINMEYEN").yoreOku())
    }

    @Test
    fun favorilerYoreyleSaklanir() {
        val depo = SahteDepo()
        assertEquals(emptySet(), depo.favorileriOku())
        // "Sındı" hem Afyonkarahisar'da hem Malatya'da var; biri öbürünü favori yapmamalı.
        depo.favorileriYaz(setOf("AFYON:Sındı", "RIZE:Fafatuka"))
        assertEquals(setOf("AFYON:Sındı", "RIZE:Fafatuka"), depo.favorileriOku())
        // 0.1.1 sürümünden kalan kayıtlar uygulamayı bozmaz.
        assertEquals(emptySet(), SahteDepo("favoriler" to "Şapa oturmak\nİpe un sermek").favorileriOku())
    }
}
