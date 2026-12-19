public class Hafta05 {
    static class Sube {
        private int bos;
        final Hafta04.Ders ders;

        Sube(Hafta04.Ders ders, int kapasite) {
            if (kapasite < 0) throw new IllegalArgumentException("Negatif kapasite");
            this.ders = java.util.Objects.requireNonNull(ders);
            bos = kapasite;
        }

        boolean kaydet() {
            if (bos == 0) return false;
            bos--;
            return true;
        }

        int bosYer() { return bos; }
    }

    static Sube ornek() { return new Sube(new Hafta04.Ders("NYP101", 4), 1); }

    static void main() {
        Sube s = ornek();
        System.out.println(s.kaydet() + " " + s.kaydet() + " kalan=" + s.bosYer());
    }
}
