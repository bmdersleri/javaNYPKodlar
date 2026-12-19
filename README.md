# javaNYPKodlar

*Java ile Nesneye Yönelik Programlama* kitabının ve *Laboratuvar Kitabı*nın kaynak kodları.
Kitaplardaki QR kodları bu depodaki bölüm ve föy klasörlerine bağlanır.

- Kitap: <https://github.com/bmdersleri/javaNYP/releases>
- Laboratuvar Kitabı: <https://github.com/bmdersleri/javaNYPLab/releases>

## Çalıştırma

Kodlar JDK 25 ile denenmiştir. Her klasörün README dosyasındaki **Tür** sütunu,
örneğin nasıl çalıştırılacağını gösterir:

| Tür | Komut |
|---|---|
| çalıştırılabilir | `java DosyaAdi.java` (tek dosya, derleme adımı gerekmez) |
| derlenir (main yok) | `javac -d out DosyaAdi.java` (giriş metodu yoktur, çalıştırılmaz) |
| bilerek derleme hatası | `javac DosyaAdi.java` (`derleme_hatasi_ornekleri/` klasörlerinde; derleyici hata verir) |
| proje ve çok dosyalı örnekler | Ek A `ders-kayit/`, Bölüm 5 `paket_ornegi/`, Bölüm 14 `junit/`, Föy 14 `cozumler/junit/`: klasörün kendi README dosyasındaki komutlar |

JUnit testleri için `junit-platform-console-standalone-1.13.4.jar` dosyası gerekir; ilgili README
indirme bağlantısını ve Linux/macOS ile Windows komutlarını verir.

## Kitap

| Bölüm | Konu | Dosya |
|---|---|---:|
| [Bölüm 1](kitap/ch01_java_giris) | Java'ya Giriş: JDK, JVM ve İlk Program | 9 |
| [Bölüm 2](kitap/ch02_tipler_kontrol) | Tipler, Operatörler ve Kontrol Yapıları | 10 |
| [Bölüm 3](kitap/ch03_metot_dizi_bellek) | Metotlar, Diziler ve Bellek Modeli | 11 |
| [Bölüm 4](kitap/ch04_sinif_nesne) | Sınıf ve Nesne | 9 |
| [Bölüm 5](kitap/ch05_kapsulleme) | Kapsülleme, Erişim Belirleyiciler ve Paketler | 9 |
| [Bölüm 6](kitap/ch06_kalitim) | Kalıtım | 10 |
| [Bölüm 7](kitap/ch07_cok_bicimlilik) | Çok Biçimlilik ve Object Sınıfı | 11 |
| [Bölüm 8](kitap/ch08_soyut_arayuz) | Soyut Sınıflar ve Arayüzler | 11 |
| [Bölüm 9](kitap/ch09_istisna) | İstisna Yönetimi | 11 |
| [Bölüm 10](kitap/ch10_generics_koleksiyon) | Generics ve Koleksiyonlar | 13 |
| [Bölüm 11](kitap/ch11_lambda_fonksiyonel) | Lambda İfadeleri ve Fonksiyonel Arayüzler | 11 |
| [Bölüm 12](kitap/ch12_modern_java) | Modern Java Yapıları: enum, record, sealed ve Pattern Matching | 13 |
| [Bölüm 13](kitap/ch13_tasarim_ilkeleri) | Tasarım İlkeleri ve Tasarım Kalıplarına Giriş | 13 |
| [Bölüm 14](kitap/ch14_dosya_test) | Dosya İşlemleri, Birim Testi ve Bütünleştirme | 12 |
| [Ek A](kitap/ek_a_ders_kayit_projesi) | Ek A: Uçtan Uca Proje — Üniversite Ders Kayıt Sistemi | 37 |
| [Ek B](kitap/ek_b_kurulum) | Ek B: Kurulum Kılavuzu (JDK 25, IDE, JShell, JUnit) | 1 |
| [Ek C](kitap/ek_c_csharp_python_java) | Ek C: C# ve Python'dan Java'ya Karşılaştırma Rehberi | 6 |
| [Ek D](kitap/ek_d_uml) | Ek D: UML Sınıf Diyagramı Rehberi | 7 |

## Laboratuvar Kitabı

| Föy | Konu | Dosya |
|---|---|---:|
| [Föy 1](lab/foy01_java_giris) | Java'ya Giriş: JDK, JVM ve İlk Program | 9 |
| [Föy 2](lab/foy02_tipler_kontrol) | Tipler, Operatörler ve Kontrol Yapıları | 9 |
| [Föy 3](lab/foy03_metot_dizi_bellek) | Metotlar, Diziler ve Bellek Modeli | 10 |
| [Föy 4](lab/foy04_sinif_nesne) | Sınıf ve Nesne | 10 |
| [Föy 5](lab/foy05_kapsulleme) | Kapsülleme, Erişim Belirleyiciler ve Paketler | 8 |
| [Föy 6](lab/foy06_kalitim) | Kalıtım | 8 |
| [Föy 7](lab/foy07_cok_bicimlilik) | Çok Biçimlilik ve Object Sınıfı | 8 |
| [Föy 8](lab/foy08_soyut_arayuz) | Soyut Sınıflar ve Arayüzler | 8 |
| [Föy 9](lab/foy09_istisna) | İstisna Yönetimi | 9 |
| [Föy 10](lab/foy10_generics_koleksiyon) | Generics ve Koleksiyonlar | 9 |
| [Föy 11](lab/foy11_lambda_fonksiyonel) | Lambda İfadeleri ve Fonksiyonel Arayüzler | 8 |
| [Föy 12](lab/foy12_modern_java) | Modern Java Yapıları: enum, record, sealed ve Pattern Matching | 8 |
| [Föy 13](lab/foy13_tasarim_ilkeleri) | Tasarım İlkeleri ve Tasarım Kalıplarına Giriş | 8 |
| [Föy 14](lab/foy14_dosya_test) | Dosya İşlemleri, Birim Testi ve Bütünleştirme | 8 |

## Lisans

Kodlar eğitim amaçlı serbestçe kullanılabilir; kaynak gösterilmesi rica olunur.

## Baskı kodları ve çıktı denetimi

[JNYP 0.2.7 ve JNYPLAB 0.1.3 için sabit kaynak](https://github.com/bmdersleri/javaNYPKodlar/tree/a14efb424bb5c89bd987988704ee1b59ffbc4092). Yerel etiketler `jnyp-v0.2.7` ve `jnyplab-v0.1.3` aynı ağacı gösterir. Bu eski ağacın içinde yeni denetimler yoktur.

Güncel çalışma için depoyu bütün olarak indirin. Her föyün `testler/README.md` dosyası, kendi uygulamanızı çözüm koduna gerek duymadan sınama komutunu verir. JDK 25 yeterlidir. Föy 14’ün ayrıca JUnit kurulumu vardır.
