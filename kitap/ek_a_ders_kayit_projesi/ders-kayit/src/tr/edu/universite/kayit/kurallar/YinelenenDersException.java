package tr.edu.universite.kayit.kurallar;

public final class YinelenenDersException extends KayitReddiException {
    public YinelenenDersException(String kod) {
        super(kod, "ders zaten kayıtlı");
    }
}
