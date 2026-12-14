enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }

record TranskriptSatiri(Donem donem, String kod, int kredi, HarfNotu harf) {
    void krediArtir() {
        kredi = kredi + 1;
    }
}

public class BileseneAtama {}
