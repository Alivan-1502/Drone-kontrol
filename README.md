# 🚁 Drone Kontrol Paneli

Android drone kontrol paneli — Jetpack Compose ile geliştirilmektedir.

## Özellikler
- Batarya takibi
- İrtifa takibi
- Durum göstergesi
- Kalk / İniş / Sıfırla komutları

## Ekran Görüntüsü
![Drone Kontrol](screenshots/DroneProjesiSS.png)

## Süreç Hakkında
Bu proje Kotlin ve Android öğrenme sürecimin ilk adımıdır.
Yapay zeka destekli öğrenme yöntemiyle,
deneme yanılma yaparak geliştirilmiştir.

## Bu Projede Öğrendiklerim
- Kotlin temel syntax (val/var, fonksiyonlar, sınıflar)
- Null safety mantığı (?. ve ?: operatörleri)
- Jetpack Compose ile UI oluşturma
- State yönetimi (remember, mutableStateOf)
- Git & GitHub iş akışı

## Hatalar ve Çözümler
- val/var karışıklığı → değişen veri var, sabit veri val
- suspend fun → delay() normal fonksiyonda kullanılamaz
- Süslü parantez kapanma hatası → her state kendi satırında kapanmalı
- String içi operatör → tırnak içinde ${} kullanılmalı

## Teknolojiler
- Kotlin
- Jetpack Compose
- Android Studio
