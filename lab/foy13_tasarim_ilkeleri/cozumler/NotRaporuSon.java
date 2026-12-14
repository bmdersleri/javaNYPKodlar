import java.util.List;
import java.util.Locale;

interface NotHesaplama {
    double ortalama(int vize, int finalPuani);
}

final class AgirlikliSinav implements NotHesaplama {
    public double ortalama(int vize, int finalPuani) {
        return 0.4 * vize + 0.6 * finalPuani;
    }
}
final class YalnizFinal implements NotHesaplama {
    public double ortalama(int vize, int finalPuani) { return finalPuani; }
}

record SinavSonucu(String kod, double puan) {}

interface RaporDinleyicisi {
    void raporlandi(SinavSonucu sonuc);
}

final class RaporSayaci implements RaporDinleyicisi {
    private int adet;
    public void raporlandi(SinavSonucu sonuc) { adet++; }
    int adet() { return adet; }
}

final class NotRaporu {
    private final NotHesaplama hesaplama;
    private final List<RaporDinleyicisi> dinleyiciler;

    NotRaporu(NotHesaplama hesaplama, List<RaporDinleyicisi> dinleyiciler) {
        this.hesaplama = hesaplama;
        this.dinleyiciler = List.copyOf(dinleyiciler);
    }

    void raporla(String kod, int vize, int finalPuani) {
        SinavSonucu sonuc = new SinavSonucu(kod, hesaplama.ortalama(vize, finalPuani));
        for (RaporDinleyicisi d : dinleyiciler) { d.raporlandi(sonuc); }
    }
}

final class NotFabrikasi {
    static NotHesaplama olustur(String yontem) {
        return switch (yontem) {
            case "ağırlıklı" -> new AgirlikliSinav();
            case "final" -> new YalnizFinal();
            default -> throw new IllegalArgumentException("Bilinmeyen yöntem: " + yontem);
        };
    }
}

public class NotRaporuSon {
    public static void main(String[] args) {
        RaporSayaci sayac = new RaporSayaci();
        List<RaporDinleyicisi> dinleyiciler = List.of(
                sonuc -> System.out.printf(Locale.ROOT, "%s | %.2f%n", sonuc.kod(), sonuc.puan()),
                sayac);
        NotRaporu agirlikli = new NotRaporu(NotFabrikasi.olustur("ağırlıklı"), dinleyiciler);
        NotRaporu finalRaporu = new NotRaporu(NotFabrikasi.olustur("final"), dinleyiciler);
        agirlikli.raporla("NYP101", 70, 90);
        agirlikli.raporla("NYP103", 60, 80);
        finalRaporu.raporla("NYP101", 70, 90);
        System.out.println("Rapor sayısı: " + sayac.adet());
    }
}
