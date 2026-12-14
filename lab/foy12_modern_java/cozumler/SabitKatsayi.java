import java.util.Locale;

enum HarfNotu {
    AA(4.0), BA(3.5), BB(3.0), CC(2.0), CB(2.5), FF(0.0);

    private final double katsayi;

    HarfNotu(double katsayi) {
        this.katsayi = katsayi;
    }

    double katsayi() { return katsayi; }
    boolean gectiMi() { return this != FF; }
}

public class SabitKatsayi {
    public static void main(String[] args) {
        HarfNotu ilk = HarfNotu.BB;
        HarfNotu ikinci = HarfNotu.CB;
        System.out.println("BB: " + String.format(Locale.ROOT, "%.2f", ilk.katsayi()));
        System.out.println("CB: " + String.format(Locale.ROOT, "%.2f", ikinci.katsayi()));
        double ortalama = (5 * ilk.katsayi() + 4 * ikinci.katsayi()) / 9;
        System.out.println("Ortalama: " + String.format(Locale.ROOT, "%.2f", ortalama));
    }
}
