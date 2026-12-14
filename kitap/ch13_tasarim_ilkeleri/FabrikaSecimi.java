sealed interface Ders permits ZorunluDers, SecmeliDers {
    String kod();
    String ad();
    int kredi();
}
record ZorunluDers(String kod, String ad, int kredi) implements Ders {}
record SecmeliDers(String kod, String ad, int kredi, String alan) implements Ders {}

final class DersFabrikasi {
    private DersFabrikasi() {}

    static Ders olustur(String tur, String kod, String ad, int kredi, String alan) {
        return switch (tur) {
            case "Z" -> new ZorunluDers(kod, ad, kredi);
            case "S" -> new SecmeliDers(kod, ad, kredi, alan);
            default -> throw new IllegalArgumentException("Bilinmeyen ders türü: " + tur);
        };
    }
}

public class FabrikaSecimi {
    public static void main(String[] args) {
        Ders ilk = DersFabrikasi.olustur("Z", "NYP101", "Yazılım", 4, "");
        Ders ikinci = DersFabrikasi.olustur("S", "NYP104", "Tasarım", 4, "Tasarım");
        System.out.println(ilk.kod() + " | " + ilk.getClass().getSimpleName());
        System.out.println(ikinci.kod() + " | " + ikinci.getClass().getSimpleName());
    }
}
