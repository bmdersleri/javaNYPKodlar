import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
enum Donem { GUZ, BAHAR }
enum HarfNotu {
    AA(4.0), BA(3.5), BB(3.0), CB(2.5), FF(0.0);
    private final double katsayi;
    HarfNotu(double katsayi) { this.katsayi = katsayi; }
    double katsayi() { return katsayi; }
}
sealed interface Ders permits ZorunluDers, SecmeliDers {
    String kod();
    String ad();
    int kredi();
}
record ZorunluDers(String kod, String ad, int kredi) implements Ders {}
record SecmeliDers(String kod, String ad, int kredi, String alan) implements Ders {}
record TranskriptSatiri(Donem donem, Ders ders, HarfNotu harf) {}
final class DersFabrikasi {
    static Ders olustur(String tur, String kod, String ad, int kredi) {
        if (kod == null || kod.isBlank() || kredi < 1) { throw new IllegalArgumentException("Ders bilgisi geçersiz."); }
        return switch (tur) {
            case "Z" -> new ZorunluDers(kod, ad, kredi);
            case "S" -> new SecmeliDers(kod, ad, kredi, "Tasarım");
            default -> throw new IllegalArgumentException("Bilinmeyen ders türü: " + tur);
        };
    }
}
class KayitReddiException extends Exception {
    KayitReddiException(String ileti) { super(ileti); }
}
final class KontenjanDoluException extends KayitReddiException {
    KontenjanDoluException() { super("kontenjan dolu"); }
}
final class YinelenenDersException extends KayitReddiException {
    YinelenenDersException() { super("ders zaten kayıtlı"); }
}
final class KrediSiniriAsildiException extends KayitReddiException {
    KrediSiniriAsildiException() { super("kredi sınırı aşıldı"); }
}
final class DonemKaydi {
    private final List<Ders> dersler = new ArrayList<>();
    private final Set<String> kodlar = new HashSet<>();
    private final int kontenjan, krediSiniri;
    private int toplamKredi;
    DonemKaydi(int kontenjan, int krediSiniri) {
        if (kontenjan < 1 || krediSiniri < 1) { throw new IllegalArgumentException("Sınırlar pozitif olmalı"); }
        this.kontenjan = kontenjan;
        this.krediSiniri = krediSiniri;
    }
    int dersEkle(Ders ders) throws KayitReddiException {
        if (dersler.size() >= kontenjan) { throw new KontenjanDoluException(); }
        if (kodlar.contains(ders.kod())) { throw new YinelenenDersException(); }
        if (ders.kredi() > krediSiniri - toplamKredi) { throw new KrediSiniriAsildiException(); }
        dersler.add(ders);
        kodlar.add(ders.kod());
        toplamKredi += ders.kredi();
        return toplamKredi;
    }
}
interface KayitDinleyicisi { void kayitDegisti(Ders ders, int toplamKredi); }
final class KayitMasasi {
    private final DonemKaydi kayit;
    private final List<KayitDinleyicisi> dinleyiciler;
    KayitMasasi(DonemKaydi kayit, List<KayitDinleyicisi> dinleyiciler) {
        this.kayit = kayit;
        this.dinleyiciler = List.copyOf(dinleyiciler);
    }
    void basvur(Ders ders) {
        int toplam;
        try {
            toplam = kayit.dersEkle(ders);
        } catch (KayitReddiException hata) {
            System.out.println("Ret: " + ders.kod() + " | " + hata.getMessage());
            return;
        }
        for (KayitDinleyicisi d : dinleyiciler) { d.kayitDegisti(ders, toplam); }
    }
}
interface NotHesaplama { double ortalama(List<TranskriptSatiri> satirlar); }
final class KrediAgirlikli implements NotHesaplama {
    public double ortalama(List<TranskriptSatiri> satirlar) {
        int kredi = satirlar.stream().mapToInt(s -> s.ders().kredi()).sum();
        return kredi == 0 ? 0.0 : satirlar.stream()
                .mapToDouble(s -> s.ders().kredi() * s.harf().katsayi()).sum() / kredi;
    }
}
public class DuzenliDersKaydi {
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi(3, 12);
        KayitMasasi masa = new KayitMasasi(kayit, List.of(
                (ders, toplam) -> System.out.println("Kabul: " + ders.kod()),
                (ders, toplam) -> System.out.println("Toplam kredi: " + toplam)));
        Ders yazilim = DersFabrikasi.olustur("Z", "NYP101", "Yazılım", 4);
        Ders veri = DersFabrikasi.olustur("Z", "NYP103", "Veri Yapıları", 5);
        masa.basvur(yazilim);
        masa.basvur(veri);
        masa.basvur(yazilim);
        masa.basvur(DersFabrikasi.olustur("S", "NYP104", "Tasarım", 4));
        masa.basvur(DersFabrikasi.olustur("S", "NYP105", "Ağlar", 2));
        masa.basvur(DersFabrikasi.olustur("Z", "NYP102", "Algoritmalar", 3));
        List<TranskriptSatiri> satirlar = List.of(new TranskriptSatiri(Donem.GUZ, yazilim, HarfNotu.AA),
                new TranskriptSatiri(Donem.GUZ, veri, HarfNotu.BB));
        NotHesaplama basit = s -> s.stream().mapToDouble(t -> t.harf().katsayi()).average().orElse(0.0);
        System.out.printf(Locale.ROOT, "Kredi ağırlıklı: %.2f%n", new KrediAgirlikli().ortalama(satirlar));
        System.out.printf(Locale.ROOT, "Basit: %.2f%n", basit.ortalama(satirlar));
    }
}
