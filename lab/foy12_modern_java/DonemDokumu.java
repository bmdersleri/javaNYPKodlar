import java.util.List;

sealed interface Ders permits ZorunluDers, SecmeliDers {
    String kod();
    String ad();
    int kredi();
}

record ZorunluDers(String kod, String ad, int kredi) implements Ders {}
record SecmeliDers(String kod, String ad, int kredi, String alan) implements Ders {}

public class DonemDokumu {
    public static void main(String[] args) {
        List<Ders> katalog = List.of(
                new ZorunluDers("NYP101", "Yazılım", 4),
                new ZorunluDers("NYP103", "Veri Yapıları", 5),
                new SecmeliDers("NYP104", "Tasarım", 4, "Tasarım"),
                new SecmeliDers("NYP105", "Ağlar", 2, "Ağ Teknolojileri"));
        for (Ders ders : katalog) {
            System.out.println(ders.kod() + " | " + ders.ad() + " | " + ders.kredi());
        }
    }
}
