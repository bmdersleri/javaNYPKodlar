public class TurZinciriKarsilastirma {
    static int zincirle(Ders ders) {
        if (ders instanceof LaboratuvarliDers) {
            return 200;
        } else if (ders instanceof SecmeliDers) {
            return 100 * ders.getKredi();
        }
        return 0;
    }

    static int ortakHesapla(Ders ders) {
        return ders.ucretHesapla();
    }

    public static void main(String[] args) {
        Ders[] dersler = {new LaboratuvarliDers(), new SecmeliDers(3), new StajDersi()};
        for (Ders ders : dersler) {
            System.out.println(ders.getClass().getSimpleName() + " | zincir: "
                    + zincirle(ders) + " TL, ders hesabı: " + ortakHesapla(ders) + " TL");
        }
    }
}

class Ders {
    private final int kredi;

    Ders(int kredi) {
        this.kredi = kredi;
    }

    int getKredi() {
        return kredi;
    }

    int ucretHesapla() {
        return 0;
    }
}

final class LaboratuvarliDers extends Ders {
    LaboratuvarliDers() {
        super(2);
    }

    @Override
    int ucretHesapla() {
        return 200;
    }
}

final class SecmeliDers extends Ders {
    SecmeliDers(int kredi) {
        super(kredi);
    }

    @Override
    int ucretHesapla() {
        return 100 * getKredi();
    }
}

final class StajDersi extends Ders {
    StajDersi() {
        super(6);
    }

    @Override
    int ucretHesapla() {
        return 150;
    }
}
