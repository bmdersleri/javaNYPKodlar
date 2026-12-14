import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
enum Donem { GUZ, BAHAR }
enum HarfNotu {
    AA(4.0), BA(3.5), BB(3.0), CB(2.5), FF(0.0);
    private final double katsayi;
    HarfNotu(double katsayi) { this.katsayi = katsayi; }
    double katsayi() { return katsayi; }
}
record Ders(String kod, String ad, int kredi) {}
record TranskriptSatiri(Donem donem, Ders ders, HarfNotu harf) {}
record Yukleme(List<TranskriptSatiri> satirlar, List<String> hatalar) {}
final class GecersizNotSatiriException extends Exception {
    GecersizNotSatiriException(int no, String neden, Throwable kaynak) { super("Satır " + no + ": " + neden, kaynak); }
}
final class TranskriptDeposu {
    static String satiraCevir(TranskriptSatiri s) {
        Ders d = s.ders();
        return s.donem() + ";" + d.kod() + ";" + d.ad() + ";" + d.kredi() + ";" + s.harf();
    }
    static TranskriptSatiri satirdanOku(String metin, int no) throws GecersizNotSatiriException {
        String[] a = metin.split(";", -1);
        if (a.length != 5 || a[1].isBlank() || a[2].isBlank()) {
            throw new GecersizNotSatiriException(no, "beş dolu alan bekleniyor", null);
        }
        try {
            int kredi = Integer.parseInt(a[3]);
            if (kredi < 1) { throw new IllegalArgumentException(); }
            return new TranskriptSatiri(Donem.valueOf(a[0]), new Ders(a[1], a[2], kredi), HarfNotu.valueOf(a[4]));
        } catch (IllegalArgumentException hata) {
            String neden = hata instanceof NumberFormatException ? "kredi tamsayı olmalı" : "dönem, kredi veya harf notu geçersiz";
            throw new GecersizNotSatiriException(no, neden, hata);
        }
    }
    static final String BASLIK = "donem;kod;ad;kredi;harf";
    static void kaydet(List<TranskriptSatiri> satirlar, Path dosya) throws IOException {
        List<String> metin = new ArrayList<>(List.of(BASLIK));
        for (TranskriptSatiri satir : satirlar) { metin.add(satiraCevir(satir)); }
        Files.writeString(dosya, String.join("\n", metin) + "\n", StandardCharsets.UTF_8);
    }
    static Yukleme yukle(Path dosya) throws IOException {
        List<TranskriptSatiri> satirlar = new ArrayList<>();
        List<String> hatalar = new ArrayList<>();
        try (BufferedReader okuyucu = Files.newBufferedReader(dosya, StandardCharsets.UTF_8)) {
            if (!BASLIK.equals(okuyucu.readLine())) { throw new IOException("Başlık geçersiz."); }
            int no = 1;
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                no++;
                try { satirlar.add(satirdanOku(satir, no)); }
                catch (GecersizNotSatiriException hata) { hatalar.add(hata.getMessage()); }
            }
        }
        return new Yukleme(List.copyOf(satirlar), List.copyOf(hatalar));
    }
}
interface NotHesaplama { double ortalama(List<TranskriptSatiri> satirlar); }
final class KrediAgirlikli implements NotHesaplama {
    public double ortalama(List<TranskriptSatiri> satirlar) {
        int kredi = satirlar.stream().mapToInt(s -> s.ders().kredi()).sum();
        return kredi == 0 ? 0.0 : satirlar.stream()
                .mapToDouble(s -> s.ders().kredi() * s.harf().katsayi()).sum() / kredi;
    }
}
final class Denetim {
    private int dogru, toplam;
    void esitMi(String ad, Object beklenen, Object gercek) {
        toplam++;
        boolean gecti = java.util.Objects.equals(beklenen, gercek);
        if (gecti) { dogru++; }
        String ayrinti = gecti ? "" : " (beklenen=" + beklenen + ", gerçek=" + gercek + ")";
        System.out.println((gecti ? "GEÇTİ: " : "KALDI: ") + ad + ayrinti);
    }
    void sonuc() { System.out.println("Sonuç: " + dogru + "/" + toplam); }
}
public class TranskriptKalicilik {
    public static void main(String[] args) {
        List<TranskriptSatiri> ilk = List.of(
                new TranskriptSatiri(Donem.GUZ, new Ders("NYP101", "Yazılım", 4), HarfNotu.AA),
                new TranskriptSatiri(Donem.GUZ, new Ders("NYP103", "Veri Yapıları", 5), HarfNotu.BA),
                new TranskriptSatiri(Donem.BAHAR, new Ders("NYP104", "Tasarım", 4), HarfNotu.BB),
                new TranskriptSatiri(Donem.BAHAR, new Ders("NYP105", "Ağlar", 2), HarfNotu.FF));
        try {
            Path dizin = Files.createTempDirectory("jnyp-");
            Path dosya = dizin.resolve("transkript.csv");
            try {
                TranskriptDeposu.kaydet(ilk, dosya);
                Files.writeString(dosya, "BAHAR;NYP102;Algoritmalar;uc;CB\n", StandardCharsets.UTF_8, StandardOpenOption.APPEND);
                Yukleme sonuc = TranskriptDeposu.yukle(dosya);
                sonuc.hatalar().forEach(System.out::println);
                String ortalama = String.format(Locale.forLanguageTag("tr-TR"), "%.2f", new KrediAgirlikli().ortalama(sonuc.satirlar()));
                System.out.println("Yüklenen kayıt: " + sonuc.satirlar().size());
                System.out.println("Ağırlıklı ortalama: " + ortalama);
                Denetim d = new Denetim();
                d.esitMi("satır sayısı", ilk.size(), sonuc.satirlar().size());
                d.esitMi("gidiş-dönüş eşitliği", true, ilk.equals(sonuc.satirlar()));
                d.esitMi("bozuk satır sayısı", 1, sonuc.hatalar().size());
                d.esitMi("ortalama", "3,03", ortalama);
                d.sonuc();
            } finally {
                try { Files.deleteIfExists(dosya); } finally { Files.deleteIfExists(dizin); }
            }
            System.out.println("Geçici dosyalar silindi: " + !Files.exists(dizin));
        } catch (IOException hata) {
            System.out.println("Dosya işlemi: " + hata.getClass().getSimpleName());
        }
    }
}
