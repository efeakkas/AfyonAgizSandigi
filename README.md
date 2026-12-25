# Afyon Ağız Sandığı

**Türkçe** | [English](#english)

Yöre ağızlarında unutulmaya yüz tutan kelime ve deyimleri bugünün Türkçesiyle açıklayan Android ve iPhone uygulaması. Lise öğrencileri tarafından yürütülen bir **TÜBİTAK 2204-A** araştırma projesi için geliştiriliyor. Önceki adı **Deyim Sandığı**'ydı.

<p>
  <img src="gorseller/liste.png" width="200" alt="Afyonkarahisar sözlerinin listesi ve günün sözü">
  <img src="gorseller/ayarlar.png" width="200" alt="Ayarlar ekranında yöre seçimi">
  <img src="gorseller/detay.png" width="200" alt="Fafatuka kelimesinin anlamı ve başka yöredeki karşılığı">
  <img src="gorseller/test.png" width="200" alt="Çoktan seçmeli test sorusu">
</p>

## Neler var?

- **Yöre seçimi:** Ayarlardan yöre değişince sözler, günün sözü ve test de o yöreye göre değişir.
- **Açıklama:** Her sözün anlamı, örnek cümlesi, kaydedildiği yer ve kaynağı
- **Başka yörelerde ne denir?** Kelebeğe Rize'de *fafatuka*, Kahramanmaraş'ta *elepenek* denmesi gibi
- **Arama:** Söze, anlamına veya ilçeye göre. Büyük harf ve Türkçe karakter fark etmez.
- **Test:** Seçilen yöreden 10 soru
- **Favoriler**, açık ve koyu tema
- İnternet bağlantısı olmadan çalışır, kişisel veri toplamaz.

## Yöreler

| Yöre | Kelime | Deyim | Kaynak |
|---|---:|---:|---|
| Afyonkarahisar | 29 | 19 | [Karaoğlu ve Alan, 2022](https://doi.org/10.29000/rumelide.1221913); [Tan, 2018](https://tdk.gov.tr/wp-content/uploads/2018/03/18_Nail-TAN-_-Emirda%C4%9F-A%C4%9Fz%C4%B1nda-Atas%C3%B6zleri.pdf) |
| Denizli | 35 | 24 | [Büke, 2020](https://dergipark.org.tr/tr/download/article-file/1195868); [Biray, 2009](https://doi.org/10.7827/TurkishStudies.976) |
| Kahramanmaraş | 27 | 20 | [Kirik, 2025](https://doi.org/10.29029/busbed.1763027) |
| Konya | 31 | 11 | [Gürsoy, 2020](https://doi.org/10.47948/efad.817377) |
| Malatya | 39 | 17 | [Gülseren, 2019](https://dergipark.org.tr/tr/download/article-file/911325); [Gülseren, 2016](https://doi.org/10.22464/diyalektolog.72) |
| Rize | 35 | 10 | [Yılmaz Çal ve Altunsu, 2024](https://dergipark.org.tr/tr/pub/turkded/article/1498698) |

Sözler bu yayınlardan alınmış, anlamlar kısaltılarak yeniden yazılmış, söylenişler günümüz alfabesiyle sadeleştirilmiştir. Örnek cümleler uygulama için yazılmıştır; yörede kaydedilmiş konuşmalar değildir. Tam künyeler uygulamadaki **Kaynaklar** sayfasındadır.

## Kurulum

### Android

[Releases](../../releases) sayfasındaki en yeni `.apk` dosyasını telefona indirip açın. Telefon sorarsa bilinmeyen kaynaktan yüklemeye izin verin. Android 8.0 ve üstü gerekir.

Kaynak koddan çalıştırmak için:

1. Repoyu indirip Android Studio'da **File > Open** ile açın (Meerkat Feature Drop 2024.3.2 veya daha yenisi).
2. Gradle eşitlemesinin bitmesini bekleyin. İlk seferde internet gerekir.
3. `composeApp` seçiliyken **Run** düğmesine basın.

### iPhone

[Releases](../../releases) sayfasındaki en yeni `.ipa` dosyasını indirin. Dosya **imzasızdır**, kurmak için Sideloadly gibi bir araçla kendi Apple ID'nizle imzalamanız gerekir. iOS 15 ve üstü gerekir.

## Yeni söz ekleme

Her yörenin sözleri [`yoreler`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/yoreler) klasöründe kendi dosyasındadır. Bir satırı kopyalayıp doldurmanız yeterlidir:

```kotlin
kelime("Sındı", "Makas.", "Kumaşı kesecektim ama sındıyı bulamadım.", kavram = "makas", yer = "Dinar, Evciler")
```

Sıra: söz, anlam, örnek cümle. `yer` sözün kaydedildiği ilçedir. `kavram` isteğe bağlıdır; aynı kavramı taşıyan sözler "Başka yörelerde ne denir?" bölümünde birbirine bağlanır. Yeni bir yayından söz ekliyorsanız künyesini [`Kaynaklar.kt`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Kaynaklar.kt) dosyasına yazın.

## Teknik bilgi

Kotlin ve Compose Multiplatform ile yazıldı. Ekranlar ve sözler `commonMain` içinde ortaktır.

Testleri çalıştırmak için:

```bash
./gradlew :composeApp:testDebugUnitTest
```

Kod her yüklendiğinde GitHub Actions IPA'yı derler ve uygulamayı iPhone simülatöründe açıp kontrol eder.

---

## English

**Afyon Ağız Sandığı** ("The Afyon Dialect Chest", formerly *Deyim Sandığı*) is an Android and iPhone app that explains words and idioms from Turkish regional dialects that are falling out of use. The app itself is in Turkish. It is being developed by high school students for **TÜBİTAK 2204-A**, a national research competition in Türkiye.

### Features

- **Six regions:** Afyonkarahisar, Denizli, Kahramanmaraş, Konya, Malatya and Rize. Changing the region in Settings changes the word list, the word of the day and the quiz.
- **Explanations** with the meaning, an example sentence, the place where the expression was recorded and the source
- **Cross-region links** that show what the same thing is called elsewhere
- **Search** by expression, meaning or district
- **Quiz** with 10 questions from the selected region
- **Favourites**, light and dark themes
- Works offline and collects no personal data

The 196 words and 101 idioms come from the academic publications listed in the table above. Meanings were shortened and rewritten, and spellings were simplified to the standard alphabet. The example sentences were written for the app and are not recorded speech.

### Installation

**Android 8.0 or later:** Download the latest `.apk` from the [Releases](../../releases) page and open it on your phone. Allow installation from unknown sources if asked.

**iPhone, iOS 15 or later:** Download the latest `.ipa` from the same page. The file is **unsigned**, so you need to sign it with your own Apple ID using a tool such as Sideloadly.

**From source:** Open the repository in Android Studio (Meerkat Feature Drop 2024.3.2 or later), wait for the Gradle sync to finish, select `composeApp` and press **Run**.

### Technical details

The app is written in Kotlin with Compose Multiplatform. The screens and data are shared between both platforms in `commonMain`. Each region has its own file in [`yoreler`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/yoreler).
