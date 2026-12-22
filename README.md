# Deyim Sandığı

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

1. Repoyu indirip Android Studio'da **File > Open** ile açın (Meerkat Feature Drop 2024.3.2 veya daha yenisi).
2. Gradle eşitlemesinin bitmesini bekleyin. İlk seferde internet gerekir.
3. `composeApp` seçiliyken **Run** düğmesine basın.

Android 8.0 ve üstünde çalışır.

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
