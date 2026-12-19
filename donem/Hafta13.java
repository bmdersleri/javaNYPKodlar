public class Hafta13 {
    static void kayitRaporu(java.util.function.Consumer<String> hedef) {
        var tablo = Hafta10.katalog();
        var s = tablo.get("NYP101");
        hedef.accept(Hafta12.metin(Hafta12.dene(s)));
        hedef.accept(Hafta12.metin(Hafta12.dene(s)));
        hedef.accept("Uygun " + Hafta11.uygunlar(tablo.values()));
    }

    static void main() {
        kayitRaporu(System.out::println);
    }
}
