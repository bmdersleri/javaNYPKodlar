public class LabKayitNotu {
    public static void main(String[] args) {
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş");
        Ders nesneyeYonelik = new Ders("BLM204");
        Kayit birinci = new Kayit(hatice, nesneyeYonelik, 60, 80);
        Kayit ikinci = new Kayit(hatice, new Ders("MAT201"), 30, 45);
        System.out.println(birinci.ozetMetni());
        System.out.println(ikinci.ozetMetni());
        System.out.println("Aynı öğrenci: " + (birinci.ogrenci == ikinci.ogrenci));
    }
}

class Ogrenci {
    String ad;
    Ogrenci(String ad) { this.ad = ad; }
}

class Ders {
    String kod;
    Ders(String kod) { this.kod = kod; }
}

class Kayit {
    Ogrenci ogrenci;
    Ders ders;
    int vizeNotu, finalNotu;

    Kayit(Ogrenci ogrenci, Ders ders, int vizeNotu, int finalNotu) {
        this.ogrenci = ogrenci;
        this.ders = ders;
        this.vizeNotu = vizeNotu;
        this.finalNotu = finalNotu;
    }

    // Vize yüzde 40, final yüzde 60 ağırlıklıdır
    double ortalama() {
        return (40 * vizeNotu + 60 * finalNotu) / 100.0;
    }

    boolean gectiMi() {
        return ortalama() >= 50;
    }

    String ozetMetni() {
        String durum = gectiMi() ? "geçti" : "kaldı";
        return ogrenci.ad + " - " + ders.kod + ": ortalama " + ortalama() + ", " + durum;
    }
}
