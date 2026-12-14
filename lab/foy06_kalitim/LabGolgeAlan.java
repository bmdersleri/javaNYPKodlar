public class LabGolgeAlan {
    public static void main(String[] args) {
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "Hatice Y.");
        System.out.println("Üst metot: " + hatice.kisiAdi());
        System.out.println("Alt metot: " + hatice.raporAdi());
        System.out.println("İki alan: " + hatice.ikiAlan());
    }
}

class Kisi {
    protected String ad;

    Kisi(String ad) {
        this.ad = ad;
    }

    String kisiAdi() {
        return ad;
    }
}

final class Ogrenci extends Kisi {
    private String ad;

    Ogrenci(String kisiAdi, String raporAdi) {
        super(kisiAdi);
        this.ad = raporAdi;
    }

    String raporAdi() {
        return ad;
    }

    String ikiAlan() {
        return super.ad + " / " + this.ad;
    }
}
