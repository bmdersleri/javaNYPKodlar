import java.util.ArrayList;
import java.util.Objects;

public class DogruEqualsKaydi {
    public static void main(String[] args) {
        Ders ilk = new Ders("BLM101");
        Ders aday = new Ders("BLM101");
        ArrayList<Ders> kayitListesi = new ArrayList<>();
        kayitListesi.add(ilk);
        System.out.println("Doğrudan karşılaştırma: " + ilk.equals(aday));
        System.out.println("Liste dışında mı: " + !kayitListesi.contains(aday));
        if (!kayitListesi.contains(aday)) {
            kayitListesi.add(aday);
        }
        System.out.println("Kayıt sayısı: " + kayitListesi.size());
        System.out.println("Farklı kod içeriliyor: " + kayitListesi.contains(new Ders("BLM102")));
        System.out.println("Karma değerleri eşit: " + (ilk.hashCode() == aday.hashCode()));
    }
}

final class Ders {
    private final String kod;

    Ders(String kod) {
        this.kod = Objects.requireNonNull(kod, "Ders kodu gerekli");
    }

    @Override
    public boolean equals(Object diger) {
        return diger instanceof Ders ders && kod.equals(ders.kod);
    }

    @Override
    public int hashCode() {
        return kod.hashCode();
    }
}
