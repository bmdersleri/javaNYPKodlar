// File: KayitMasasi.java
// Örnek main: alan, kurucu ve main hangi sırayla çalışır?
class KayitMasasi {

    // Alanlar nesne üretilirken ilk değerlerini alır
    String masaAdi = "Kayit masasi";
    int acikDersSayisi = 3;

    // Kurucu, main'den önce çalışır ve alanı değiştirir
    KayitMasasi() {
        IO.println("Kurucu: " + masaAdi);
        acikDersSayisi = acikDersSayisi + 1;
    }

    // static olmayan, parametresiz giriş noktası
    void main() {
        IO.println("main: acik ders sayisi " + acikDersSayisi);
        IO.println(masaAdi + " hazir.");
    }
}
