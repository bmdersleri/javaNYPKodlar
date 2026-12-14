public class LabNullYuva {
    public static void main(String[] args) {
        Ders[] dersler = new Ders[3];
        dersler[0] = new Ders("BLM204", 4);
        dersler[2] = dersler[0];
        dersler[2].kredi = 5;
        int dolu = 0;
        for (Ders ders : dersler) {
            if (ders == null) {
                System.out.println("boş yuva");
            } else {
                dolu++;
                System.out.println(ders.kod + " " + ders.kredi);
            }
        }
        System.out.println("Dolu yuva: " + dolu + ", aynı nesne: " + (dersler[0] == dersler[2]));
        try {
            dersler[1].kredi = 3;
        } catch (NullPointerException hata) {
            System.out.println("dersler[1]: " + hata.getClass().getSimpleName());
        }
    }
}

class Ders {
    String kod;
    int kredi;

    Ders(String kod, int kredi) {
        this.kod = kod;
        this.kredi = kredi;
    }
}
