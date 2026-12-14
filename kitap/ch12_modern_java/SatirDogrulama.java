import java.util.Objects;

enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }

record TranskriptSatiri(Donem donem, String kod, int kredi, HarfNotu harf) {
    TranskriptSatiri {
        Objects.requireNonNull(donem);
        Objects.requireNonNull(harf);
        if (kod == null || kod.isBlank() || kredi < 1) {
            throw new IllegalArgumentException("Ders kodu ve kredi geçerli olmalıdır.");
        }
        kod = kod.strip();
    }
}

public class SatirDogrulama {
    public static void main(String[] args) {
        System.out.println(new TranskriptSatiri(Donem.GUZ, " NYP101 ", 4, HarfNotu.AA).kod());
        try {
            new TranskriptSatiri(Donem.GUZ, "NYP101", 0, HarfNotu.AA);
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }
    }
}
