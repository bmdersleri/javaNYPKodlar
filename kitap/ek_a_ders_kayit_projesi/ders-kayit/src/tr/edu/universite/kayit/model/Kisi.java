package tr.edu.universite.kayit.model;

// Öğrenci ve öğretim üyesinin ortak kimliği; doğrudan örneği oluşturulmaz
public abstract class Kisi {
    private final String ad, kimlikKodu;

    protected Kisi(String ad, String kimlikKodu) {
        if (ad == null || ad.isBlank()) throw new IllegalArgumentException("Kişi adı gerekli");
        if (kimlikKodu == null || !kimlikKodu.matches("K[0-9]{3}"))
            throw new IllegalArgumentException("Geçersiz kimlik kodu: " + kimlikKodu);
        this.ad = ad;
        this.kimlikKodu = kimlikKodu;
    }

    public final String getAd() { return ad; }
    protected final String kimlikEtiketi() { return kimlikKodu + " | " + ad; }
    public abstract String tanitim();
}
