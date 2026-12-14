sealed interface Ders permits ZorunluDers, SecmeliDers, StajDersi {
    String kod();
    String ad();
    int kredi();
}

record ZorunluDers(String kod, String ad, int kredi) implements Ders {}
record SecmeliDers(String kod, String ad, int kredi, String alan) implements Ders {}

record StajDersi(String kod, String ad, int kredi) implements Ders {}

public class EksikSwitch {
    static String etiket(Ders ders) {
        return switch (ders) {
            case ZorunluDers z -> "Zorunlu";
            case SecmeliDers s -> "Seçmeli";
        };
    }
}
