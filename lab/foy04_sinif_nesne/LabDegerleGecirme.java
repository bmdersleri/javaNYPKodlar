public class LabDegerleGecirme {
    static void ortalamaGuncelle(Ogrenci ogrenci, double yeniOrtalama) {
        ogrenci.notOrtalamasi = yeniOrtalama;
    }

    static void referansiDegistirmeDene(Ogrenci ogrenci) {
        ogrenci = new Ogrenci("Geçici Öğrenci");
        ogrenci.notOrtalamasi = 0.0;
    }

    static void sinifiArtir(int sinif) {
        sinif = sinif + 1;
    }

    public static void main(String[] args) {
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş");
        int sinif = 2;
        ortalamaGuncelle(hatice, 3.4);
        referansiDegistirmeDene(hatice);
        sinifiArtir(sinif);
        System.out.println(hatice.ad + ", ortalama: " + hatice.notOrtalamasi + ", sınıf: " + sinif);
    }
}

class Ogrenci {
    String ad;
    double notOrtalamasi;

    Ogrenci(String ad) {
        this.ad = ad;
    }
}
