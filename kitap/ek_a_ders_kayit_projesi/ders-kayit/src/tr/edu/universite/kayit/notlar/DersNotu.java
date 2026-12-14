package tr.edu.universite.kayit.notlar;

public record DersNotu(int vize, int finalPuani) implements Notlandirilabilir {
    public DersNotu {
        if (vize < 0 || vize > AZAMI_PUAN || finalPuani < 0 || finalPuani > AZAMI_PUAN)
            throw new IllegalArgumentException("Puan 0 ile 100 arasında olmalı");
    }

    // Ağırlıklar öğretim amaçlıdır: vize %40, final %60, buçuk yukarı yuvarlanır
    @Override
    public int puanHesapla() { return (4 * vize + 6 * finalPuani + 5) / 10; }
}
