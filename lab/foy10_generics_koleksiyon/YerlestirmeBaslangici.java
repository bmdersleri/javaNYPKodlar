import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class YerlestirmeBaslangici {
    public static void main(String[] args) {
        List<Ogrenci> adaylar = new ArrayList<>(List.of(
                new Ogrenci("20270003", 342, List.of("NYP301", "NYP302")),
                new Ogrenci("20270001", 342, List.of("NYP301")),
                new Ogrenci("20270002", 365, List.of("NYP302", "NYP301")),
                new Ogrenci("20270004", 310, List.of("NYP303", "NYP301")),
                new Ogrenci("20270005", 300, List.of("NYP302"))));
        Map<String, Integer> kontenjan = Map.of("NYP301", 1, "NYP302", 2, "NYP303", 0);
        for (Ogrenci aday : adaylar) {
            System.out.println(aday.getNumara() + " | " + aday.getOrtalama() + " | " + aday.getTercihler());
        }
        System.out.println("NYP301 başlangıç: " + kontenjan.get("NYP301"));
    }
}

final class Ogrenci {
    private final String numara;
    private final int ortalama;
    private final List<String> tercihler;

    Ogrenci(String numara, int ortalama, List<String> tercihler) {
        this.numara = numara;
        this.ortalama = ortalama;
        this.tercihler = List.copyOf(tercihler);
    }

    String getNumara() {
        return numara;
    }

    int getOrtalama() {
        return ortalama;
    }

    List<String> getTercihler() {
        return tercihler;
    }
}
