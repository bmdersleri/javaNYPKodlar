interface Notlandirilabilir {
    int puanHesapla();
}

abstract class DegerlendirmeOgesi implements Notlandirilabilir {
    protected final String dersKodu;

    protected DegerlendirmeOgesi(String dersKodu) {
        this.dersKodu = dersKodu;
    }

    @Override
    public abstract int puanHesapla();

    public String ozet() {
        return dersKodu + " puanı: " + puanHesapla();
    }
}

final class YaziliSinav extends DegerlendirmeOgesi {
    private final int vize;
    private final int finalPuani;

    YaziliSinav(String dersKodu, int vize, int finalPuani) {
        super(dersKodu);
        this.vize = vize;
        this.finalPuani = finalPuani;
    }

    @Override
    public int puanHesapla() {
        return (vize * 4 + finalPuani * 6) / 10;
    }
}

public class SoyutVeArayuz {
    public static void main(String[] args) {
        DegerlendirmeOgesi sinav = new YaziliSinav("NYP101", 70, 90);
        Notlandirilabilir sozlesme = sinav;
        System.out.println(sinav.ozet());
        System.out.println("Arayüz üzerinden: " + sozlesme.puanHesapla());
    }
}
