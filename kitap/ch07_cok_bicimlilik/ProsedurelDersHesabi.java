public class ProsedurelDersHesabi {
    static int krediHesapla(DersSatiri ders) {
        String tur = ders.tur;
        if (tur.equals("zorunlu")) {
            return ders.kredi;
        } else if (tur.equals("seçmeli")) {
            return ders.kredi;
        } else if (tur.equals("laboratuvarlı")) {
            return ders.kredi + 1;
        } else if (tur.equals("staj")) {
            return 6;
        }
        throw new IllegalArgumentException("Bilinmeyen ders türü: " + tur);
    }

    static int ucretHesapla(DersSatiri ders) {
        String tur = ders.tur;
        if (tur.equals("zorunlu")) {
            return 0;
        } else if (tur.equals("seçmeli")) {
            return 100 * ders.kredi;
        } else if (tur.equals("laboratuvarlı")) {
            return 200;
        }
        // Staj için belirlenen 150 TL kuralı bu metoda eklenmemiştir.
        return 0;
    }

    public static void main(String[] args) {
        DersSatiri[] dersler = {
            new DersSatiri("zorunlu", 4),
            new DersSatiri("seçmeli", 3),
            new DersSatiri("laboratuvarlı", 2),
            new DersSatiri("staj", 0)
        };
        for (DersSatiri ders : dersler) {
            System.out.println(ders.tur + ": " + krediHesapla(ders) + " kredi, "
                    + ucretHesapla(ders) + " TL");
        }
    }
}

final class DersSatiri {
    final String tur;
    final int kredi;

    DersSatiri(String tur, int kredi) {
        this.tur = tur;
        this.kredi = kredi;
    }
}
