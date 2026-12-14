public class KapanisTahmini {
    static void dene(String baslik, boolean govdeHatasi, boolean kapanisHatasi) {
        System.out.println(baslik);
        try (KayitOturumu rapor = new KayitOturumu("Rapor", kapanisHatasi);
             KayitOturumu kayit = new KayitOturumu("Kayıt", false)) {
            kayit.kontrolEt();
            rapor.kontrolEt();
            if (govdeHatasi) {
                throw new IllegalStateException("Kayıt gövdesi başarısız");
            }
            System.out.println("Gövde tamamlandı.");
        } catch (IllegalStateException hata) {
            System.out.println("Asıl: " + hata.getClass().getSimpleName() + " — " + hata.getMessage());
            for (Throwable ikincil : hata.getSuppressed()) {
                System.out.println("Bastırılmış: " + ikincil.getClass().getSimpleName()
                        + " — " + ikincil.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        dene("Gövde ve kapanış hatası", true, true);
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

    void kontrolEt() {
        System.out.println("Kullanımda: " + ad);
    }

    @Override
    public void close() {
        System.out.println("Kapatılıyor: " + ad);
        if (kapanisHatasi) {
            throw new IllegalStateException("Kapanış başarısız: " + ad);
        }
    }
}
