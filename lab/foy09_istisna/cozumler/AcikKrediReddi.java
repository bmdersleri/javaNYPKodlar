public class AcikKrediReddi {
    static int krediOku(String metin, int satir) throws GecersizKrediException {
        try {
            return Integer.parseInt(metin);
        } catch (NumberFormatException neden) {
            throw new GecersizKrediException("Geçersiz kredi, satır " + satir, neden);
        }
    }

    public static void main(String[] args) {
        int toplam = 0;
        int islenen = 0;
        String[] satirlar = {"4", "üç", "2"};
        for (int i = 0; i < satirlar.length; i++) {
            try {
                toplam += krediOku(satirlar[i], i + 1);
                islenen++;
            } catch (GecersizKrediException hata) {
                System.out.println(hata.getMessage());
                Throwable neden = hata.getCause();
                System.out.println("Neden: " + neden.getClass().getSimpleName());
            }
        }
        System.out.println("Kabul edilen satır: " + islenen);
        System.out.println("Kredi toplamı: " + toplam);
    }
}

final class GecersizKrediException extends Exception {
    private static final long serialVersionUID = 1L;

    GecersizKrediException(String ileti, Throwable neden) {
        super(ileti, neden);
    }
}
