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
    }
}

public class TranskriptRaporu {
    static String turEtiketi(Ders ders) {
        return switch (ders) {
            case ZorunluDers z -> "Zorunlu";
            case SecmeliDers(var kod, var ad, var kredi, var alan) -> "Seçmeli (" + alan + ")";
        };
    }

    static void raporla(List<TranskriptSatiri> satirlar) {
        for (TranskriptSatiri satir : satirlar) {
            Ders ders = satir.ders();
            System.out.printf("%s | %s | %d kredi | %s | %s%n",
                    satir.donem().etiket(), ders.kod(), ders.kredi(), satir.harf(), turEtiketi(ders));
        }
        int kredi = satirlar.stream().mapToInt(s -> s.ders().kredi()).sum();
        double puan = satirlar.stream().mapToDouble(s -> s.ders().kredi() * s.harf().katsayi()).sum();
        int gecilen = satirlar.stream().filter(s -> s.harf().gectiMi())
                .mapToInt(s -> s.ders().kredi()).sum();
        System.out.println("Ağırlıklı ortalama: " + String.format(Locale.ROOT, "%.2f", puan / kredi));
        System.out.println("Geçilen kredi: " + gecilen);
    }

    public static void main(String[] args) {
        List<TranskriptSatiri> satirlar = List.of(
                new TranskriptSatiri(Donem.GUZ, new ZorunluDers("NYP101", "Yazılım", 4), HarfNotu.AA),
                new TranskriptSatiri(Donem.GUZ, new ZorunluDers("NYP103", "Veri Yapıları", 5), HarfNotu.BA),
                new TranskriptSatiri(Donem.BAHAR, new SecmeliDers("NYP104", "Tasarım", 4, "Tasarım"), HarfNotu.BB),
                new TranskriptSatiri(Donem.BAHAR, new SecmeliDers("NYP105", "Ağlar", 2, "Ağ Teknolojileri"), HarfNotu.FF));
        raporla(satirlar);
        TranskriptSatiri ayni = new TranskriptSatiri(Donem.GUZ,
                new ZorunluDers("NYP101", "Yazılım", 4), HarfNotu.AA);
        System.out.println("İlk satır eşit: " + satirlar.getFirst().equals(ayni));
        System.out.println(satirlar.getFirst());
    }
}
