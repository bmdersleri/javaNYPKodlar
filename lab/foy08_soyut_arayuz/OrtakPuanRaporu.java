import java.util.Arrays;

public class OrtakPuanRaporu {
    public static void main(String[] args) {
        Notlandirilabilir[] ogeler = {
            new YaziliSinav(82),
            new Odev(75, 4),
            new ProjeEkibi(new String[] {"Hatice", "İdil"}, 91)
        };
        for (Notlandirilabilir oge : ogeler) {
            System.out.println(oge.puanHesapla() + " puan | " + oge.harfNotu());
        }
        System.out.println("100 geçerli puan: " + Notlandirilabilir.gecerliPuan(100));
        System.out.println("101 geçerli puan: " + Notlandirilabilir.gecerliPuan(101));
    }
}

interface Notlandirilabilir {
    int AZAMI_PUAN = 100;

    int puanHesapla();

    default String harfNotu() {
        int puan = puanHesapla();
        if (puan >= 85) {
            return "AA";
        }
        return puan >= 70 ? "BB" : "CC veya altı";
    }

    static boolean gecerliPuan(int puan) {
        return puan >= 0 && puan <= AZAMI_PUAN;
    }
}

class Degerlendirme {
    private final int hamPuan;

    protected Degerlendirme(int hamPuan) {
        if (!Notlandirilabilir.gecerliPuan(hamPuan)) {
            throw new IllegalArgumentException("Geçersiz sınav puanı");
        }
        this.hamPuan = hamPuan;
    }

    protected final int getHamPuan() {
        return hamPuan;
    }
}

final class YaziliSinav extends Degerlendirme implements Notlandirilabilir {
    YaziliSinav(int hamPuan) {
        super(hamPuan);
    }

    @Override
    public int puanHesapla() {
        return getHamPuan();
    }
}

final class Odev implements Notlandirilabilir {
    private final int icerik;
    private final int bicim;

    Odev(int icerik, int bicim) {
        if (icerik < 0 || icerik > 90 || bicim < 0 || bicim > 10) {
            throw new IllegalArgumentException("Ödev bileşenleri aralık dışında");
        }
        this.icerik = icerik;
        this.bicim = bicim;
    }

    @Override
    public int puanHesapla() {
        return icerik + bicim;
    }
}

final class ProjeEkibi implements Notlandirilabilir {
    private final String[] uyeler;
    private final int projePuani;

    ProjeEkibi(String[] uyeler, int projePuani) {
        if (uyeler == null || uyeler.length < 2 || !Notlandirilabilir.gecerliPuan(projePuani)) {
            throw new IllegalArgumentException("Geçersiz proje ekibi");
        }
        String[] kopya = Arrays.copyOf(uyeler, uyeler.length);
        for (String uye : kopya) {
            if (uye == null || uye.isBlank()) {
                throw new IllegalArgumentException("Üye adı gerekli");
            }
        }
        this.uyeler = kopya;
        this.projePuani = projePuani;
    }

    @Override
    public int puanHesapla() {
        return projePuani;
    }

    @Override
    public String harfNotu() {
        return Notlandirilabilir.super.harfNotu() + " | ekip: " + uyeler.length + " kişi";
    }
}
