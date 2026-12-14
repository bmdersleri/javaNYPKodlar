public class SomutDersSorunu {
    public static void main(String[] args) {
        Ders zorunlu = new ZorunluDers();
        Ders tanimsiz = new Ders();
        Ders staj = new StajDersi();
        System.out.println("Zorunlu ders: " + zorunlu.ucretHesapla() + " TL");
        System.out.println("Tanımsız ders: " + tanimsiz.ucretHesapla() + " TL");
        System.out.println("Staj: " + staj.ucretHesapla() + " TL");
    }
}

class Ders {
    public int ucretHesapla() {
        return 0;
    }
}

final class ZorunluDers extends Ders {
    @Override
    public int ucretHesapla() {
        return 0;
    }
}

final class StajDersi extends Ders {
}
