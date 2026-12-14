import java.util.ArrayList;

public class YanlisEqualsKaydi {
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
    }
}

final class Ders {
    private final String kod;

    Ders(String kod) {
        this.kod = kod;
    }

    public boolean equals(Ders diger) {
        return diger != null && kod.equals(diger.kod);
    }
}
