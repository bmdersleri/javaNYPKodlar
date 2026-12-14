public class OrtakKrediToplami {
    static int toplamKredi(Ders[] dersler) {
        int toplam = 0;
        for (Ders ders : dersler) {
            toplam += ders.krediHesapla();
        }
        return toplam;
    }
    public static void main(String[] args) {
        Ders zorunlu = new ZorunluDers(4), secmeli = new SecmeliDers(3);
        Ders laboratuvar = new LaboratuvarliDers(2);
        Ders[] ilk = {zorunlu, secmeli, laboratuvar};
        Ders[] stajli = {zorunlu, secmeli, laboratuvar, new StajDersi()};
        System.out.println("İlk toplam: " + toplamKredi(ilk));
        System.out.println("Stajlı toplam: " + toplamKredi(stajli));
    }
}
class Ders {
    private final int katalogKredisi;
    Ders(int katalogKredisi) { this.katalogKredisi = katalogKredisi; }
    public int krediHesapla() { return katalogKredisi; }
}
final class ZorunluDers extends Ders { ZorunluDers(int kredi) { super(kredi); } }
final class SecmeliDers extends Ders { SecmeliDers(int kredi) { super(kredi); } }
final class LaboratuvarliDers extends Ders {
    LaboratuvarliDers(int kredi) { super(kredi); }
    @Override public int krediHesapla() { return super.krediHesapla() + 1; }
}
final class StajDersi extends Ders { StajDersi() { super(6); } }
