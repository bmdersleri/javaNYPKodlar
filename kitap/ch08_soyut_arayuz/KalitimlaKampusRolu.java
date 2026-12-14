public class KalitimlaKampusRolu {
    public static void main(String[] args) {
        Ogrenci[] kisiler = {new Ogrenci("Hatice"), new AsistanOgrenci("İdil")};
        for (Ogrenci kisi : kisiler) {
            System.out.println(kisi.satir());
        }
    }
}

class Ogrenci {
    private final String ad;

    Ogrenci(String ad) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Ad gerekli");
        }
        this.ad = ad;
    }

    public String satir() {
        return ad + ": öğrenci";
    }
}

final class AsistanOgrenci extends Ogrenci {
    AsistanOgrenci(String ad) {
        super(ad);
    }

    @Override
    public String satir() {
        return super.satir() + ", asistan";
    }
}
