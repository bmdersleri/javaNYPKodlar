enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }

record TranskriptSatiri(Donem donem, String kod, int kredi, HarfNotu harf) {}

public class DesenleAyir {
    public static void main(String[] args) {
        Object veri = new TranskriptSatiri(Donem.BAHAR, "NYP104", 4, HarfNotu.BB);
        if (veri instanceof TranskriptSatiri(var donem, var kod, var kredi, HarfNotu harf)) {
            System.out.println(kod + " | " + harf + " | " + donem + " | " + kredi);
        }
    }
}
