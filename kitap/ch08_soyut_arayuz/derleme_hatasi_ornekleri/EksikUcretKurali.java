public class EksikUcretKurali {
    public static void main(String[] args) {
        System.out.println(new StajDersi().ucretHesapla());
    }
}

abstract class Ders {
    public abstract int ucretHesapla();
}

final class StajDersi extends Ders {
}
