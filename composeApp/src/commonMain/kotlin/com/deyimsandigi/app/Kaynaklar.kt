package com.deyimsandigi.app

/** @param kisa Sözün altında görünen kısa ad. @param kunye Kaynaklar sayfasındaki tam künye (APA). */
enum class Kaynak(val kisa: String, val kunye: String, val adres: String) {
    KARAOGLU_ALAN(
        "Karaoğlu ve Alan, 2022",
        "Karaoğlu, S. ve Alan, N. (2022). Afyonkarahisar ağızlarında eskicil ögeler. RumeliDE Dil ve Edebiyat Araştırmaları Dergisi, (31), 538-549.",
        "https://doi.org/10.29000/rumelide.1221913",
    ),
    TAN(
        "Tan, 2018",
        "Tan, N. (2018). Emirdağ ağzında atasözleri ve deyimler üzerine. Türk Dili, 68(795), 92-101. " +
            "Deyimler, Özcan Türkmen’in Emirdağ Ağzında Atasözleri ve Deyimler (2017) kitabından aktarılmıştır.",
        "https://tdk.gov.tr/wp-content/uploads/2018/03/18_Nail-TAN-_-Emirda%C4%9F-A%C4%9Fz%C4%B1nda-Atas%C3%B6zleri.pdf",
    ),
}

/** Kaynaklar sayfasının başındaki açıklamalar. */
val icerikNotlari = listOf(
    "Sözler ve anlamlar" to
        "Kelimeler, deyimler ve kullanıldıkları yerler aşağıdaki akademik yayınlardan alınmıştır. " +
        "Anlamlar günümüz Türkçesiyle kısaltılarak yeniden yazılmıştır.",
    "Örnek cümleler" to
        "Örnek cümleler bu uygulama için yazılmıştır; yörede kaydedilmiş konuşmalar değildir.",
    "Yazılış" to
        "Yöredeki söyleniş günümüz alfabesiyle sadeleştirilmiştir. Asıl söyleniş için kaynağa bakınız.",
)
