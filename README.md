# Afyon Ağız Sandığı

**Türkçe** | [English](#english)

Afyonkarahisar merkez ve ilçelerinin ağzında unutulmaya yüz tutan kelime ve deyimleri bugünün Türkçesiyle açıklayan Android ve iPhone uygulaması. Lise öğrencileri tarafından yürütülen bir **TÜBİTAK 2204-A** araştırma projesi için geliştiriliyor. Önceki adı **Deyim Sandığı**'ydı.

<p>
  <img src="gorseller/liste.png" width="200" alt="Afyonkarahisar sözlerinin listesi ve günün sözü">
  <img src="gorseller/arama.png" width="200" alt="Şuhut ilçesinde kaydedilen sözlerin aranması">
  <img src="gorseller/detay.png" width="200" alt="Sındı kelimesinin anlamı, örneği ve kaydedildiği ilçeler">
  <img src="gorseller/test.png" width="200" alt="Çoktan seçmeli test sorusu">
</p>

## Neler var?

- **29 kelime ve 19 deyim:** Her sözün anlamı, örnek cümlesi, kaydedildiği ilçe ve kaynağı
- **Arama:** Söze, anlamına veya ilçeye göre. Büyük harf ve Türkçe karakter fark etmez.
- **Günün sözü**
- **Test:** 10 soruluk "Ne anlama gelir?" testi
- **Favoriler**, açık ve koyu tema
- İnternet bağlantısı olmadan çalışır, kişisel veri toplamaz.

## Kaynaklar

- Kelimeler: [Karaoğlu ve Alan, 2022](https://doi.org/10.29000/rumelide.1221913), "Afyonkarahisar ağızlarında eskicil ögeler"
- Deyimler: [Tan, 2018](https://tdk.gov.tr/wp-content/uploads/2018/03/18_Nail-TAN-_-Emirda%C4%9F-A%C4%9Fz%C4%B1nda-Atas%C3%B6zleri.pdf), "Emirdağ ağzında atasözleri ve deyimler üzerine"

Anlamlar kısaltılarak yeniden yazılmış, söylenişler günümüz alfabesiyle sadeleştirilmiştir. Örnek cümleler uygulama için yazılmıştır; yörede kaydedilmiş konuşmalar değildir. Tam künyeler uygulamadaki **Kaynaklar** sayfasındadır.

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

Sözler [`Sozler.kt`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Sozler.kt) dosyasındadır. Bir satırı kopyalayıp doldurmanız yeterlidir:

```kotlin
kelime("Sındı", "Makas.", "Kumaşı kesecektim ama sındıyı bulamadım.", yer = "Dinar, Evciler")
```

Sıra: söz, anlam, örnek cümle. `yer` sözün kaydedildiği ilçedir. Yeni bir yayından söz ekliyorsanız künyesini [`Kaynaklar.kt`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Kaynaklar.kt) dosyasına yazın.

## Teknik bilgi

Kotlin ve Compose Multiplatform ile yazıldı. Ekranlar ve sözler `commonMain` içinde ortaktır.

Testleri çalıştırmak için:

```bash
./gradlew :composeApp:testDebugUnitTest
```

Kod her yüklendiğinde GitHub Actions IPA'yı derler ve uygulamayı iPhone simülatöründe açıp kontrol eder.

---

## English

**Afyon Ağız Sandığı** ("The Afyon Dialect Chest", formerly *Deyim Sandığı*) is an Android and iPhone app that explains words and idioms from the dialect of Afyonkarahisar, a province in western Türkiye, that are falling out of use. The app itself is in Turkish. It is being developed by high school students for **TÜBİTAK 2204-A**, a national research competition in Türkiye.

### Features

- **29 words and 19 idioms**, each with its meaning, an example sentence, the district where it was recorded and the source
- **Search** by expression, meaning or district
- **Expression of the day**
- **Quiz** with 10 questions
- **Favourites**, light and dark themes
- Works offline and collects no personal data

The words and idioms come from the two publications listed above. Meanings were shortened and rewritten, and spellings were simplified to the standard alphabet. The example sentences were written for the app and are not recorded speech.

### Installation

**Android 8.0 or later:** Download the latest `.apk` from the [Releases](../../releases) page and open it on your phone. Allow installation from unknown sources if asked.

**iPhone, iOS 15 or later:** Download the latest `.ipa` from the same page. The file is **unsigned**, so you need to sign it with your own Apple ID using a tool such as Sideloadly.

**From source:** Open the repository in Android Studio (Meerkat Feature Drop 2024.3.2 or later), wait for the Gradle sync to finish, select `composeApp` and press **Run**.

### Technical details

The app is written in Kotlin with Compose Multiplatform. The screens and data are shared between both platforms in `commonMain`. The expressions are in [`Sozler.kt`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Sozler.kt).
