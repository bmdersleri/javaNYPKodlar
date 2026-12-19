public class Hafta09 {
    static class Dolu extends Exception {
        Dolu(String kod) { super(kod + " dolu"); }
    }

    static void kaydet(Hafta05.Sube s) throws Dolu {
        if (!new Hafta08.YerVar().uygun(s) || !s.kaydet()) throw new Dolu(s.ders.kod);
    }

    static void main() {
        Hafta05.Sube s = Hafta05.ornek();
        try {
            kaydet(s);
            kaydet(s);
        } catch (Dolu hata) {
            System.out.println(hata.getMessage());
        }
    }
}
