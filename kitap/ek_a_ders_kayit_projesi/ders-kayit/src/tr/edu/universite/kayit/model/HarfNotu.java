package tr.edu.universite.kayit.model;

// Sınırlar öğretim amaçlıdır; sabitler yüksekten düşüğe sıralanır
public enum HarfNotu {
    AA(4.0, 85), BA(3.5, 75), BB(3.0, 65), CB(2.5, 50), FF(0.0, 0);

    private final double katsayi;
    private final int altSinir;

    HarfNotu(double katsayi, int altSinir) {
        this.katsayi = katsayi;
        this.altSinir = altSinir;
    }

    public double katsayi() { return katsayi; }
    public boolean gectiMi() { return this != FF; }

    public static HarfNotu puandan(int puan) {
        if (puan < 0 || puan > 100) throw new IllegalArgumentException("Puan 0 ile 100 arasında olmalı: " + puan);
        for (HarfNotu harf : values()) {
            if (puan >= harf.altSinir) return harf;
        }
        return FF;
    }
}
