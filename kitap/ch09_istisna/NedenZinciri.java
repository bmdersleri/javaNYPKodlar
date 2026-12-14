public class NedenZinciri {
    static int puanOku(String metin) throws NotBicimiException {
        try {
            return Integer.parseInt(metin);
        } catch (NumberFormatException neden) {
            throw new NotBicimiException("Puan alanı tamsayı olmalı", neden);
        }
    }

    public static void main(String[] args) {
        try {
            puanOku("üç");
        } catch (NotBicimiException hata) {
            System.out.println("Alan iletisi: " + hata.getMessage());
            Throwable neden = hata.getCause();
            System.out.println("Neden türü: " + neden.getClass().getSimpleName());
        }
    }
}

final class NotBicimiException extends Exception {
    private static final long serialVersionUID = 1L;

    NotBicimiException(String ileti, Throwable neden) {
        super(ileti, neden);
    }
}
