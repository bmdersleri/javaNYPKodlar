enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }

record TranskriptSatiri(Donem donem, String kod, int kredi, HarfNotu harf) {}

public class SatirKarsilastir {
    public static void main(String[] args) {
        TranskriptSatiri ilk = new TranskriptSatiri(Donem.GUZ, "NYP101", 4, HarfNotu.AA);
        TranskriptSatiri ikinci = new TranskriptSatiri(Donem.GUZ, "NYP101", 4, HarfNotu.AA);
        TranskriptSatiri ucuncu = new TranskriptSatiri(Donem.BAHAR, "NYP101", 4, HarfNotu.AA);
        System.out.println(ilk.equals(ikinci));
        System.out.println(ilk == ikinci);
        System.out.println(ilk.equals(ucuncu));
        System.out.println(ucuncu);
    }
}
