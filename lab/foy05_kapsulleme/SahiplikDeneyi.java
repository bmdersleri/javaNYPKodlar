public class SahiplikDeneyi {
    public static void main(String[] args) {
        KarisikOgrenci hatice = new KarisikOgrenci("Hatice", 2);
        KarisikOgrenci ahmet = new KarisikOgrenci("Ahmet", 1);

        System.out.println(hatice.getAd() + " — sınıf: " + hatice.getSinif() + ", no: " + hatice.getNumara());
        System.out.println(ahmet.getAd() + " — sınıf: " + ahmet.getSinif() + ", no: " + ahmet.getNumara());
    }
}

class KarisikOgrenci {
    private static int sinif;
    private int sayac;
    private final String ad;
    private final int numara;

    KarisikOgrenci(String ad, int sinif) {
        this.ad = ad;
        KarisikOgrenci.sinif = sinif;
        this.numara = 20240000 + ++sayac;
    }

    String getAd() {
        return ad;
    }

    int getSinif() {
        return sinif;
    }

    int getNumara() {
        return numara;
    }
}
