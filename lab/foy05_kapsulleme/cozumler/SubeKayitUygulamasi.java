import java.util.Arrays;
import java.util.Locale;

public class SubeKayitUygulamasi {
    public static void main(String[] args) {
        DersKodu kod = new DersKodu(" blm204 ");
        DersKaydi sabah = new DersKaydi(kod, 2);
        DersKaydi aksam = new DersKaydi(kod, 1);

        System.out.println("Paylaşılan ders kodu: " + kod.getDeger());
        System.out.println("Hatice, sabah: " + sabah.kaydet("20240001"));
        System.out.println("Hatice, tekrar: " + sabah.kaydet("20240001"));
        System.out.println("Ahmet, sabah: " + sabah.kaydet("20240002"));
        System.out.println("Bahar, dolu şube: " + sabah.kaydet("20240003"));
        System.out.println("Akşam şubesinde boş yer: " + aksam.kalanKontenjan());

        String[] oncekiListe = sabah.getKayitliNumaralar();
        System.out.println("Ahmet, kayıt bırakma: " + sabah.kaydiBirak("20240002"));
        System.out.println("Bahar, yeniden deneme: " + sabah.kaydet("20240003"));
        System.out.println("Önceki liste: " + Arrays.toString(oncekiListe));
        System.out.println("Güncel liste: " + Arrays.toString(sabah.getKayitliNumaralar()));
        System.out.println("Kalan kontenjan: " + sabah.kalanKontenjan());

        System.out.println("Hatice, kayıt bırakma: " + sabah.kaydiBirak("20240001"));
        System.out.println("Kaydırılmış liste: " + Arrays.toString(sabah.getKayitliNumaralar()));
        System.out.println("Hatice, ikinci bırakma: " + sabah.kaydiBirak("20240001"));
        System.out.println("Son kontenjan: " + sabah.kalanKontenjan());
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

    boolean kaydet(String numara) {
        String gecerliNumara = numaraDogrula(numara);
        if (kalanKontenjan() == 0 || kayitIndisi(gecerliNumara) >= 0) {
            return false;
        }
        numaralar[kayitSayisi] = gecerliNumara;
        kayitSayisi++;
        return true;
    }

    boolean kaydiBirak(String numara) {
        int indis = kayitIndisi(numaraDogrula(numara));
        if (indis < 0) {
            return false;
        }
        for (int i = indis; i < kayitSayisi - 1; i++) {
            numaralar[i] = numaralar[i + 1];
        }
        kayitSayisi--;
        numaralar[kayitSayisi] = null;
        return true;
    }

    int kalanKontenjan() {
        return numaralar.length - kayitSayisi;
    }

    String[] getKayitliNumaralar() {
        return Arrays.copyOf(numaralar, kayitSayisi);
    }

    private int kayitIndisi(String numara) {
        for (int i = 0; i < kayitSayisi; i++) {
            if (numara.equals(numaralar[i])) {
                return i;
            }
        }
        return -1;
    }

    private static String numaraDogrula(String numara) {
        if (numara == null || numara.isBlank()) {
            throw new IllegalArgumentException("Öğrenci numarası boş olamaz");
        }
        return numara.strip();
    }
}
