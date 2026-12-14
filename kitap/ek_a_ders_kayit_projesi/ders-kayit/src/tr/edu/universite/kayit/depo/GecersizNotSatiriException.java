package tr.edu.universite.kayit.depo;

public final class GecersizNotSatiriException extends Exception {
    public GecersizNotSatiriException(int no, String neden, Throwable kaynak) {
        super("Satır " + no + ": " + neden, kaynak);
    }
}
