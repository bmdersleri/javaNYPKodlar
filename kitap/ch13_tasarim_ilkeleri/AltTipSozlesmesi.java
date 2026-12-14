import java.util.List;

interface Notlandirilabilir {
    int puanHesapla();
}

final class SinavDersi implements Notlandirilabilir {
    public int puanHesapla() { return 80; }
}

final class StajDersi implements Notlandirilabilir {
    public int puanHesapla() { throw new UnsupportedOperationException(); }
}

public class AltTipSozlesmesi {
    public static void main(String[] args) {
        List<Notlandirilabilir> dersler = List.of(new SinavDersi(), new StajDersi(), new SinavDersi());
        int toplam = 0;
        try {
            for (Notlandirilabilir ders : dersler) {
                int puan = ders.puanHesapla();
                toplam += puan;
                System.out.println("Puan: " + puan);
            }
            System.out.println("Ortalama: " + toplam / dersler.size());
        } catch (UnsupportedOperationException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }
    }
}
