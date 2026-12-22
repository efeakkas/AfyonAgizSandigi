# Deyim Sandığı

**Türkçe** | [English](#english)

Unutulmaya yüz tutan kelime, deyim ve atasözlerini açıklayan Android ve iPhone uygulaması.

Afyonkarahisar merkez ve ilçelerindeki yöresel sözleri derlemeyi amaçlayan bir **TÜBİTAK 2204-A** lise araştırma projesi için geliştiriliyor.

> **Şu anki durum (0.1.1):** Uygulama çalışıyor, ancak içindeki 40 deyim genel örneklerdir; Afyonkarahisar'dan derlenmemiştir. Derlenen sözler eklendikçe bunların yerini alacak.

## Neler var?

- **Arama:** Deyime veya anlamına göre arama
- **Açıklama:** Anlamı, örnek cümlesi, bugünkü karşılığı ve biliniyorsa kökeni
- **Günün deyimi**
- **Favoriler**
- **Test:** 10 soruluk "Bu deyim ne anlama gelir?" testi
- **Kaynaklar** sayfası
- Açık ve koyu tema

## Planlananlar

- Afyonkarahisar'dan derlenen kelime, deyim ve atasözleri
- İlçeye göre filtreleme
- QR kodla açılan etkileşimli kültür haritası

## Kurulum

### Android

[Releases](../../releases) sayfasındaki `DeyimSandigi-0.1.1.apk` dosyasını telefona indirip açın. Telefon sorarsa bilinmeyen kaynaktan yüklemeye izin verin. Android 8.0 ve üstü gerekir.

Kaynak koddan çalıştırmak için:

1. Repoyu indirip Android Studio'da **File > Open** ile açın (Meerkat Feature Drop 2024.3.2 veya daha yenisi).
2. Gradle eşitlemesinin bitmesini bekleyin. İlk seferde internet gerekir.
3. `composeApp` seçiliyken **Run** düğmesine basın.

### iPhone

[Releases](../../releases) sayfasındaki `DeyimSandigi-0.1.1.ipa` dosyasını indirin. Dosya **imzasızdır**, kurmak için Sideloadly gibi bir araçla kendi Apple ID'nizle imzalamanız gerekir.

iOS 15 ve üstü gerekir. Uygulama iPhone simülatöründe denendi, gerçek telefonda henüz denenmedi.

## Yeni söz ekleme

[`Deyimler.kt`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Deyimler.kt) dosyasındaki kalıplardan birini kopyalayıp doldurun. Başka bir yeri değiştirmeniz gerekmez. `kaynak` alanını doldurursanız uygulama, köken bilgisinin altında kaynağı gösterir.

## Teknik bilgi

Kotlin ve Compose Multiplatform ile yazıldı. Ekranlar ve sözler `commonMain` içinde ortaktır.

Testleri çalıştırmak için:

```bash
./gradlew :composeApp:testDebugUnitTest
```

Kod her yüklendiğinde GitHub Actions IPA'yı derler ve uygulamayı iPhone simülatöründe açıp kontrol eder.

---

## English

**Deyim Sandığı** ("The Idiom Chest") is an Android and iPhone app that explains Turkish words, idioms and proverbs that are falling out of use. The app itself is in Turkish.

It is being developed for a high school research project for **TÜBİTAK 2204-A**, a national research competition in Türkiye. The project aims to collect local expressions from the city of Afyonkarahisar and its districts.

> **Current status (0.1.1):** The app works, but its 40 idioms are general examples and were not collected in Afyonkarahisar. They will be replaced as local expressions are collected.

### Features

- **Search** by idiom or meaning
- **Explanations** with the meaning, an example sentence, the present-day equivalent and, where known, the origin
- **Idiom of the day**
- **Favourites**
- **Quiz** with 10 questions
- **Sources** page
- Light and dark themes

### Planned

- Words, idioms and proverbs collected in Afyonkarahisar
- Filtering by district
- An interactive culture map opened with QR codes

### Installation

**Android 8.0 or later:** Download `DeyimSandigi-0.1.1.apk` from the [Releases](../../releases) page and open it on your phone. Allow installation from unknown sources if asked.

**iPhone, iOS 15 or later:** Download `DeyimSandigi-0.1.1.ipa` from the same page. The file is **unsigned**, so you need to sign it with your own Apple ID using a tool such as Sideloadly. It has been tested in the iPhone simulator, but not yet on a real phone.

**From source:** Open the repository in Android Studio (Meerkat Feature Drop 2024.3.2 or later), wait for the Gradle sync to finish, select `composeApp` and press **Run**.

### Technical details

The app is written in Kotlin with Compose Multiplatform. The screens and idioms are shared between both platforms in `commonMain`. To add an idiom, copy one of the entries in [`Deyimler.kt`](composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Deyimler.kt) and fill it in.
