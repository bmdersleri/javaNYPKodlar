public class DuzeltilmisTanitim {
    public static void main(String[] args) {
        TamOgrenci hatice = new TamOgrenci("Hatice", 2);
        System.out.println("Mevcut ekran: " + hatice.tanitim());
        System.out.println("Yeni deneme: " + hatice.tanitim("Danışman"));
    }
}

class TemelTanitim {
    private final String ad;

    TemelTanitim(String ad) {
        this.ad = ad;
    }

    public String tanitim() {
        return "Kişi: " + ad;
    }
}

final class TamOgrenci extends TemelTanitim {
    private final int sinif;

    TamOgrenci(String ad, int sinif) {
        super(ad);
        this.sinif = sinif;
    }

    @Override
    public String tanitim() {
        return super.tanitim() + " — sınıf: " + sinif;
    }

    public String tanitim(String ekran) {
        return ekran + " — " + tanitim();
    }
}
