public class StajUcretDenetimi {
    public static void main(String[] args) {
        Ders staj = new StajDersi();
        System.out.println("Staj: " + staj.ucretHesapla() + " TL");
    }
}
abstract class Ders {
    public abstract int ucretHesapla();
}
final class StajDersi extends Ders {
    @Override
    public int ucretHesapla() {
        return 150;
    }
}
