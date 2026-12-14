import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class SecmeliDersYerlestirme {
    public static void main(String[] args) {
        List<Ogrenci> adaylar = new ArrayList<>(List.of(
                new Ogrenci("20270003", 342, List.of("NYP301", "NYP302")),
                new Ogrenci("20270001", 342, List.of("NYP301")),
                new Ogrenci("20270002", 365, List.of("NYP302", "NYP301")),
                new Ogrenci("20270004", 310, List.of("NYP303", "NYP301")),
                new Ogrenci("20270005", 300, List.of("NYP302"))
        ));
        Map<String, Integer> kalan = new HashMap<>(Map.of(
                "NYP301", 1, "NYP302", 2, "NYP303", 0
        ));
        adaylar.sort(new YerlestirmeSirasi());
        Map<String, List<String>> yerlesenler = new TreeMap<>();
        Set<String> yerlesemeyenler = new TreeSet<>();
        for (Ogrenci aday : adaylar) {
            boolean yerlesti = false;
            for (String kod : aday.getTercihler()) {
                int bos = kalan.getOrDefault(kod, 0);
                if (bos > 0) {
                    listeyeEkle(yerlesenler, kod, aday.getNumara());
                    kalan.put(kod, bos - 1);
                    yerlesti = true;
                    break;
                }
            }
            if (!yerlesti) {
                yerlesemeyenler.add(aday.getNumara());
            }
        }

        for (Map.Entry<String, List<String>> sonuc : yerlesenler.entrySet()) {
            System.out.println(sonuc.getKey() + ": " + sonuc.getValue());
        }
        System.out.println("Yerleşemeyenler: " + yerlesemeyenler);
    }

    static <K, V> void listeyeEkle(Map<K, List<V>> harita, K anahtar, V deger) {
        List<V> grup = harita.get(anahtar);
        if (grup == null) {
            grup = new ArrayList<>();
            harita.put(anahtar, grup);
        }
        grup.add(deger);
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

final class YerlestirmeSirasi implements Comparator<Ogrenci> {
    @Override
    public int compare(Ogrenci sol, Ogrenci sag) {
        int sonuc = Integer.compare(sag.getOrtalama(), sol.getOrtalama());
        if (sonuc != 0) {
            return sonuc;
        }
        return sol.getNumara().compareTo(sag.getNumara());
    }
}
