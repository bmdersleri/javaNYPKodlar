public class KampusTahsilatiIskelet {
    public static void main(String[] args) {
        Ucretlendirilebilir ders = new DersKayitBedeli("BLM205", 3, 100);
        System.out.println(ders.tahsilatSatiri());
    }
}
interface Ucretlendirilebilir {
    String aciklama();

    int tutarHesapla();

    default String tahsilatSatiri() {
        return aciklama() + " | " + tutarHesapla() + " TL";
    }
}

final class DersKayitBedeli implements Ucretlendirilebilir {
    private final String kod;
    private final int kredi;
    private final int birimBedel;

    DersKayitBedeli(String kod, int kredi, int birimBedel) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}")
                || kredi < 1 || kredi > 13 || birimBedel < 0 || birimBedel > 1000) {
            throw new IllegalArgumentException("Geçersiz ders bedeli");
        }
        this.kod = kod;
        this.kredi = kredi;
        this.birimBedel = birimBedel;
    }

    @Override
    public String aciklama() {
        return "Ders kaydı: " + kod;
    }

    @Override
    public int tutarHesapla() {
        return kredi * birimBedel;
    }
}
