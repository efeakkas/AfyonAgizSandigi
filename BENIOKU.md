# Deyim Sandığı

Unutulan, eski dille söylenen ve başka dillerdeki deyimleri açıklayan uygulama.

## Android'de çalıştırma
1. Android Studio'da **File > Open** ile bu klasörü (`DeyimSandigi`) açın.
2. Gradle eşitlemesinin bitmesini bekleyin (ilk seferde internet gerekir).
3. Üstte `composeApp` seçiliyken **Run** düğmesine basın.

Android Studio Meerkat Feature Drop (2024.3.2) veya daha yeni bir sürüm gerekir.

## Deyim ekleme
`composeApp/src/commonMain/kotlin/com/deyimsandigi/app/Deyimler.kt` dosyasındaki
kalıplardan birini kopyalayıp doldurun. Başka bir yeri değiştirmeniz gerekmez.

`kaynak` alanını doldurursanız uygulama köken bilgisinin altında kaynağı gösterir.

## iOS ve IPA
Ekranlar ve deyimler `commonMain` içinde ortaktır, iPhone için ayrıca yazılmaz.
GitHub'a her yüklemede bulut Mac, IPA'yı kendiliğinden çıkarır:
**Actions > IPA > son çalışma > Artifacts > DeyimSandigi-ipa**.

IPA imzasızdır. iPhone'a kurmak için Sideloadly gibi bir araçla kendi Apple ID'nizle
imzalamanız gerekir. App Store için ücretli Apple geliştirici hesabı gerekir.
