import java.util.ArrayList;
import java.util.List;

class OgretimUyesi {
    private final String ad;

    OgretimUyesi(String ad) {
        this.ad = ad;
    }

    String getAd() {
        return ad;
    }
}

class Ders {
    private final String kod;
    private OgretimUyesi dersiVeren;

    Ders(String kod) {
        this.kod = kod;
    }

    void ata(OgretimUyesi uye) {
        dersiVeren = uye;
    }

    String getKod() {
        return kod;
    }
}

class Ogrenci {
    private final List<Ders> kayitliDersler = new ArrayList<>();

    void kaydol(Ders ders) {
        kayitliDersler.add(ders);
    }
}
