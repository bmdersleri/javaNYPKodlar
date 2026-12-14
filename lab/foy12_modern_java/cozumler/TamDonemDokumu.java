import java.util.List;
import java.util.Locale;
import java.util.Objects;

enum HarfNotu {
    AA(4.0), BA(3.5), BB(3.0), CB(2.5), FF(0.0);

    private final double katsayi;

    HarfNotu(double katsayi) {
        this.katsayi = katsayi;
    }

    double katsayi() { return katsayi; }
    boolean gectiMi() { return this != FF; }
}

enum Donem {
    GUZ("Güz"), BAHAR("Bahar");

    private final String etiket;

    Donem(String etiket) {
        this.etiket = etiket;
    }

    String etiket() { return etiket; }
}

sealed interface Ders permits ZorunluDers, SecmeliDers {
    String kod();
    String ad();
    int kredi();
}

record ZorunluDers(String kod, String ad, int kredi) implements Ders {}
record SecmeliDers(String kod, String ad, int kredi, String alan) implements Ders {}

record TranskriptSatiri(Donem donem, Ders ders, HarfNotu harf) {
    TranskriptSatiri {
        Objects.requireNonNull(donem);
        Objects.requireNonNull(ders);
        Objects.requireNonNull(harf);
        if (ders.kod() == null || ders.kod().isBlank() || ders.kredi() < 1) {
            throw new IllegalArgumentException("Ders kodu ve kredi geçerli olmalıdır.");
        }
    }
}

public class TamDonemDokumu {
    static String etiket(Ders ders) {
        return switch (ders) {
            case ZorunluDers z -> "Zorunlu";
            case SecmeliDers(var kod, var ad, var kredi, var alan) -> "Seçmeli (" + alan + ")";
        };
    }

    static void donemiYaz(Donem donem, List<TranskriptSatiri> satirlar) {
        System.out.println(donem.etiket());
        int gecilen = 0;
        int kalinan = 0;
        double puan = 0.0;
        for (TranskriptSatiri satir : satirlar) {
            if (satir.donem() != donem) {
                continue;
            }
            Ders ders = satir.ders();
            System.out.printf("%s | %s | %s%n", ders.kod(), etiket(ders), satir.harf());
            if (satir.harf().gectiMi()) {
                gecilen += ders.kredi();
            } else {
                kalinan += ders.kredi();
            }
            puan += ders.kredi() * satir.harf().katsayi();
        }
        int toplamKredi = gecilen + kalinan;
        String ortalama = toplamKredi == 0 ? "—"
                : String.format(Locale.ROOT, "%.2f", puan / toplamKredi);
        System.out.printf("Ortalama: %s | Geçilen: %d | Kalınan: %d%n", ortalama, gecilen, kalinan);
    }

    public static void main(String[] args) {
        List<Ders> katalog = List.of(
                new ZorunluDers("NYP101", "Yazılım", 4),
                new ZorunluDers("NYP103", "Veri Yapıları", 5),
                new SecmeliDers("NYP104", "Tasarım", 4, "Tasarım"),
                new SecmeliDers("NYP105", "Ağlar", 2, "Ağ Teknolojileri"));
        List<TranskriptSatiri> satirlar = List.of(
                new TranskriptSatiri(Donem.GUZ, katalog.get(0), HarfNotu.AA),
                new TranskriptSatiri(Donem.GUZ, katalog.get(1), HarfNotu.BA),
                new TranskriptSatiri(Donem.BAHAR, katalog.get(2), HarfNotu.BB),
                new TranskriptSatiri(Donem.BAHAR, katalog.get(3), HarfNotu.FF));
        for (Donem donem : Donem.values()) {
            donemiYaz(donem, satirlar);
        }
    }
}
