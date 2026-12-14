import java.util.Locale;

public class SubeIskeleti {
    public static void main(String[] args) {
        DersKodu kod = new DersKodu(" blm204 ");
        DersKaydi sabah = new DersKaydi(kod, 2);
        DersKaydi aksam = new DersKaydi(kod, 1);

        System.out.println("Paylaşılan ders kodu: " + kod.getDeger());
        System.out.println("Sabah şubesinde boş yer: " + sabah.kalanKontenjan());
        System.out.println("Akşam şubesinde boş yer: " + aksam.kalanKontenjan());
        try {
            new DersKodu("BLM2O4");
        } catch (IllegalArgumentException hata) {
            System.out.println("Geçersiz kod: " + hata.getMessage());
        }
    }
}

final class DersKodu {
    private final String deger;

    DersKodu(String girdi) {
        if (girdi == null) {
            throw new IllegalArgumentException("Ders kodu gerekli");
        }
        String duzenliKod = girdi.strip().toUpperCase(Locale.ROOT);
        if (!duzenliKod.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("Ders kodu üç harf ve üç rakam içermeli");
        }
        this.deger = duzenliKod;
    }

    String getDeger() {
        return deger;
    }
}

final class DersKaydi {
    private final DersKodu kod;
    private final String[] numaralar;
    private int kayitSayisi;

    DersKaydi(DersKodu kod, int kontenjan) {
        if (kod == null || kontenjan < 1) {
            throw new IllegalArgumentException("Ders kodu ve pozitif kontenjan gerekli");
        }
        this.kod = kod;
        this.numaralar = new String[kontenjan];
    }

    DersKodu getKod() {
        return kod;
    }

    int kalanKontenjan() {
        return numaralar.length - kayitSayisi;
    }
}
