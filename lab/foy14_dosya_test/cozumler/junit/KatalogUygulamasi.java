import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedReader;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

record Ders(String kod, String ad, int kredi, int bosYer) {}

final class KatalogDeposu {
    static final String BASLIK = "kod;ad;kredi;bosYer";

    static String satiraCevir(Ders ders) {
        return ders.kod() + ";" + ders.ad() + ";" + ders.kredi() + ";" + ders.bosYer();
    }

    static Ders satirdanOku(String metin) {
        String[] a = metin.split(";", -1);
        if (a.length != 4 || a[0].isBlank() || a[1].isBlank()) {
            throw new IllegalArgumentException("Dört dolu alan bekleniyor.");
        }
        int kredi;
        int bosYer;
        try {
            kredi = Integer.parseInt(a[2]);
            bosYer = Integer.parseInt(a[3]);
        } catch (NumberFormatException hata) {
            throw new IllegalArgumentException("Kredi ve boş yer tamsayı olmalı.", hata);
        }
        if (kredi < 1 || bosYer < 0) { throw new IllegalArgumentException("Kredi veya boş yer aralık dışında."); }
        return new Ders(a[0], a[1], kredi, bosYer);
    }
    static void kaydet(List<Ders> dersler, Path dosya) throws IOException {
        List<String> metin = new ArrayList<>(List.of(BASLIK));
        for (Ders ders : dersler) { metin.add(satiraCevir(ders)); }
        Files.writeString(dosya, String.join("\n", metin) + "\n", StandardCharsets.UTF_8);
    }

    static List<Ders> yukle(Path dosya) throws IOException {
        List<Ders> dersler = new ArrayList<>();
        try (BufferedReader okuyucu = Files.newBufferedReader(dosya, StandardCharsets.UTF_8)) {
            if (!BASLIK.equals(okuyucu.readLine())) { throw new IOException("Başlık geçersiz."); }
            String metin;
            int no = 1;
            while ((metin = okuyucu.readLine()) != null) {
                no++;
                try { dersler.add(satirdanOku(metin)); }
                catch (IllegalArgumentException hata) {
                    System.out.println("Satır " + no + ": " + hata.getMessage());
                }
            }
        }
        return List.copyOf(dersler);
    }
}

public class KatalogUygulamasi {
    static void reddiDene(String ad, String metin, String beklenen) {
        try {
            KatalogDeposu.satirdanOku(metin);
            System.out.println("KALDI: " + ad);
        } catch (IllegalArgumentException hata) {
            System.out.println((beklenen.equals(hata.getMessage()) ? "GEÇTİ: " : "KALDI: ") + ad);
        }
    }

    public static void main(String[] args) {
        List<Ders> ilk = List.of(new Ders("NYP101", "Yazılım", 4, 0),
                new Ders("NYP103", "Veri Yapıları", 5, 3), new Ders("NYP104", "Tasarım", 4, 2));
        String satir = KatalogDeposu.satiraCevir(ilk.get(1));
        System.out.println(satir);
        System.out.println("Eşit: " + ilk.get(1).equals(KatalogDeposu.satirdanOku(satir)));
        reddiDene("eksik alan", "NYP101;Yazılım;4", "Dört dolu alan bekleniyor.");
        reddiDene("sayı olmayan kredi", "NYP102;Algoritmalar;uc;1", "Kredi ve boş yer tamsayı olmalı.");
        try {
            Path dizin = Files.createTempDirectory("jnyp-");
            Path dosya = dizin.resolve("katalog.csv");
            try {
                KatalogDeposu.kaydet(ilk, dosya);
                Files.writeString(dosya, "NYP102;Algoritmalar;uc;1\n",
                        StandardCharsets.UTF_8, StandardOpenOption.APPEND);
                List<Ders> yuklenen = KatalogDeposu.yukle(dosya);
                System.out.println("Yüklenen: " + yuklenen.size());
                System.out.println("Katalog eşitliği: " + ilk.equals(yuklenen));
                List<String> uygun = yuklenen.stream().filter(d -> d.bosYer() > 0).map(Ders::kod).toList();
                System.out.println("Boş yeri olan: " + String.join(", ", uygun));
            } finally {
                try { Files.deleteIfExists(dosya); }
                finally { Files.deleteIfExists(dizin); }
            }
        } catch (IOException hata) {
            System.out.println("Dosya işlemi: " + hata.getClass().getSimpleName());
        }
    }
}
