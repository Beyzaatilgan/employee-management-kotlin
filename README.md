# Çalışanlar Yönetim Projesi 👥

Android tabanlı çalışan yönetim uygulaması. Kotlin ile geliştirilmiş, encapsulation, filter ve map operasyonlarını gösteren öğrenim projesidir.

## 📋 Proje Hakkında

Bu proje, Kotlin programlama dilinde veri kapsülleme (encapsulation), liste filtreleme ve fonksiyonel programlama konseptlerini öğrenmek için geliştirilmiştir.

## ✨ Özellikler

- **Encapsulation (Kapsülleme)**: Çalışan verilerinin güvenli yönetimi
- **Veri Erişim Kontrolü**: 
  - İsim bilgisi sadece okunabilir (`val`)
  - Maaş bilgisi `private` - sadece `maasGoster()` fonksiyonu ile erişilebilir
- **Liste Filtreleme**: `filter()` ve `map()` fonksiyonları ile veri işleme
- **ArrayList Kullanımı**: Çalışan listelerinin yönetimi

## 🛠️ Kullanılan Teknolojiler

- Kotlin
- Android SDK
- AndroidX
- Material Design Components

## 📱 Uygulama Yapısı

### Calisanlar Sınıfı

```kotlin
class Calisanlar(
    val isim: String,          // Sadece okunabilir
    maas: Int,                 // Private olarak saklanır
    var departman: String,     // Okunabilir ve yazılabilir
    var yas: Int              // Okunabilir ve yazılabilir
)
```

**Özellikler:**
- `isim`: Değiştirilemez (immutable)
- `_maas`: Dışarıdan erişilemez (private)
- `maasGoster()`: Maaş bilgisine erişim fonksiyonu
- `departman` ve `yas`: Değiştirilebilir (mutable)

### MainActivity

Uygulama aşağıdaki işlemleri gerçekleştirir:

1. **10 çalışan oluşturma** ve listeye ekleme
2. **Filtreleme 1**: Yaşı 30'dan büyük ve departmanı "yazılım" olan çalışanların maaşları
3. **Filtreleme 2**: Yaşı 25'ten küçük olan çalışanların isimleri

## 💡 Kod Örnekleri

### Yaşı 30'dan Büyük ve Departmanı Yazılım Olanlar

```kotlin
val liste1 = calisanlarListesi
    .filter { it.yas > 30 && it.departman == "yazılım" }
    .map { it.maasGoster() }
```

**Sonuç**: `[300]` (Sadece Atıl bu koşulu sağlar)

### Yaşı 25'ten Küçük Olanların İsimleri

```kotlin
val liste2 = calisanlarListesi
    .filter { it.yas < 25 }
    .map { it.isim }
```

**Sonuç**: `[Beyza, Melike, Büşra]`


## 📚 Öğrenilen Konseptler

- ✅ Kotlin sınıf yapısı ve constructor kullanımı
- ✅ `val` vs `var` farkı
- ✅ Private değişkenler ve encapsulation
- ✅ `filter()` fonksiyonu ile liste filtreleme
- ✅ `map()` fonksiyonu ile veri dönüşümü
- ✅ Lambda expressions kullanımı
- ✅ ArrayList işlemleri





