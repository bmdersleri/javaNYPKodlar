package tr.edu.universite.kayit.model;

public final class LaboratuvarliDers extends Ders {
    public LaboratuvarliDers(String kod, String ad, int kredi, OgretimUyesi dersiVeren) {
        super(kod, ad, kredi, dersiVeren);
    }

    @Override public int krediHesapla() { return super.krediHesapla() + 1; }
    @Override public int ucretHesapla() { return 200; }
}
