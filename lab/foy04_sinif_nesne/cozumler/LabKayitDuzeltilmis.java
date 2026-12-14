public class LabKayitDuzeltilmis {
    public static void main(String[] args) {
        Ders nesneyeYonelik = new Ders("BLM204", "Nesneye Yönelik Programlama", 4);
        Ders ayrikMatematik = new Ders("MAT201", "Ayrık Matematik");
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "20240001", 2);
        hatice.dersEkle(nesneyeYonelik);
        hatice.dersEkle(ayrikMatematik);
        // Kopya kurucu ayrı bir nesne üretir
        Ogrenci gelecekYil = new Ogrenci(hatice);
        gelecekYil.sinif = hatice.sinif + 1;
        hatice.ozetYaz();
        gelecekYil.ozetYaz();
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

    // Kredisi belirtilmeyen ders için 3 kredi varsayılır
    Ders(String kod, String ad) {
        this(kod, ad, 3);
    }
}

class Ogrenci {
    String ad, ogrenciNo;
    int sinif;
    Ders[] kayitliDersler = new Ders[4];
    int dersSayisi;

    Ogrenci(String ad, String ogrenciNo, int sinif) {
        this.ad = ad;
        this.ogrenciNo = ogrenciNo;
        this.sinif = sinif;
    }

    // Kopya kurucu: kendi dizisine aynı derslerin referanslarını yazar
    Ogrenci(Ogrenci baska) {
        this(baska.ad, baska.ogrenciNo, baska.sinif);
        for (int sira = 0; sira < baska.dersSayisi; sira++) {
            dersEkle(baska.kayitliDersler[sira]);
        }
    }

    void dersEkle(Ders ders) {
        kayitliDersler[dersSayisi] = ders;
        dersSayisi++;
    }

    int toplamKredi() {
        int toplam = 0;
        for (int sira = 0; sira < dersSayisi; sira++) {
            toplam += kayitliDersler[sira].kredi;
        }
        return toplam;
    }

    void ozetYaz() {
        System.out.println(ad + " (" + ogrenciNo + "), sınıf " + sinif + ", toplam kredi " + toplamKredi());
        for (int sira = 0; sira < dersSayisi; sira++) {
            Ders ders = kayitliDersler[sira];
            System.out.println("  " + ders.kod + " - " + ders.ad + " (" + ders.kredi + " kredi)");
        }
    }
}
