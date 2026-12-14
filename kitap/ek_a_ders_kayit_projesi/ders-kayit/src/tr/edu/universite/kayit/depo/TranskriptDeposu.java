package tr.edu.universite.kayit.depo;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tr.edu.universite.kayit.model.Ders;
import tr.edu.universite.kayit.model.Donem;
import tr.edu.universite.kayit.model.HarfNotu;
import tr.edu.universite.kayit.model.TranskriptSatiri;

// Her öğrencinin transkripti, numarasıyla adlandırılan bir UTF-8 metin dosyasında saklanır
public final class TranskriptDeposu {
    public record Yukleme(List<TranskriptSatiri> satirlar, List<String> hatalar) { }

    static final String BASLIK = "donem;kod;harf";
    private final Path dizin;
    private final Map<String, Ders> katalog;

    public TranskriptDeposu(Path dizin, Map<String, Ders> katalog) {
        this.dizin = dizin;
        this.katalog = Map.copyOf(katalog);
    }

    public static String satiraCevir(TranskriptSatiri s) {
        return s.donem() + ";" + s.ders().getKod() + ";" + s.harf();
    }

    public TranskriptSatiri satirdanOku(String metin, int no) throws GecersizNotSatiriException {
        String[] a = metin.split(";", -1);
        if (a.length != 3) throw new GecersizNotSatiriException(no, "üç alan bekleniyor", null);
        Ders ders = katalog.get(a[1]);
        if (ders == null) throw new GecersizNotSatiriException(no, "katalogda olmayan ders " + a[1], null);
        try {
            return new TranskriptSatiri(Donem.valueOf(a[0]), ders, HarfNotu.valueOf(a[2]));
        } catch (IllegalArgumentException hata) {
            throw new GecersizNotSatiriException(no, "dönem veya harf notu geçersiz", hata);
        }
    }

    public void kaydet(String ogrenciNo, List<TranskriptSatiri> satirlar) throws IOException {
        Files.createDirectories(dizin);
        List<String> metin = new ArrayList<>(List.of(BASLIK));
        for (TranskriptSatiri satir : satirlar) metin.add(satiraCevir(satir));
        Files.writeString(dosya(ogrenciNo), String.join("\n", metin) + "\n", StandardCharsets.UTF_8);
    }

    // Dosya yoksa boş sonuç döner; bozuk satır atlanır ve hatalar listesine yazılır
    public Yukleme yukle(String ogrenciNo) throws IOException {
        Path dosya = dosya(ogrenciNo);
        if (!Files.exists(dosya)) return new Yukleme(List.of(), List.of());
        List<TranskriptSatiri> satirlar = new ArrayList<>();
        List<String> hatalar = new ArrayList<>();
        try (BufferedReader okuyucu = Files.newBufferedReader(dosya, StandardCharsets.UTF_8)) {
            if (!BASLIK.equals(okuyucu.readLine())) throw new IOException("Başlık geçersiz: " + dosya.getFileName());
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

    private Path dosya(String ogrenciNo) { return dizin.resolve(ogrenciNo + ".csv"); }
}
