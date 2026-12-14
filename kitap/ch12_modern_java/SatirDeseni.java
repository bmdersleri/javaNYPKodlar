enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }

record TranskriptSatiri(Donem donem, String kod, int kredi, HarfNotu harf) {}

public class SatirDeseni {
    public static void main(String[] args) {
        Object veri = new TranskriptSatiri(Donem.GUZ, "NYP101", 4, HarfNotu.AA);
        if (veri instanceof TranskriptSatiri(var donem, var kod, var kredi, HarfNotu harf)) {
            System.out.println(donem + " | " + kod + " | " + kredi + " | " + harf);
        }
    }
}
