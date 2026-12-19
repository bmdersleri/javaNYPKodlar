public class Hafta04 {
    static class Ders {
        final String kod;
        final int kredi;

        Ders(String kod, int kredi) {
            this.kod = kod;
            this.kredi = Hafta02.kredi(Integer.toString(kredi));
        }

        int katkı() { return kredi; }
    }

    static void main() {
        Ders d = new Ders("NYP101", 4);
        System.out.println(d.kod + " • " + d.katkı());
    }
}
