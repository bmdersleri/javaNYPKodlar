package tr.edu.universite.kayit.kurallar;

public final class KontenjanDoluException extends KayitReddiException {
    public KontenjanDoluException(String kod, int kontenjan) {
        super(kod, kontenjan + " derslik kontenjan dolu");
    }
}
