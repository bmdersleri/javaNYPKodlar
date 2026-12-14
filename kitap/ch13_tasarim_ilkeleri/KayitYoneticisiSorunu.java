import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

record Ders(String kod, String ad, int kredi) {}

final class KayitYoneticisi {
    private final List<Ders> dersler = new ArrayList<>();
    private int toplamKredi;

    void basvur(Ders ders, int vize, int finalPuani) {
        if (toplamKredi + ders.kredi() > 6) {
            System.out.println("Ret: " + ders.kod());
            return;
        }
        dersler.add(ders);
        toplamKredi += ders.kredi();
        double puan = vize * 0.4 + finalPuani * 0.6;
        System.out.printf(Locale.ROOT, "Kabul: %s | %.2f%n", ders.kod(), puan);
    }
}

public class KayitYoneticisiSorunu {
    public static void main(String[] args) {
        KayitYoneticisi yonetici = new KayitYoneticisi();
        yonetici.basvur(new Ders("NYP101", "Yazılım", 4), 70, 90);
        yonetici.basvur(new Ders("NYP103", "Veri Yapıları", 5), 60, 80);
    }
}
