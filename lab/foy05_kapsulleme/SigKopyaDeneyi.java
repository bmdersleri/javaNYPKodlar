import java.util.Arrays;

public class SigKopyaDeneyi {
    public static void main(String[] args) {
        DersListesi liste = new DersListesi(new DegisenDers("BLM204", 4), new DegisenDers("MAT201", 3));
        System.out.println("Başlangıç toplamı: " + liste.toplamKredi());

        DegisenDers[] kopya = liste.getDersler();
        kopya[0] = new DegisenDers("FIZ201", 2);
        System.out.println("Hücre değiştikten sonra: " + liste.toplamKredi());

        kopya[1].setKredi(9);
        System.out.println("Eleman değiştikten sonra: " + liste.toplamKredi());
        System.out.println("Aynı dizi mi: " + (kopya == liste.getDersler()));
    }
}

class DegisenDers {
    private final String kod;
    private int kredi;

    DegisenDers(String kod, int kredi) {
        this.kod = kod;
        this.kredi = kredi;
    }

    String getKod() {
        return kod;
    }

    int getKredi() {
        return kredi;
    }

    void setKredi(int kredi) {
        this.kredi = kredi;
    }
}

class DersListesi {
    private final DegisenDers[] dersler;

    DersListesi(DegisenDers ilk, DegisenDers ikinci) {
        dersler = new DegisenDers[] {ilk, ikinci};
    }

    DegisenDers[] getDersler() {
        return Arrays.copyOf(dersler, dersler.length);
    }

    int toplamKredi() {
        int toplam = 0;
        for (DegisenDers ders : dersler) {
            toplam += ders.getKredi();
        }
        return toplam;
    }
}
