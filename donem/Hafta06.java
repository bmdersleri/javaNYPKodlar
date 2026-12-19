public class Hafta06 {
    static class Zorunlu extends Hafta04.Ders {
        Zorunlu() { super("NYP101", 4); }
    }

    static class Secmeli extends Hafta04.Ders {
        Secmeli() { super("NYP205", 3); }

        // Örnek program kuralı: seçmeli katkısı en çok iki kredi.
        @Override int katkı() { return Math.min(kredi, 2); }
    }

    static void main() {
        System.out.println(new Zorunlu().kod + " " + new Secmeli().kod);
    }
}
