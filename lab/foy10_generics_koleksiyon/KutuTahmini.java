import java.util.ArrayList;
import java.util.List;

public class KutuTahmini {
    public static void main(String[] args) {
        KayitKutusu<Ders> kutu = new KayitKutusu<>();
        kutu.ekle(new Ders("NYP101"));
        kutu.ekle(new Ders("NYP102"));
        Ders ilk = kutu.al(0);
        System.out.println("İlk ders: " + ilk.getKod());
        System.out.println("Kutunun boyutu: " + kutu.boyut());
        KayitKutusu<Ogrenci> adaylar = new KayitKutusu<>();
        adaylar.ekle(new Ogrenci("20270001", 342, List.of("NYP301")));
        System.out.println("İlk öğrenci: " + adaylar.al(0).getNumara());
    }
}

final class KayitKutusu<T> {
    private final ArrayList<T> ogeler = new ArrayList<>();

    public void ekle(T oge) { ogeler.add(oge); }

    public T al(int indeks) { return ogeler.get(indeks); }

    public int boyut() { return ogeler.size(); }
}

final class Ders {
    private final String kod;

    Ders(String kod) { this.kod = kod; }

    String getKod() { return kod; }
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
