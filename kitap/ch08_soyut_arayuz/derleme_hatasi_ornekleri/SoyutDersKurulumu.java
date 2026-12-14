public class SoyutDersKurulumu {
    public static void main(String[] args) {
        Ders ders = new Ders();
        System.out.println(ders);
    }
}

abstract class Ders {
    public abstract int ucretHesapla();
}
