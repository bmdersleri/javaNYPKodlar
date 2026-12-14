package tr.edu.universite.kayit.kurallar;

// Beklenen kayıt retlerinin ortak üst türü (checked istisna)
public class KayitReddiException extends Exception {
    private final String dersKodu;

    protected KayitReddiException(String dersKodu, String ileti) {
        super(ileti);
        this.dersKodu = dersKodu;
    }

    public final String getDersKodu() { return dersKodu; }
}
