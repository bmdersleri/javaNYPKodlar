import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class KoleksiyonluDonemKaydi {
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi(5, 12);
        KayitMasasi masa = new KayitMasasi(kayit);
        Ders[] adaylar = {new ZorunluDers("NYP101", 3), new ZorunluDers("NYP101", 3),
                new ZorunluDers("NYP102", 3), new ZorunluDers("NYP103", 3),
                new ZorunluDers("NYP104", 4), new ZorunluDers("NYP105", 1)};
        for (Ders aday : adaylar) { masa.basvur(aday); }
        List<Ders> araGorunum = kayit.dersler();
        masa.basvur(new ZorunluDers("NYP106", 2));
        masa.basvur(new ZorunluDers("NYP107", 1));
        System.out.println("Ara görünüm: " + araGorunum.size());
        System.out.println("Güncel sayı: " + kayit.dersler().size());
        System.out.println("Toplam kredi: " + kayit.toplamKredi());
        for (Ders ders : kayit.dersler()) { System.out.println("Kayıtlı: " + ders.getKod()); }
        System.out.println("Bekleyen: " + masa.bekleyenler());
    }
}
final class KayitMasasi {
    private final DonemKaydi kayit;
    private final List<String> bekleyenler = new ArrayList<>();
    KayitMasasi(DonemKaydi kayit) { this.kayit = kayit; }
    void basvur(Ders ders) {
        try {
            kayit.dersEkle(ders);
            System.out.println(ders.getKod() + " kabul edildi.");
        } catch (KontenjanDoluException hata) {
            bekleyenler.add(ders.getKod());
            System.out.println(hata.getMessage());
        } catch (KayitReddiException hata) {
            System.out.println(hata.getMessage());
        }
    }
    List<String> bekleyenler() { return List.copyOf(bekleyenler); }
}
final class DonemKaydi {
    private final List<Ders> dersler = new ArrayList<>();
    private final Set<String> kayitliKodlar = new HashSet<>();
    private final int kontenjan;
    private final int krediSiniri;
    private int toplamKredi;
    DonemKaydi(int kontenjan, int krediSiniri) {
        if (kontenjan < 1 || krediSiniri < 1) { throw new IllegalArgumentException("Sınırlar pozitif olmalı"); }
        this.kontenjan = kontenjan;
        this.krediSiniri = krediSiniri;
    }
    void dersEkle(Ders ders) throws KayitReddiException {
        String kod = ders.getKod();
        if (dersler.size() >= kontenjan) { throw new KontenjanDoluException(kod, kontenjan); }
        if (kayitliKodlar.contains(kod)) { throw new YinelenenDersException(kod); }
        if (ders.getKredi() > krediSiniri - toplamKredi) { throw new KrediSiniriAsildiException(kod, krediSiniri); }
        dersler.add(ders);
        kayitliKodlar.add(kod);
        toplamKredi += ders.getKredi();
    }
    int toplamKredi() { return toplamKredi; }
    List<Ders> dersler() { return List.copyOf(dersler); }
}
abstract class Ders {
    private final String kod;
    private final int kredi;
    Ders(String kod, int kredi) {
        if (kod == null || kod.isBlank() || kredi < 1) { throw new IllegalArgumentException("Geçersiz ders"); }
        this.kod = kod;
        this.kredi = kredi;
    }
    String getKod() { return kod; }
    int getKredi() { return kredi; }
}
final class ZorunluDers extends Ders {
    ZorunluDers(String kod, int kredi) { super(kod, kredi); }
}
class KayitReddiException extends Exception {
    KayitReddiException(String ileti) { super(ileti); }
}
final class KontenjanDoluException extends KayitReddiException {
    KontenjanDoluException(String kod, int sinir) { super(kod + " bekliyor. Kontenjan: " + sinir); }
}
final class YinelenenDersException extends KayitReddiException {
    YinelenenDersException(String kod) { super(kod + " zaten kayıtlı."); }
}
final class KrediSiniriAsildiException extends KayitReddiException {
    KrediSiniriAsildiException(String kod, int sinir) { super(kod + " reddedildi. Kredi sınırı: " + sinir); }
}
