import java.util.ArrayList;
import java.util.List;

public class BolumUygulamasi {
    public static void main(String[] args) {
        // Girdi verisi: ilkel dizileri ve var ile çıkarım
        var ogrenciAdi = "Elif Çifci";
        String[] dersKodlari = {"BM201", "BM203", "MAT101", "FIZ102"};
        int[] krediler = {6, 5, 4, 4};
        int[] basariPuanlari = {72, 88, 45, 91};

        int toplamKredi = 0;
        double agirlikliPuan = 0.0;
        Integer enYuksekNot = null;
        List<String> kalanDersler = new ArrayList<>();
        var notCizelgesi = new StringBuilder();

        // for döngüsü: her ders için harf notu ve katsayı üretilir
        for (int sira = 0; sira < dersKodlari.length; sira++) {
            int puan = basariPuanlari[sira];

            // switch ifadesi: 60 altı FF kabul edilir
            String harfNotu = switch (puan / 10) {
                case 10, 9 -> "AA";
                case 8 -> "BA";
                case 7 -> "BB";
                case 6 -> "CB";
                default -> "FF";
            };
            double katsayi = switch (harfNotu) {
                case "AA" -> 4.0;
                case "BA" -> 3.5;
                case "BB" -> 3.0;
                case "CB" -> 2.5;
                default -> 0.0;
            };

            // Math.addExact toplamda sessiz taşmayı önler
            toplamKredi = Math.addExact(toplamKredi, krediler[sira]);
            agirlikliPuan += katsayi * krediler[sira];

            // Kısa devre: null olan sarmalayıcı açılmadan önce denetlenir
            if (enYuksekNot == null || puan > enYuksekNot) {
                enYuksekNot = puan;
            }
            if (katsayi == 0.0) {
                kalanDersler.add(dersKodlari[sira]);
            }
            notCizelgesi.append(dersKodlari[sira]).append('=').append(harfNotu);
            if (sira < dersKodlari.length - 1) {
                notCizelgesi.append(", ");
            }
        }

        // Genişletme (int -> double) ve daraltma ((int) dönüşümü)
        double gano = agirlikliPuan / toplamKredi;
        double yuvarlanmisGano = Math.round(gano * 100) / 100.0;
        int kalanOran = (int) (100.0 * kalanDersler.size() / dersKodlari.length);
        String durum = yuvarlanmisGano >= 2.0 ? "Başarılı" : "Koşullu";
        String kalanMetni = kalanDersler.isEmpty() ? "yok" : String.join(", ", kalanDersler);

        // Metin bloğu: çok satırlı rapor şablonu
        String rapor = """
                Öğrenci   : %s
                Dersler   : %s
                Kalan     : %s (%%%d)
                En yüksek : %d
                GANO      : %s (%s)
                """.formatted(ogrenciAdi, notCizelgesi, kalanMetni, kalanOran,
                enYuksekNot, yuvarlanmisGano, durum);
        System.out.print(rapor);
    }
}
