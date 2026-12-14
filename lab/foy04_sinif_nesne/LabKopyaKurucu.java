public class LabKopyaKurucu {
    public static void main(String[] args) {
        Ogrenci asilOgrenci = new Ogrenci("Hatice Kırbaş", 2);
        Ogrenci sahteKopya = asilOgrenci;
        sahteKopya.sinif = 4;
        System.out.println("Asıl sınıf: " + asilOgrenci.sinif);
        Ogrenci gercekKopya = new Ogrenci(asilOgrenci);
        gercekKopya.sinif = 1;
        System.out.println("Asıl sınıf: " + asilOgrenci.sinif);
        System.out.println("Kopya sınıf: " + gercekKopya.sinif);
        System.out.println("Aynı ad nesnesi: " + (asilOgrenci.ad == gercekKopya.ad));
    }
}

class Ogrenci {
    String ad;
    int sinif;

    Ogrenci(String ad, int sinif) {
        this.ad = ad;
        this.sinif = sinif;
    }

    // Kopya kurucu: başka bir Ogrenci'nin alanlarını yeni nesneye aktarır
    Ogrenci(Ogrenci baska) {
        this(baska.ad, baska.sinif);
    }
}
