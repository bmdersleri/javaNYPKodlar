public class OrtakPuanKatkisi {
    public static void main(String[] args) {
        Degerlendirme[] plan = {new YaziliSinav("SINAV", 78, 40), new Sunum("SUNUM", 92, 10, true)};
        for (Degerlendirme kayit : plan) {
            System.out.println(kayit.getKod() + ": " + kayit.agirlikliPuan());
        }
    }
}
class Degerlendirme {
    private final String kod;
    private final int puan, agirlik;
    Degerlendirme(String kod, int puan, int agirlik) {
        this.kod = kod;
        this.puan = puan;
        this.agirlik = agirlik;
    }
    public final String getKod() { return kod; }
    public final int getAgirlik() { return agirlik; }
    protected final int getPuan() { return puan; }
    public int agirlikliPuan() { return puan * agirlik; }
}
final class YaziliSinav extends Degerlendirme {
    YaziliSinav(String kod, int puan, int agirlik) { super(kod, puan, agirlik); }
}
final class Sunum extends Degerlendirme {
    private final boolean suresiAsildi;
    Sunum(String kod, int puan, int agirlik, boolean suresiAsildi) {
        super(kod, puan, agirlik);
        this.suresiAsildi = suresiAsildi;
    }
    @Override public int agirlikliPuan() {
        int puan = suresiAsildi ? Math.max(0, getPuan() - 4) : getPuan();
        return puan * getAgirlik();
    }
}
