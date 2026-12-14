package tr.edu.universite.kayit.notlar;

import tr.edu.universite.kayit.model.HarfNotu;

public interface Notlandirilabilir {
    int AZAMI_PUAN = 100;

    int puanHesapla();

    default HarfNotu harfNotu() { return HarfNotu.puandan(puanHesapla()); }
}
