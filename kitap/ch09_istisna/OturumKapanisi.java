public class OturumKapanisi {
    public static void main(String[] args) {
        try (KayitOturumu kayit = new KayitOturumu("Kayıt", false);
             KayitOturumu rapor = new KayitOturumu("Rapor", true)) {
            kayit.kontrolEt();
            rapor.kontrolEt();
            throw new IllegalStateException("Kayıt gövdesi başarısız");
        } catch (IllegalStateException hata) {
            System.out.println("Asıl: " + hata.getMessage());
            for (Throwable ikincil : hata.getSuppressed()) {
                System.out.println("Bastırılmış: " + ikincil.getMessage());
            }
        }
    }
}
final class KayitOturumu implements AutoCloseable {
    private final String ad;
    private final boolean kapanisHatasi;
    KayitOturumu(String ad, boolean kapanisHatasi) {
        this.ad = ad;
        this.kapanisHatasi = kapanisHatasi;
        System.out.println("Açıldı: " + ad);
    }
    void kontrolEt() { System.out.println("Kullanımda: " + ad); }
    @Override public void close() {
        System.out.println("Kapatılıyor: " + ad);
        if (kapanisHatasi) { throw new IllegalStateException("Kapanış başarısız: " + ad); }
    }
}
