public class LabKontenjanliKayit {
    static void kayitDene(Ogrenci ogrenci, Ders ders) {
        String durum = ogrenci.dersEkle(ders) ? "KABUL" : "RED";
        System.out.println(durum + ": " + ogrenci.ad + " -> " + ders.kod
                + " (boş yer: " + (ders.kontenjan - ders.kayitliSayi) + ")");
    }

    public static void main(String[] args) {
        Ders nesneyeYonelik = new Ders("BLM204", "Nesneye Yönelik Programlama", 4);
        Ders ayrikMatematik = new Ders("MAT201", "Ayrık Matematik");
        try {
            new Ders("BLM999", "Deneme Dersi", 12);
        } catch (IllegalArgumentException hata) {
            System.out.println("Ders oluşmadı: " + hata.getMessage());
        }
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "20240001");
        Ogrenci ahmet = new Ogrenci("Ahmet Çifci", "20240002");
        Ogrenci yasemin = new Ogrenci("Yasemin Cömert", "20240003");
        kayitDene(hatice, nesneyeYonelik);
        kayitDene(ahmet, nesneyeYonelik);
        kayitDene(yasemin, nesneyeYonelik);
        kayitDene(hatice, ayrikMatematik);
        System.out.println("Ahmet BLM204 çıkardı mı: " + ahmet.dersCikar(nesneyeYonelik));
        System.out.println("Ahmet BLM204 yine çıkardı mı: " + ahmet.dersCikar(nesneyeYonelik));
        kayitDene(yasemin, nesneyeYonelik);
        hatice.ozetYaz();
        ahmet.ozetYaz();
        yasemin.ozetYaz();
    }
}

class Ders {
    String kod, ad;
    int kredi;
    int kontenjan = 2;
    int kayitliSayi;

    Ders(String kod, String ad, int kredi) {
        if (kredi < 1 || kredi > 8) {
            throw new IllegalArgumentException("kredi 1 ile 8 arasında olmalı: " + kredi);
        }
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
    }

    // Kredisi belirtilmeyen ders için 3 kredi varsayılır
    Ders(String kod, String ad) {
        this(kod, ad, 3);
    }

    boolean yerVarMi() {
        return kayitliSayi < kontenjan;
    }
}

class Ogrenci {
    String ad, ogrenciNo;
    int krediSiniri = 10;
    Ders[] kayitliDersler = new Ders[4];
    int dersSayisi;

    Ogrenci(String ad, String ogrenciNo) {
        this.ad = ad;
        this.ogrenciNo = ogrenciNo;
    }

    boolean dersEkle(Ders ders) {
        if (ders == null || dersSayisi == kayitliDersler.length
                || toplamKredi() + ders.kredi > krediSiniri || !ders.yerVarMi()) {
            return false;
        }
        kayitliDersler[dersSayisi] = ders;
        dersSayisi++;
        ders.kayitliSayi++;
        return true;
    }

    // Dersi referansla arar, sonraki yuvaları bir sola kaydırır
    boolean dersCikar(Ders ders) {
        for (int sira = 0; sira < dersSayisi; sira++) {
            if (kayitliDersler[sira] == ders) {
                for (int kaydir = sira; kaydir < dersSayisi - 1; kaydir++) {
                    kayitliDersler[kaydir] = kayitliDersler[kaydir + 1];
                }
                kayitliDersler[dersSayisi - 1] = null;
                dersSayisi--;
                ders.kayitliSayi--;
                return true;
            }
        }
        return false;
    }

    int toplamKredi() {
        int toplam = 0;
        for (int sira = 0; sira < dersSayisi; sira++) {
            toplam += kayitliDersler[sira].kredi;
        }
        return toplam;
    }

    void ozetYaz() {
        System.out.print(ad + " (" + ogrenciNo + "): " + toplamKredi() + " kredi |");
        for (int sira = 0; sira < dersSayisi; sira++) {
            System.out.print(" " + kayitliDersler[sira].kod);
        }
        System.out.println();
    }
}
