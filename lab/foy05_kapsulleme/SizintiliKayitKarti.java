public class SizintiliKayitKarti {
    public static void main(String[] args) {
        HataliKart kart = new HataliKart(new KartDersi(4), new KartDersi(4));
        System.out.println("İlk toplam: " + kart.toplamKredi());

        KartDersi[] ekran = kart.getDersler();
        ekran[0] = new KartDersi(8);

        System.out.println("Ekran güncellemesinden sonra: " + kart.toplamKredi());
    }
}

final class KartDersi {
    private final int kredi;

    KartDersi(int kredi) {
        if (kredi < 1 || kredi > 10) {
            throw new IllegalArgumentException("Geçersiz kredi");
        }
        this.kredi = kredi;
    }

    int getKredi() {
        return kredi;
    }
}

class HataliKart {
    private static final int AZAMI_KREDI = 10;
    private final KartDersi[] dersler;

    HataliKart(KartDersi ilk, KartDersi ikinci) {
        if (ilk.getKredi() + ikinci.getKredi() > AZAMI_KREDI) {
            throw new IllegalArgumentException("Kredi sınırı aşıldı");
        }
        dersler = new KartDersi[] {ilk, ikinci};
    }

    KartDersi[] getDersler() {
        return dersler;
    }

    int toplamKredi() {
        return dersler[0].getKredi() + dersler[1].getKredi();
    }
}
