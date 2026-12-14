package tr.edu.universite.kayit.kurallar;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import tr.edu.universite.kayit.model.Ders;

public final class DonemKaydi {
    private final List<Ders> dersler = new ArrayList<>();
    private final Set<String> kodlar = new HashSet<>();
    private final int kontenjan, krediSiniri;
    private int toplamKredi;

    public DonemKaydi(int kontenjan, int krediSiniri) {
        if (kontenjan < 1 || krediSiniri < 1) throw new IllegalArgumentException("Sınırlar pozitif olmalı");
        this.kontenjan = kontenjan;
        this.krediSiniri = krediSiniri;
    }

    // Denetim sırası sözleşmenin parçasıdır: kontenjan, yinelenme, kredi
    public int dersEkle(Ders ders) throws KayitReddiException {
        String kod = ders.getKod();
        int istenen = ders.krediHesapla();
        if (dersler.size() >= kontenjan) throw new KontenjanDoluException(kod, kontenjan);
        if (kodlar.contains(kod)) throw new YinelenenDersException(kod);
        if (istenen > krediSiniri - toplamKredi)
            throw new KrediSiniriAsildiException(kod, istenen, krediSiniri - toplamKredi);
        dersler.add(ders);
        kodlar.add(kod);
        toplamKredi += istenen;
        return toplamKredi;
    }

    public boolean kayitliMi(Ders ders) { return kodlar.contains(ders.getKod()); }
    public int toplamKredi() { return toplamKredi; }
    public List<Ders> dersler() { return List.copyOf(dersler); }
}
