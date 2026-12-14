public class OrtakPuanRaporu {
    public static void main(String[] args) {
        Notlandirilabilir[] ogeler = {new YaziliSinav(82), new Odev(75, 4),
                new ProjeEkibi(91, 2)};
        for (Notlandirilabilir oge : ogeler) {
            System.out.println(oge.puanHesapla() + " puan | " + oge.harfNotu());
        }
        System.out.println("101 geçerli puan: " + Notlandirilabilir.gecerliPuan(101));
    }
}
interface Notlandirilabilir {
    int AZAMI_PUAN = 100;
    int puanHesapla();
    default String harfNotu() {
        int puan = puanHesapla();
        return puan >= 85 ? "AA" : puan >= 70 ? "BB" : "CC veya altı";
    }
    static boolean gecerliPuan(int puan) {
        return puan >= 0 && puan <= AZAMI_PUAN;
    }
}
final class YaziliSinav implements Notlandirilabilir {
    private final int hamPuan;
    YaziliSinav(int hamPuan) { this.hamPuan = hamPuan; }
    public int puanHesapla() { return hamPuan; }
}
final class Odev implements Notlandirilabilir {
    private final int icerik, bicim;
    Odev(int icerik, int bicim) { this.icerik = icerik; this.bicim = bicim; }
    public int puanHesapla() { return icerik + bicim; }
}
final class ProjeEkibi implements Notlandirilabilir {
    private final int projePuani, uyeSayisi;
    ProjeEkibi(int projePuani, int uyeSayisi) { this.projePuani = projePuani; this.uyeSayisi = uyeSayisi; }
    public int puanHesapla() { return projePuani; }
    public String harfNotu() { return Notlandirilabilir.super.harfNotu() + " | ekip: " + uyeSayisi + " kişi"; }
}
