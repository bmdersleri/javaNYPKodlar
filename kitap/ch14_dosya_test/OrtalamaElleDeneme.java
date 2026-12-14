import java.util.Locale;

public class OrtalamaElleDeneme {
    static double ortalama(int ilk, int ikinci) {
        return (ilk + ikinci) / 2;
    }

    public static void main(String[] args) {
        System.out.println(String.format(Locale.forLanguageTag("tr-TR"), "%.2f", ortalama(80, 90)));
        System.out.println(String.format(Locale.forLanguageTag("tr-TR"), "%.2f", ortalama(80, 85)));
    }
}
