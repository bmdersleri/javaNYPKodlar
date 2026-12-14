package tr.edu.universite.kayit.model;

public final class OgretimUyesi extends Kisi {
    private final String unvan;

    public OgretimUyesi(String ad, String kimlikKodu, String unvan) {
        super(ad, kimlikKodu);
        if (unvan == null || unvan.isBlank()) throw new IllegalArgumentException("Öğretim üyesinin unvanı gerekli");
        this.unvan = unvan;
    }

    public String tamAd() { return unvan + " " + getAd(); }

    @Override
    public String tanitim() { return kimlikEtiketi() + " | " + unvan; }
}
