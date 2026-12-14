public class DersMetinGosterimi {
    public static void main(String[] args) {
        Object ders = new Ders("BLM204", "Nesneye Yönelik Programlama");
        System.out.println("Gerçek sınıf: " + ders.getClass().getName());
        System.out.println("Kayıt satırı: " + ders);
    }
}

final class Ders {
    private final String kod;
    private final String ad;

    Ders(String kod, String ad) {
        this.kod = kod;
        this.ad = ad;
    }

    @Override
    public String toString() {
        return kod + " | " + ad;
    }
}
