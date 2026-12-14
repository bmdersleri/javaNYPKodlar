public class LabKontenjanBaslangic {
    static void kayitDene(Ogrenci ogrenci, Ders ders) {
        String durum = ogrenci.dersEkle(ders) ? "KABUL" : "RED";
        System.out.println(durum + ": " + ogrenci.ad + " -> " + ders.kod);
    }

    public static void main(String[] args) {
        Ders nesneyeYonelik = new Ders("BLM204", "Nesneye Yönelik Programlama", 4);
        Ders ayrikMatematik = new Ders("MAT201", "Ayrık Matematik", 3);
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "20240001");
        Ogrenci ahmet = new Ogrenci("Ahmet Çifci", "20240002");
        Ogrenci yasemin = new Ogrenci("Yasemin Cömert", "20240003");
        kayitDene(hatice, nesneyeYonelik);
        kayitDene(ahmet, nesneyeYonelik);
        kayitDene(yasemin, nesneyeYonelik);
        kayitDene(hatice, ayrikMatematik);
        hatice.ozetYaz();
        ahmet.ozetYaz();
        yasemin.ozetYaz();
    }
}

class Ders {
    String kod, ad;
    int kredi;

    Ders(String kod, String ad, int kredi) {
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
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
        System.out.print(ad + " (" + ogrenciNo + "): " + toplamKredi() + " kredi |");
        for (int sira = 0; sira < dersSayisi; sira++) {
            System.out.print(" " + kayitliDersler[sira].kod);
        }
        System.out.println();
    }
}
