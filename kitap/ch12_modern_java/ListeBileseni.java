import java.util.ArrayList;
import java.util.List;

enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }

record TranskriptSatiri(Donem donem, String kod, int kredi, HarfNotu harf) {}

record Taslak(List<TranskriptSatiri> satirlar) {}
record Dokum(List<TranskriptSatiri> satirlar) {
    Dokum {
        satirlar = List.copyOf(satirlar);
    }
}

public class ListeBileseni {
    public static void main(String[] args) {
        List<TranskriptSatiri> kaynak = new ArrayList<>();
        kaynak.add(new TranskriptSatiri(Donem.GUZ, "NYP101", 4, HarfNotu.AA));
        Taslak taslak = new Taslak(kaynak);
        Dokum dokum = new Dokum(kaynak);
        kaynak.clear();
        System.out.println("Taslak: " + taslak.satirlar().size());
        System.out.println("Döküm: " + dokum.satirlar().size());
    }
}
