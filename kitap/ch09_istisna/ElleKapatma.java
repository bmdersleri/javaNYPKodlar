public class ElleKapatma {
    static void dene() {
        try {
            throw new IllegalStateException("Kayıt gövdesi başarısız");
        } finally {
            System.out.println("Elle kapatma denendi.");
            kapat();
        }
    }

    static void kapat() {
        throw new IllegalStateException("Kapanış başarısız");
    }

    public static void main(String[] args) {
        try {
            dene();
        } catch (IllegalStateException hata) {
            System.out.println("Görünen ileti: " + hata.getMessage());
            System.out.println("Bastırılmış sayısı: " + hata.getSuppressed().length);
        }
    }
}
