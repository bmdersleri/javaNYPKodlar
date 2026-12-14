// File: DersKayitBaslat.java
// Örnek main: JVM önce nesneyi üretir, sonra main'i bu nesne üzerinde çağırır
class DersKayitBaslat {

    // Static olmayan alan: örnek main içinden doğrudan erişilebilir
    String sistemAdi = "Universite Ders Kayit Sistemi";

    // Kurucu: JVM main'den önce bunu çalıştırır
    DersKayitBaslat() {
        IO.println("Nesne uretildi.");
    }

    // static olmayan, parametresiz main: Java 25'te geçerli bir giriş noktasıdır
    void main() {
        IO.println(sistemAdi + " baslatildi.");
    }
}
