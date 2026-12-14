package tr.edu.universite.kayit.model;

// Kapalı ders hiyerarşisi: yalnızca izin listesindeki üç somut tür
public abstract sealed class Ders implements Comparable<Ders>
        permits ZorunluDers, SecmeliDers, LaboratuvarliDers {
    private final String kod, ad;
    private final int kredi;
    private final OgretimUyesi dersiVeren; // null: öğretim üyesi henüz atanmamış

    protected Ders(String kod, String ad, int kredi, OgretimUyesi dersiVeren) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}") || ad == null || ad.isBlank()
                || kredi < 1 || kredi > 12)
            throw new IllegalArgumentException("Geçersiz ders bilgisi: " + kod);
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
        this.dersiVeren = dersiVeren;
    }

    public final String getKod() { return kod; }
    public final String getAd() { return ad; }
    public int krediHesapla() { return kredi; }
    public abstract int ucretHesapla();

    public final String hocaMetni() { return dersiVeren == null ? "atanmamış" : dersiVeren.tamAd(); }

    // Kimlik ders koduna bağlıdır; alt türler bu sözleşmeyi değiştiremez
    @Override public final int compareTo(Ders diger) { return kod.compareTo(diger.kod); }
    @Override public final boolean equals(Object diger) { return diger instanceof Ders d && kod.equals(d.kod); }
    @Override public final int hashCode() { return kod.hashCode(); }
    @Override public final String toString() { return kod + " | " + ad; }
}
