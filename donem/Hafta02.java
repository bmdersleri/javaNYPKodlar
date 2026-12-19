public class Hafta02 {
    static int kredi(String deger) {
        int n = Integer.parseInt(deger);
        if (n < 1 || n > 8) throw new IllegalArgumentException("Kredi 1–8 olmalı");
        return n;
    }

    static void main(String[] args) {
        System.out.println("NYP101 kredi = " + kredi(args.length == 0 ? "4" : args[0]));
    }
}
