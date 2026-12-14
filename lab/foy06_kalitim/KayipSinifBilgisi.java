public class KayipSinifBilgisi {
    public static void main(String[] args) {
        HataOgrencisi hatice = new HataOgrencisi("Hatice", 2);
        System.out.println("Mevcut ekran: " + hatice.tanitim());
        System.out.println("Yeni deneme: " + hatice.tanitim("Danışman"));
    }
}

class HataKisisi {
    private final String ad;

    HataKisisi(String ad) {
        this.ad = ad;
    }

    public String tanitim() {
        return "Kişi: " + ad;
    }
}

final class HataOgrencisi extends HataKisisi {
    private final int sinif;

    HataOgrencisi(String ad, int sinif) {
        super(ad);
        this.sinif = sinif;
    }

    public String tanitim(String ekran) {
        return ekran + " — " + super.tanitim() + " — sınıf: " + sinif;
    }
}
