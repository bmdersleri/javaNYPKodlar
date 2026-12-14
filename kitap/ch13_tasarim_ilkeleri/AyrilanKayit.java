import java.util.Locale;
record Ders(String kod, String ad, int kredi) {}
interface KayitBildirimi {
    void kabul(String kod, double puan);
    void ret(String kod);
}
final class KonsolBildirimi implements KayitBildirimi {
    public void kabul(String kod, double puan) { System.out.printf(Locale.ROOT, "Kabul: %s | %.2f%n", kod, puan); }
    public void ret(String kod) { System.out.println("Ret: " + kod); }
}
final class SinavOrtalamasi {
    double puan(int vize, int finalPuani) { return vize * 0.4 + finalPuani * 0.6; }
}
final class DonemKaydi {
    private final java.util.List<Ders> dersler = new java.util.ArrayList<>();
    private int toplamKredi;
    boolean dersEkle(Ders ders) {
        if (toplamKredi + ders.kredi() > 6) { return false; }
        dersler.add(ders);
        toplamKredi += ders.kredi();
        return true;
    }
}
public class AyrilanKayit {
    static void basvur(DonemKaydi kayit, SinavOrtalamasi not, KayitBildirimi bildirim, Ders ders, int vize, int finalPuani) {
        if (kayit.dersEkle(ders)) { bildirim.kabul(ders.kod(), not.puan(vize, finalPuani)); } else { bildirim.ret(ders.kod()); }
    }
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi();
        SinavOrtalamasi not = new SinavOrtalamasi();
        KayitBildirimi bildirim = new KonsolBildirimi();
        basvur(kayit, not, bildirim, new Ders("NYP101", "Yazılım", 4), 70, 90);
        basvur(kayit, not, bildirim, new Ders("NYP103", "Veri Yapıları", 5), 60, 80);
    }
}
