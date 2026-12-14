package tr.edu.universite.kayit.uygulama;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import tr.edu.universite.kayit.depo.TranskriptDeposu;
import tr.edu.universite.kayit.kurallar.KayitReddiException;
import tr.edu.universite.kayit.model.Ders;
import tr.edu.universite.kayit.model.DersFabrikasi;
import tr.edu.universite.kayit.model.Kisi;
import tr.edu.universite.kayit.model.TranskriptSatiri;
import tr.edu.universite.kayit.notlar.DersNotu;
import tr.edu.universite.kayit.notlar.KrediAgirlikli;
import tr.edu.universite.kayit.notlar.NotHesaplama;

// Girdi ve çıktı dışarıdan verilir: klavye, senaryo dosyası veya testteki metin
public final class KayitMenusu {
    private static final Locale TR = Locale.forLanguageTag("tr-TR");
    private final KayitSistemi sistem;
    private final TranskriptDeposu depo;
    private final BufferedReader girdi;
    private final PrintStream cikti;
    private final boolean yankila;
    private final Map<String, NotHesaplama> yontemler = Map.of(
            "K", new KrediAgirlikli(),
            "B", satirlar -> satirlar.stream().mapToDouble(s -> s.harf().katsayi()).average().orElse(0.0));
    private boolean girdiBitti;

    public KayitMenusu(KayitSistemi sistem, TranskriptDeposu depo, BufferedReader girdi,
            PrintStream cikti, boolean yankila) {
        this.sistem = sistem;
        this.depo = depo;
        this.girdi = girdi;
        this.cikti = cikti;
        this.yankila = yankila;
    }

    public void calistir() throws IOException {
        cikti.println("=== Üniversite Ders Kayıt Sistemi ===");
        cikti.println("1 Katalog ve kişiler | 2 Derse kayıt | 3 Not girişi");
        cikti.println("4 Dönem özeti | 5 Transkript | 6 Kaydet | 0 Çıkış");
        while (true) {
            String secim = sor("Seçim");
            if (girdiBitti || secim.equals("0")) {
                cikti.println("Güle güle.");
                return;
            }
            try {
                switch (secim) {
                    case "1" -> katalogYaz();
                    case "2" -> kayitOl();
                    case "3" -> notGir();
                    case "4" -> donemOzeti();
                    case "5" -> transkriptYaz();
                    case "6" -> kaydet();
                    default -> cikti.println("Geçersiz seçim: " + secim);
                }
            } catch (KayitReddiException hata) {
                cikti.println("Ret: " + hata.getDersKodu() + " | " + hata.getMessage());
            } catch (IllegalArgumentException hata) {
                cikti.println("Hata: " + hata.getMessage());
            }
        }
    }

    private void katalogYaz() {
        for (Kisi kisi : sistem.kisiler()) cikti.println(kisi.tanitim());
        for (Ders d : sistem.katalog()) {
            cikti.println(d + " | " + DersFabrikasi.turEtiketi(d) + " | " + d.krediHesapla()
                    + " kredi | " + d.hocaMetni());
        }
    }

    private void kayitOl() throws IOException, KayitReddiException {
        String no = sor("Öğrenci no");
        String kod = sor("Ders kodu");
        int toplam = sistem.kayitOl(no, kod);
        cikti.println("Kabul: " + kod + " | toplam kredi: " + toplam);
    }

    private void notGir() throws IOException {
        String no = sor("Öğrenci no");
        String kod = sor("Ders kodu");
        DersNotu not = new DersNotu(sayiSor("Vize"), sayiSor("Final"));
        TranskriptSatiri satir = sistem.notGir(no, kod, not);
        cikti.println(kod + ": " + not.puanHesapla() + " puan, harf notu " + satir.harf());
    }

    private void donemOzeti() throws IOException {
        String no = sor("Öğrenci no");
        cikti.println(sistem.ogrenci(no).tanitim());
        List<Ders> dersler = sistem.kayitliDersler(no).stream()
                .sorted(Comparator.comparingInt(Ders::krediHesapla).reversed().thenComparing(Ders::getAd))
                .toList();
        dersler.forEach(d -> cikti.println(d + " | " + d.krediHesapla() + " kredi | " + d.ucretHesapla() + " TL"));
        cikti.println("Toplam: " + dersler.stream().mapToInt(Ders::krediHesapla).sum() + " kredi, "
                + dersler.stream().mapToInt(Ders::ucretHesapla).sum() + " TL");
    }

    private void transkriptYaz() throws IOException {
        List<TranskriptSatiri> satirlar = sistem.transkript(sor("Öğrenci no"));
        NotHesaplama yontem = yontemler.get(sor("Yöntem (K: kredi ağırlıklı, B: basit)"));
        if (yontem == null) throw new IllegalArgumentException("Bilinmeyen yöntem");
        for (TranskriptSatiri s : satirlar) {
            cikti.println(s.donem().etiket() + " | " + s.ders() + " | " + s.harf());
        }
        int gecilen = satirlar.stream().filter(s -> s.harf().gectiMi()).mapToInt(s -> s.ders().krediHesapla()).sum();
        cikti.println(String.format(TR, "Ortalama: %.2f | geçilen kredi: %d", yontem.ortalama(satirlar), gecilen));
    }

    private void kaydet() {
        try {
            for (String no : sistem.ogrenciNolari()) depo.kaydet(no, sistem.transkript(no));
            cikti.println(sistem.ogrenciNolari().size() + " transkript dosyası kaydedildi.");
        } catch (IOException hata) {
            cikti.println("Dosya işlemi başarısız: " + hata.getClass().getSimpleName());
        }
    }

    private int sayiSor(String istem) throws IOException {
        String metin = sor(istem);
        try {
            return Integer.parseInt(metin);
        } catch (NumberFormatException hata) {
            throw new IllegalArgumentException("Sayı bekleniyor: " + metin);
        }
    }

    // Girdi bittiğinde boş metin döner; yankı, yönlendirilmiş girdide okunanı görünür kılar
    private String sor(String istem) throws IOException {
        cikti.print(istem + "> ");
        String satir = girdi.readLine();
        if (satir == null) {
            girdiBitti = true;
            satir = "";
        }
        satir = satir.strip();
        if (yankila) cikti.println(satir);
        return satir;
    }
}
