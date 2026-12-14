package tr.edu.universite.kayit.model;

public final class SecmeliDers extends Ders {
    public SecmeliDers(String kod, String ad, int kredi, OgretimUyesi dersiVeren) {
        super(kod, ad, kredi, dersiVeren);
    }

    @Override public int ucretHesapla() { return 100 * krediHesapla(); }
}
