package tr.edu.universite.kayit.kurallar;

public final class KrediSiniriAsildiException extends KayitReddiException {
    public KrediSiniriAsildiException(String kod, int istenen, int kalan) {
        super(kod, istenen + " kredi isteniyor, " + kalan + " kredi kaldı");
    }
}
