public class IstisnaKarsilastirma {
    // Exception'dan türeyen istisna checked'dir
    static class NotBicimiException extends Exception {
        NotBicimiException(String ileti, Throwable neden) {
            super(ileti, neden);
        }
    }

    static class KayitGunlugu implements AutoCloseable {
        KayitGunlugu() { System.out.println("Günlük açıldı"); }

        @Override
        public void close() { System.out.println("Günlük kapandı"); }
    }

    // throws bildirimi C# ve Python'da yoktur; Java'da çağıran yakalamak ya da bildirmek zorundadır
    static int puanOku(String metin) throws NotBicimiException {
        try {
            return Integer.parseInt(metin);
        } catch (NumberFormatException hata) {
            throw new NotBicimiException("Puan sayı değil: " + metin, hata);
        }
    }

    public static void main(String[] args) {
        // C#: using var gunluk = ...; Python: with ... as gunluk:
        try (KayitGunlugu gunluk = new KayitGunlugu()) {
            System.out.println("Puan: " + puanOku("85"));
            System.out.println("Puan: " + puanOku("8S"));
        } catch (NotBicimiException hata) {
            System.out.println(hata.getMessage() + " | neden: "
                    + hata.getCause().getClass().getSimpleName());
        }
    }
}
