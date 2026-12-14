public class SabitDiziSiniri {
    public static void main(String[] args) {
        Ders[] dersler = new Ders[4];
        int dersSayisi = 0;
        for (String kod : new String[]{"NYP101", "NYP102", "NYP103", "NYP104"}) {
            dersler[dersSayisi] = new Ders(kod);
            dersSayisi++;
        }
        Ders aday = new Ders("NYP105");
        System.out.println("Dizi dolu: " + (dersSayisi == dersler.length));
        Ders[] genis = new Ders[dersler.length * 2];
        System.arraycopy(dersler, 0, genis, 0, dersSayisi);
        dersler = genis;
        dersler[dersSayisi] = aday;
        dersSayisi++;
        int bakilan = 0;
        for (int i = 0; i < dersSayisi; i++) {
            bakilan++;
            if (dersler[i].getKod().equals(aday.getKod())) {
                break;
            }
        }
        System.out.println("Ders sayısı: " + dersSayisi);
        System.out.println("Son dersi bulmak için bakılan öğe: " + bakilan);

        Object[] kutu = {dersler[0], dersler[1], "NYP103"};
        try {
            for (Object oge : kutu) {
                Ders ders = (Ders) oge;
                System.out.println(ders.getKod());
            }
        } catch (ClassCastException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }
    }
}

final class Ders {
    private final String kod;

    Ders(String kod) {
        this.kod = kod;
    }

    String getKod() {
        return kod;
    }
}
