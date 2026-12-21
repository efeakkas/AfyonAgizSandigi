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

## iOS
Ekranlar ve deyimler `commonMain` içinde ortaktır. IPA için ayrıca bir Xcode projesi,
bir Mac (veya bulutta macOS) ve imzalama için Apple hesabı gerekir.
