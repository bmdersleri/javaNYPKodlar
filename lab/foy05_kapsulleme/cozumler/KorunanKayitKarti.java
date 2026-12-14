import java.util.Arrays;

public class KorunanKayitKarti {
    public static void main(String[] args) {
        GuvenliKart kart = new GuvenliKart(new SabitKartDersi(4), new SabitKartDersi(4));
        System.out.println("İlk toplam: " + kart.toplamKredi());

        SabitKartDersi[] ekran = kart.getDersler();
        ekran[0] = new SabitKartDersi(8);
        System.out.println("Ekran kopyasındaki ilk kredi: " + ekran[0].getKredi());
        System.out.println("Korunan ilk kredi: " + kart.getDersler()[0].getKredi());
        System.out.println("Ekran güncellemesinden sonra: " + kart.toplamKredi());
    }
}

final class SabitKartDersi {
    private final int kredi;

    SabitKartDersi(int kredi) {
        if (kredi < 1 || kredi > 10) {
            throw new IllegalArgumentException("Geçersiz kredi");
        }
        this.kredi = kredi;
    }

    int getKredi() {
        return kredi;
    }
}

class GuvenliKart {
    private static final int AZAMI_KREDI = 10;
    private final SabitKartDersi[] dersler;

    GuvenliKart(SabitKartDersi ilk, SabitKartDersi ikinci) {
        if (ilk.getKredi() + ikinci.getKredi() > AZAMI_KREDI) {
            throw new IllegalArgumentException("Kredi sınırı aşıldı");
        }
        dersler = new SabitKartDersi[] {ilk, ikinci};
    }

    SabitKartDersi[] getDersler() {
        return Arrays.copyOf(dersler, dersler.length);
    }

    int toplamKredi() {
        return dersler[0].getKredi() + dersler[1].getKredi();
    }
}
