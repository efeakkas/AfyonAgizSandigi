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
    BUKE(
        "Büke, 2020",
        "Büke, H. (2020). Denizli ağzından Derleme Sözlüğüne katkılar. SDÜ Fen-Edebiyat Fakültesi Sosyal Bilimler Dergisi, (50), 131-148.",
        "https://dergipark.org.tr/tr/download/article-file/1195868",
    ),
    BIRAY(
        "Biray, 2009",
        "Biray, N. (2009). Denizli ağzından Derleme Sözlüğü’ne katkılar. Turkish Studies, 4(8), 747-776.",
        "https://doi.org/10.7827/TurkishStudies.976",
    ),
    KIRIK(
        "Kirik, 2025",
        "Kirik, E. (2025). Kahramanmaraş/Türkoğlu ağzından Derleme Sözlüğü’ne katkılar. Bingöl Üniversitesi Sosyal Bilimler Enstitüsü Dergisi, (30), 18-49.",
        "https://doi.org/10.29029/busbed.1763027",
    ),
    GURSOY(
        "Gürsoy, 2020",
        "Gürsoy, A. (2020). Gencek (Konya-Derebucak) kasabası ağzından Derleme Sözlüğüne katkılar. Karamanoğlu Mehmetbey Üniversitesi Edebiyat Fakültesi Dergisi, 3(2), 288-297.",
        "https://doi.org/10.47948/efad.817377",
    ),
    GULSEREN(
        "Gülseren, 2019",
        "Gülseren, C. (2019). Malatya yöresi ağızlarında Eski Türkçeden bugüne ulaşan Türkçe sözler. USBAD Uluslararası Sosyal Bilimler Akademi Dergisi, 1(2), 5-13.",
        "https://dergipark.org.tr/tr/download/article-file/911325",
    ),
    GULSEREN_2016(
        "Gülseren, 2016",
        "Gülseren, C. (2016). Malatya’dan Derleme Sözlüğü’ne katkılar. Diyalektolog, (12), 47-55.",
        "https://doi.org/10.22464/diyalektolog.72",
    ),
    YILMAZCAL_ALTUNSU(
        "Yılmaz Çal ve Altunsu, 2024",
        "Yılmaz Çal, G. ve Altunsu, A. (2024). Rize Ketenli Köyü ağzından Derleme Sözlüğü’ne katkılar. Recep Tayyip Erdoğan Üniversitesi Fen-Edebiyat Fakültesi Türk Dili ve Edebiyatı Dergisi, 5(1), 58-89.",
        "https://dergipark.org.tr/tr/pub/turkded/article/1498698",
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
    "Kelime ve deyim ayrımı" to
        "Kaynakların bir bölümü deyimleri ayrıca listelemez. Orada geçen kalıplaşmış söz öbekleri " +
        "uygulamada deyim olarak gösterilmiştir.",
)
