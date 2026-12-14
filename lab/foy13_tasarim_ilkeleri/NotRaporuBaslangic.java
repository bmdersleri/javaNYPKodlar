import java.util.Locale;

public class NotRaporuBaslangic {
    static void raporla(String kod, int vize, int finalPuani) {
        double puan = 0.4 * vize + 0.6 * finalPuani;
        System.out.printf(Locale.ROOT, "%s | %.2f%n", kod, puan);
    }

    public static void main(String[] args) {
        raporla("NYP101", 70, 90);
        raporla("NYP103", 60, 80);
    }
}
