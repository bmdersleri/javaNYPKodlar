public class DonemSonuNotuIskelet {
    public static void main(String[] args) {
        Degerlendirme sinav = new YaziliSinav("SINAV", 78, 50);
        System.out.println(sinav.getKod() + " katkısı: " + sinav.agirlikliPuan());
    }
}

class Degerlendirme {
    private final String kod;
    private final int puan;
    private final int agirlik;

    Degerlendirme(String kod, int puan, int agirlik) {
        if (kod == null || kod.isBlank() || puan < 0 || puan > 100
                || agirlik < 1 || agirlik > 100) {
            throw new IllegalArgumentException("Geçersiz değerlendirme");
        }
        this.kod = kod;
        this.puan = puan;
        this.agirlik = agirlik;
    }

    public final String getKod() {
        return kod;
    }

    public final int getAgirlik() {
        return agirlik;
    }

    protected final int getPuan() {
        return puan;
    }

    public int agirlikliPuan() {
        return puan * agirlik;
    }

    @Override
    public final boolean equals(Object diger) {
        return diger instanceof Degerlendirme kayit && kod.equals(kayit.kod);
    }

    @Override
    public final int hashCode() {
        return kod.hashCode();
    }
}

final class YaziliSinav extends Degerlendirme {
    YaziliSinav(String kod, int puan, int agirlik) {
        super(kod, puan, agirlik);
    }

    @Override
    public int agirlikliPuan() {
        return super.agirlikliPuan();
    }
}
