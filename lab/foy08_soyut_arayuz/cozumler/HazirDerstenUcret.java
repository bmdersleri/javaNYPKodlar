public class HazirDerstenUcret {
    public static void main(String[] args) {
        Ders ders = new LaboratuvarliDers("BLM204", 200);
        System.out.println("İlk rapor: " + ders.kayitSatiri());
        System.out.println("Sonraki rapor: " + ders.kayitSatiri());
        try {
            new LaboratuvarliDers("BLM205", -1);
        } catch (IllegalArgumentException hata) {
            System.out.println("Kuruluş reddedildi: " + hata.getMessage());
        }
    }
}

abstract class Ders {
    private final String kod;

    protected Ders(String kod) {
        if (kod == null || kod.isBlank()) {
            throw new IllegalArgumentException("Ders kodu gerekli");
        }
        this.kod = kod;
    }

    public final String kayitSatiri() {
        return kod + " | " + ucretHesapla() + " TL";
    }

    public abstract int ucretHesapla();
}

final class LaboratuvarliDers extends Ders {
    private final int malzemeBedeli;

    LaboratuvarliDers(String kod, int malzemeBedeli) {
        super(kod);
        if (malzemeBedeli < 0) {
            throw new IllegalArgumentException("Malzeme bedeli negatif olamaz");
        }
        this.malzemeBedeli = malzemeBedeli;
    }

    @Override
    public int ucretHesapla() {
        return malzemeBedeli;
    }
}
