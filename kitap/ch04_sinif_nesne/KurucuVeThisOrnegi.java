public class KurucuVeThisOrnegi {
    public static void main(String[] args) {
        Ogrenci birinciOgrenci = new Ogrenci("Hatice Kırbaş", "20240001", 2);
        Ogrenci ikinciOgrenci = new Ogrenci("Ahmet Çifci", "20240002");
        birinciOgrenci.ozetYaz();
        ikinciOgrenci.ozetYaz();
        try {
            new Ogrenci("Utku Çifci", "20240004", 7);
        } catch (IllegalArgumentException hata) {
            System.out.println("Nesne oluşmadı: " + hata.getMessage());
        }
    }
}

class Ogrenci {
    String ad, ogrenciNo;
    int sinif;
    Ogrenci(String ad, String ogrenciNo, int sinif) {
        if (sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("sınıf 1 ile 4 arasında olmalı: " + sinif);
        }
        this.ad = ad;
        this.ogrenciNo = ogrenciNo;
        this.sinif = sinif;
    }
    // Aşırı yüklenmiş kurucu: işi ana kurucuya devreder
    Ogrenci(String ad, String ogrenciNo) { this(ad, ogrenciNo, 1); }
    void ozetYaz() { System.out.println(ad + " (" + ogrenciNo + ") sınıf: " + sinif); }
}
