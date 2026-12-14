package tr.edu.universite.kayit.uygulama;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tr.edu.universite.kayit.kurallar.DonemKaydi;
import tr.edu.universite.kayit.kurallar.KayitReddiException;
import tr.edu.universite.kayit.model.Ders;
import tr.edu.universite.kayit.model.Donem;
import tr.edu.universite.kayit.model.Kisi;
import tr.edu.universite.kayit.model.Ogrenci;
import tr.edu.universite.kayit.model.OgretimUyesi;
import tr.edu.universite.kayit.model.TranskriptSatiri;
import tr.edu.universite.kayit.notlar.Notlandirilabilir;

// Katalog, öğrenciler, dönem kayıtları ve transkriptler; konsoldan habersizdir
public final class KayitSistemi {
    private final Donem donem;
    private final Map<String, Ders> katalog = new TreeMap<>();
    private final List<OgretimUyesi> ogretimUyeleri = new ArrayList<>();
    private final Map<String, Ogrenci> ogrenciler = new LinkedHashMap<>();
    private final Map<String, DonemKaydi> kayitlar = new HashMap<>();
    private final Map<String, List<TranskriptSatiri>> transkriptler = new HashMap<>();

    public KayitSistemi(Donem donem) { this.donem = Objects.requireNonNull(donem); }

    public void dersTanimla(Ders ders) { katalog.put(ders.getKod(), ders); }
    public void ogretimUyesiEkle(OgretimUyesi uye) { ogretimUyeleri.add(uye); }

    public void ogrenciEkle(Ogrenci ogrenci, int kontenjan, int krediSiniri) {
        String no = ogrenci.getOgrenciNo();
        ogrenciler.put(no, ogrenci);
        kayitlar.put(no, new DonemKaydi(kontenjan, krediSiniri));
        transkriptler.put(no, new ArrayList<>());
    }

    public int kayitOl(String ogrenciNo, String dersKodu) throws KayitReddiException {
        return kayit(ogrenciNo).dersEkle(ders(dersKodu));
    }

    public TranskriptSatiri notGir(String ogrenciNo, String dersKodu, Notlandirilabilir not) {
        Ders ders = ders(dersKodu);
        if (!kayit(ogrenciNo).kayitliMi(ders)) throw new IllegalArgumentException(dersKodu + " dersine kayıt yok");
        List<TranskriptSatiri> liste = transkriptler.get(ogrenciNo);
        if (liste.stream().anyMatch(s -> s.donem() == donem && s.ders().equals(ders)))
            throw new IllegalArgumentException(dersKodu + " notu bu dönem zaten girilmiş");
        TranskriptSatiri satir = new TranskriptSatiri(donem, ders, not.harfNotu());
        liste.add(satir);
        return satir;
    }

    public void transkriptAyarla(String ogrenciNo, List<TranskriptSatiri> satirlar) {
        ogrenci(ogrenciNo);
        transkriptler.put(ogrenciNo, new ArrayList<>(satirlar));
    }

    public Ogrenci ogrenci(String no) {
        Ogrenci ogrenci = ogrenciler.get(no);
        if (ogrenci == null) throw new IllegalArgumentException("Öğrenci bulunamadı: " + no);
        return ogrenci;
    }

    public List<Kisi> kisiler() {
        List<Kisi> liste = new ArrayList<>(ogretimUyeleri);
        liste.addAll(ogrenciler.values());
        return liste;
    }

    public List<String> ogrenciNolari() { return List.copyOf(ogrenciler.keySet()); }
    public List<Ders> katalog() { return List.copyOf(katalog.values()); }
    public Map<String, Ders> katalogHaritasi() { return Map.copyOf(katalog); }
    public List<Ders> kayitliDersler(String no) { return kayit(no).dersler(); }

    public List<TranskriptSatiri> transkript(String no) {
        ogrenci(no);
        return List.copyOf(transkriptler.get(no));
    }

    private DonemKaydi kayit(String no) {
        ogrenci(no);
        return kayitlar.get(no);
    }

    private Ders ders(String kod) {
        Ders ders = katalog.get(kod);
        if (ders == null) throw new IllegalArgumentException("Ders bulunamadı: " + kod);
        return ders;
    }
}
