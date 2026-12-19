public class Hafta08 {
    interface Kural {
        boolean uygun(Hafta05.Sube s);
    }

    static class YerVar implements Kural {
        public boolean uygun(Hafta05.Sube s) { return s.bosYer() > 0; }
    }

    static void main() {
        Kural k = new YerVar();
        Hafta05.Sube s = Hafta05.ornek();
        System.out.println(k.uygun(s));
        s.kaydet();
        System.out.println(k.uygun(s));
    }
}
