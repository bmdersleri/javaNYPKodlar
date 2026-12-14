public class Ders {
    public static final int AZAMI_KREDI = 10;
    private static int acilanDersSayisi;

    private final String kod;
    private String ad;
    protected int kredi;
    int kontenjan;

    public Ders(String kod, String ad, int kredi) {
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
        acilanDersSayisi++;
    }

    public String getKod() {
        return kod;
    }

    public static int acilanDersSayisi() {
        return acilanDersSayisi;
    }

    boolean kontenjanVarMi(int kayitliSayi) {
        return kayitliSayi < kontenjan;
    }

    private boolean krediGecerliMi() {
        return kredi > 0 && kredi <= AZAMI_KREDI;
    }
}
