public class DagilanKimlikKurali {
    public static void main(String[] args) {
        String adres = "elif@dis.example";
        try {
            new IlkOgrenci("Elif", adres, "K101");
            System.out.println("Öğrenci adresi kabul edildi.");
        } catch (IllegalArgumentException hata) {
            System.out.println("Öğrenci: " + hata.getMessage());
        }

        IlkOgretimUyesi uye = new IlkOgretimUyesi("Elif", adres, "K101");
        System.out.println("Öğretim üyesinde saklanan: " + uye.getEposta());
    }
}

final class IlkOgrenci {
    private final String ad;
    private final String eposta;
    private final String kimlikKodu;

    IlkOgrenci(String ad, String eposta, String kimlikKodu) {
        if (ad == null || ad.isBlank() || kimlikKodu == null
                || !kimlikKodu.matches("K[0-9]{3}")) {
            throw new IllegalArgumentException("Geçersiz kişi bilgisi");
        }
        if (eposta == null || !eposta.matches("[^@\\s]+@uni\\.example")) {
            throw new IllegalArgumentException("Kurumsal e-posta gerekli");
        }
        this.ad = ad;
        this.eposta = eposta;
        this.kimlikKodu = kimlikKodu;
    }
}

final class IlkOgretimUyesi {
    private final String ad;
    private final String eposta;
    private final String kimlikKodu;

    IlkOgretimUyesi(String ad, String eposta, String kimlikKodu) {
        if (ad == null || ad.isBlank() || kimlikKodu == null
                || !kimlikKodu.matches("K[0-9]{3}")) {
            throw new IllegalArgumentException("Geçersiz kişi bilgisi");
        }
        if (eposta == null || !eposta.contains("@")) {
            throw new IllegalArgumentException("Geçersiz e-posta");
        }
        this.ad = ad;
        this.eposta = eposta;
        this.kimlikKodu = kimlikKodu;
    }

    String getEposta() {
        return eposta;
    }
}
