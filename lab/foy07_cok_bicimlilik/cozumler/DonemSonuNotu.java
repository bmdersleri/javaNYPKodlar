import java.util.HashSet;

public class DonemSonuNotu {
    static int donemPuani(Degerlendirme[] plan) {
        HashSet<Degerlendirme> gorulenler = new HashSet<>();
        int toplamAgirlik = 0;
        int agirlikliToplam = 0;

        for (Degerlendirme kayit : plan) {
            if (!gorulenler.add(kayit)) {
                throw new IllegalArgumentException("Yinelenen değerlendirme: " + kayit.getKod());
            }
            toplamAgirlik += kayit.getAgirlik();
            agirlikliToplam += kayit.agirlikliPuan();
        }
        if (toplamAgirlik != 100) {
            throw new IllegalArgumentException("Toplam ağırlık yüzde 100 olmalı");
        }
        return (agirlikliToplam + 50) / 100;
    }

    static String harfNotu(int puan) {
        if (puan >= 85) {
            return "AA";
        }
        if (puan >= 70) {
            return "BB";
        }
        if (puan >= 55) {
            return "CC";
        }
        return "FF";
    }

    static void planYaz(String baslik, Degerlendirme[] plan) {
        int puan = donemPuani(plan);
        System.out.println(baslik + " | " + puan + " puan, harf notu " + harfNotu(puan));
    }

    public static void main(String[] args) {
        Degerlendirme proje = new ProjeDegerlendirmesi("PROJE", 86, 30, true);
        Degerlendirme rapor = new LaboratuvarRaporu("LAB", 76, 20);
        Degerlendirme[] ilkPlan = {new YaziliSinav("SINAV", 78, 50), proje, rapor};
        Degerlendirme[] sunumluPlan = {
            new YaziliSinav("SINAV", 78, 40), proje, rapor, new Sunum("SUNUM", 92, 10, true)
        };
        planYaz("İlk plan", ilkPlan);
        planYaz("Sunumlu plan", sunumluPlan);

        Degerlendirme[] tekrarliPlan = {
            new YaziliSinav("SINAV", 78, 50), proje,
            new ProjeDegerlendirmesi("PROJE", 82, 20, false)
        };
        try {
            planYaz("Yinelenen plan", tekrarliPlan);
        } catch (IllegalArgumentException hata) {
            System.out.println("Plan reddedildi: " + hata.getMessage());
        }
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

final class ProjeDegerlendirmesi extends Degerlendirme {
    private final boolean zamaninda;

    ProjeDegerlendirmesi(String kod, int puan, int agirlik, boolean zamaninda) {
        super(kod, puan, agirlik);
        this.zamaninda = zamaninda;
    }

    @Override
    public int agirlikliPuan() {
        int katkiliPuan = zamaninda ? Math.min(100, getPuan() + 5) : getPuan();
        return katkiliPuan * getAgirlik();
    }
}

final class LaboratuvarRaporu extends Degerlendirme {
    LaboratuvarRaporu(String kod, int puan, int agirlik) {
        super(kod, puan, agirlik);
    }

    @Override
    public int agirlikliPuan() {
        return Math.max(0, getPuan() - 2) * getAgirlik();
    }
}

final class Sunum extends Degerlendirme {
    private final boolean suresiAsildi;

    Sunum(String kod, int puan, int agirlik, boolean suresiAsildi) {
        super(kod, puan, agirlik);
        this.suresiAsildi = suresiAsildi;
    }

    @Override
    public int agirlikliPuan() {
        int gecerliPuan = suresiAsildi ? Math.max(0, getPuan() - 4) : getPuan();
        return gecerliPuan * getAgirlik();
    }
}
