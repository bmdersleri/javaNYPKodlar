import java.util.List;

sealed interface Ders permits ZorunluDers, SecmeliDers {
    String kod();
    String ad();
    int kredi();
}

record ZorunluDers(String kod, String ad, int kredi) implements Ders {}
record SecmeliDers(String kod, String ad, int kredi, String alan) implements Ders {}

public class DersEtiketleri {
    static String etiket(Ders ders) {
        return switch (ders) {
            case ZorunluDers z -> "Zorunlu";
            case SecmeliDers s when s.kredi() >= 4 -> "Yüksek kredili seçmeli";
            case SecmeliDers(var kod, var ad, var kredi, var alan) -> "Seçmeli (" + alan + ")";
        };
    }

    public static void main(String[] args) {
        List<Ders> dersler = List.of(new ZorunluDers("NYP101", "Yazılım", 4),
                new SecmeliDers("NYP104", "Tasarım", 4, "Tasarım"),
                new SecmeliDers("NYP105", "Ağlar", 2, "Ağ Teknolojileri"));
        for (Ders ders : dersler) {
            System.out.println(ders.kod() + " -> " + etiket(ders));
        }
    }
}
