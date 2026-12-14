public class KisiHiyerarsisi {
    public static void main(String[] args) {
        KimlikliOgrenci ogrenci = new KimlikliOgrenci("Hatice", "hatice@uni.example", "K101", 2);
        KimlikliOgretimUyesi uye = new KimlikliOgretimUyesi("Elif", "elif@uni.example", "K201", "Doç. Dr.");
        System.out.println(ogrenci.ortakKimlik() + " — sınıf: " + ogrenci.getSinif());
        System.out.println(uye.ortakKimlik() + " — unvan: " + uye.getUnvan());
    }
}

class OrtakKisi {
    private final String ad, eposta, kimlikKodu;
    OrtakKisi(String ad, String eposta, String kimlikKodu) {
        if (ad == null || ad.isBlank() || eposta == null || !eposta.matches("[^@\\s]+@uni\\.example")
                || kimlikKodu == null || !kimlikKodu.matches("K[0-9]{3}")) {
            throw new IllegalArgumentException("Geçersiz kişi bilgisi");
        }
        this.ad = ad; this.eposta = eposta; this.kimlikKodu = kimlikKodu;
    }
    public String ortakKimlik() { return kimlikKodu + " — " + ad + " — " + eposta; }
}

final class KimlikliOgrenci extends OrtakKisi {
    private final int sinif;
    KimlikliOgrenci(String ad, String eposta, String kimlikKodu, int sinif) {
        super(ad, eposta, kimlikKodu);
        this.sinif = sinif;
    }
    int getSinif() { return sinif; }
}

final class KimlikliOgretimUyesi extends OrtakKisi {
    private final String unvan;
    KimlikliOgretimUyesi(String ad, String eposta, String kimlikKodu, String unvan) {
        super(ad, eposta, kimlikKodu);
        this.unvan = unvan;
    }
    String getUnvan() { return unvan; }
}
