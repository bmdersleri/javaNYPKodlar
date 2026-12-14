public class BildirilmeyenRet {
    static void basvur() throws KontenjanDoluException {
        throw new KontenjanDoluException();
    }

    public static void main(String[] args) {
        basvur();
    }
}

final class KontenjanDoluException extends Exception {
    private static final long serialVersionUID = 1L;
}
