import java.util.ArrayList;
import java.util.List;
interface KayitDinleyicisi {
    void kayitDegisti(String kod, int kredi);
}
final class KrediSayaci implements KayitDinleyicisi {
    private int toplam;
    public void kayitDegisti(String kod, int kredi) {
        toplam += kredi;
        System.out.println("Sayaç: " + toplam);
    }
}
public class UcDinleyici {
    private final List<KayitDinleyicisi> dinleyiciler = new ArrayList<>();
    private int toplam;
    void basvur(String kod, int kredi) {
        if (toplam + kredi > 6) {
            System.out.println("Ret: " + kod);
            return;
        }
        toplam += kredi;
        for (KayitDinleyicisi dinleyici : dinleyiciler) {
            dinleyici.kayitDegisti(kod, kredi);
        }
    }
    public static void main(String[] args) {
        UcDinleyici masa = new UcDinleyici();
        masa.dinleyiciler.add((kod, kredi) -> System.out.println("Kabul: " + kod));
        masa.dinleyiciler.add(new KrediSayaci());
        masa.dinleyiciler.add((kod, kredi) -> System.out.println("Özet: " + kod + " | " + kredi));
        masa.basvur("NYP101", 4);
        masa.basvur("NYP103", 5);
    }
}
