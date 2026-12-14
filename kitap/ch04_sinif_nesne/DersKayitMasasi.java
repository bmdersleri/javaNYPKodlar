public class DersKayitMasasi {
    static void kayitDene(Ogrenci ogrenci, Ders ders) {
        String durum = ogrenci.dersEkle(ders) ? "KABUL" : "RED";
        System.out.println(durum + ": " + ogrenci.ad + " -> " + ders.kod);
    }

    public static void main(String[] args) {
        var hoca = new OgretimUyesi("Elif Cömert", "Doç. Dr.");
        Ders nesneyeYonelik = new Ders("BLM204", "Nesneye Yönelik Programlama", 4, hoca);
        Ders veriYapilari = new Ders("BLM202", "Veri Yapıları", 5, hoca);
        Ders ayrikMatematik = new Ders("MAT201", "Ayrık Matematik", 3);
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "20240001", 2);
        Ogrenci ahmet = new Ogrenci("Ahmet Çifci", "20240002");
        kayitDene(hatice, nesneyeYonelik);
        kayitDene(hatice, veriYapilari);
        kayitDene(hatice, ayrikMatematik);
        kayitDene(ahmet, ayrikMatematik);
        kayitDene(ahmet, nesneyeYonelik);
        System.out.println(nesneyeYonelik.ozetMetni());
        System.out.println(ayrikMatematik.ozetMetni());
        // Aynı Ders nesnesi iki öğrencinin dizisinde paylaşılır
        nesneyeYonelik.kredi = 6;
        hatice.ozetYaz();
        ahmet.ozetYaz();
    }
}

class OgretimUyesi {
    String ad, unvan;

    OgretimUyesi(String ad, String unvan) {
        this.ad = ad;
        this.unvan = unvan;
    }

    String tamAd() { return unvan + " " + ad; }
}

class Ders {
    String kod, ad;
    int kredi;
    OgretimUyesi dersiVeren;

    Ders(String kod, String ad, int kredi, OgretimUyesi dersiVeren) {
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
        this.dersiVeren = dersiVeren;
    }

    // Öğretim üyesi henüz belli değil: null ile ana kurucuya zincirlenir
    Ders(String kod, String ad, int kredi) { this(kod, ad, kredi, null); }

    String ozetMetni() {
        String hocaMetni = dersiVeren == null ? "atanmadı" : dersiVeren.tamAd();
        return kod + " - " + ad + " (" + kredi + " kredi), öğretim üyesi: " + hocaMetni;
    }
}

class Ogrenci {
    String ad, ogrenciNo;
    int sinif;
    int krediSiniri = 10;
    Ders[] kayitliDersler = new Ders[4];
    int dersSayisi;

    Ogrenci(String ad, String ogrenciNo, int sinif) {
        if (ad == null || ad.isBlank() || sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("geçersiz öğrenci bilgisi");
        }
        this.ad = ad;
        this.ogrenciNo = ogrenciNo;
        this.sinif = sinif;
    }

    Ogrenci(String ad, String ogrenciNo) { this(ad, ogrenciNo, 1); }

    boolean dersEkle(Ders ders) {
        if (ders == null || dersSayisi == kayitliDersler.length
                || toplamKredi() + ders.kredi > krediSiniri) {
            return false;
        }
        kayitliDersler[dersSayisi] = ders;
        dersSayisi++;
        return true;
    }

    int toplamKredi() {
        int toplam = 0;
        for (int sira = 0; sira < dersSayisi; sira++) {
            toplam += kayitliDersler[sira].kredi;
        }
        return toplam;
    }

    void ozetYaz() {
        System.out.println(ad + " (" + ogrenciNo + "), sınıf " + sinif + ": "
                + dersSayisi + " ders, " + toplamKredi() + "/" + krediSiniri + " kredi");
    }
}
