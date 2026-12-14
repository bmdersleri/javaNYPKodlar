import java.util.ArrayList;

public class TipGuvenliKutu {
    public static void main(String[] args) {
        KayitKutusu<Ders> kutu = new KayitKutusu<>();
        kutu.ekle(new Ders("NYP101"));
        kutu.ekle(new Ders("NYP102"));
        Ders ilk = kutu.al(0);
        System.out.println("İlk ders: " + ilk.getKod());
        System.out.println("Kutunun boyutu: " + kutu.boyut());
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
