public class OgrenciSinifiTemel {
    public static void main(String[] args) {
        // Alan atanmadan oluşturulan nesnede varsayılan değerler görünür
        Ogrenci bosOgrenci = new Ogrenci();
        System.out.println("Varsayılan: " + bosOgrenci.ad + ", " + bosOgrenci.sinif
                + ", " + bosOgrenci.notOrtalamasi);
        // Aynı sınıftan iki nesne: alan değerleri her nesneye özgüdür
        Ogrenci birinciOgrenci = new Ogrenci();
        birinciOgrenci.ad = "Hatice Kırbaş";
        birinciOgrenci.sinif = 2;
        Ogrenci ikinciOgrenci = new Ogrenci();
        ikinciOgrenci.ad = "Ahmet Çifci";
        ikinciOgrenci.sinif = 1;
        // Metot, çağrıldığı nesnenin alanlarıyla çalışır
        birinciOgrenci.sinifiArtir();
        birinciOgrenci.ozetYaz();
        ikinciOgrenci.ozetYaz();
    }
}

class Ogrenci {
    String ad;
    int sinif;
    double notOrtalamasi;

    void sinifiArtir() { sinif = sinif + 1; }

    void ozetYaz() { System.out.println(ad + " | sınıf: " + sinif); }
}
