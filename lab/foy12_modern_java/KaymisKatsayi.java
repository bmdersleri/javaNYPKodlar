import java.util.Locale;

enum HarfNotu {
    AA, BA, BB, CC, CB, FF;

    double katsayi() {
        return this == FF ? 0.0 : 4.0 - ordinal() * 0.5;
    }
}

public class KaymisKatsayi {
    public static void main(String[] args) {
        HarfNotu ilk = HarfNotu.BB;
        HarfNotu ikinci = HarfNotu.CB;
        System.out.println("BB: " + String.format(Locale.ROOT, "%.2f", ilk.katsayi()));
        System.out.println("CB: " + String.format(Locale.ROOT, "%.2f", ikinci.katsayi()));
        double ortalama = (5 * ilk.katsayi() + 4 * ikinci.katsayi()) / 9;
        System.out.println("Ortalama: " + String.format(Locale.ROOT, "%.2f", ortalama));
    }
}
