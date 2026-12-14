public class RetSozlesmesi {
    static void basvur(boolean yerVar) throws KontenjanDoluException {
        dersEkle(yerVar);
    }

    static void dersEkle(boolean yerVar) throws KontenjanDoluException {
        if (!yerVar) {
            throw new KontenjanDoluException("BLM101");
        }
    }

    public static void main(String[] args) {
        for (boolean yerVar : new boolean[] {true, false}) {
            try {
                basvur(yerVar);
                System.out.println("Kayıt tamamlandı.");
            } catch (KontenjanDoluException hata) {
                System.out.println("Bekleme listesi seçeneği: " + hata.getMessage());
            }
        }
    }
}

final class KontenjanDoluException extends Exception {
    private static final long serialVersionUID = 1L;

    KontenjanDoluException(String kod) {
        super("Kontenjan dolu: " + kod);
    }
}
