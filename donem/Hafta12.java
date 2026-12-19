public class Hafta12 {
    sealed interface Sonuc permits Kabul, Ret {}
    record Kabul(String kod) implements Sonuc {}
    record Ret(String neden) implements Sonuc {}

    static Sonuc dene(Hafta05.Sube s) {
        try {
            Hafta09.kaydet(s);
            return new Kabul(s.ders.kod);
        } catch (Hafta09.Dolu hata) {
            return new Ret(hata.getMessage());
        }
    }

    static String metin(Sonuc sonuc) {
        return switch (sonuc) {
            case Kabul k -> "Kabul " + k.kod();
            case Ret r -> "Ret " + r.neden();
        };
    }

    static void main() {
        var s = Hafta05.ornek();
        System.out.println(metin(dene(s)));
        System.out.println(metin(dene(s)));
    }
}
