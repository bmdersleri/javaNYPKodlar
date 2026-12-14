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

final class NotRaporu {
    private final NotHesaplama hesaplama;

    NotRaporu(NotHesaplama hesaplama) { this.hesaplama = hesaplama; }

    double puan(int vize, int finalPuani) { return hesaplama.ortalama(vize, finalPuani); }
}

public class SinavPuaniTahmini {
    public static void main(String[] args) {
        NotRaporu agirlikli = new NotRaporu(new AgirlikliSinav());
        NotRaporu finalRaporu = new NotRaporu(new YalnizFinal());
        NotRaporu esit = new NotRaporu((vize, finalPuani) -> (vize + finalPuani) / 2.0);
        System.out.printf(Locale.ROOT, "%.2f%n", agirlikli.puan(50, 80));
        System.out.printf(Locale.ROOT, "%.2f%n", finalRaporu.puan(50, 80));
        System.out.printf(Locale.ROOT, "%.2f%n", esit.puan(50, 80));
    }
}
