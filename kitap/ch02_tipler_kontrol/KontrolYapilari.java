public class KontrolYapilari {
    public static void main(String[] args) {
        // Dönem ders listesi: paralel ilkel tip dizileri
        String[] dersKodlari = {"BM201", "BM203", "MAT101", "FIZ102", "BM205"};
        int[] dersKredileri = {6, 5, 4, 4, 6};
        int[] basariPuanlari = {72, 88, 45, 91, 64};
        int krediSiniri = 18;
        int toplamKredi = 0;
        double agirlikliPuan = 0.0;

        // Klasik for: continue bu turu atlar, break döngüyü bitirir
        for (int sira = 0; sira < dersKodlari.length; sira++) {
            if (dersKodlari[sira].equals("BM203")) {
                System.out.println(dersKodlari[sira] + " daha önce alınmış, atlandı");
                continue;
            }
            if (toplamKredi + dersKredileri[sira] > krediSiniri) {
                System.out.println(dersKodlari[sira] + " kredi sınırını aşar, kayıt durdu");
                break;
            }
            // switch ifadeleri: puandan harf notu, harf notundan katsayı
            String harfNotu = switch (basariPuanlari[sira] / 10) {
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
            toplamKredi += dersKredileri[sira];
            agirlikliPuan += katsayi * dersKredileri[sira];
            System.out.println(dersKodlari[sira] + " eklendi (" + harfNotu + "), toplam: " + toplamKredi);
        }

        // for-each: sıra numarası gerekmiyorsa
        int bolumDersSayisi = 0;
        for (String dersKodu : dersKodlari) {
            if (dersKodu.startsWith("BM")) {
                bolumDersSayisi++;
            }
        }
        System.out.println("BM dersi sayısı: " + bolumDersSayisi);

        // while: tekrar sayısı önceden bilinmiyorsa
        int tamamlananKredi = 0;
        int donemSayisi = 0;
        while (tamamlananKredi < 120) {
            tamamlananKredi += 30;
            donemSayisi++;
        }
        System.out.println("120 kredi için gereken dönem: " + donemSayisi);

        // do-while: gövde en az bir kez çalışır (klavye girişini dizi taklit eder)
        int[] girilenNotlar = {150, -5, 72};
        int okunanSayisi = 0;
        int gecerliNot;
        do {
            gecerliNot = girilenNotlar[okunanSayisi];
            okunanSayisi++;
        } while ((gecerliNot < 0 || gecerliNot > 100) && okunanSayisi < girilenNotlar.length);
        System.out.println("Geçerli not: " + gecerliNot + " (" + okunanSayisi + " okuma)");

        // Daraltma ve üçlü operatör: GANO iki basamağa yuvarlanır
        double gano = Math.round(agirlikliPuan / toplamKredi * 100) / 100.0;
        String durum = gano >= 2.0 ? "Başarılı" : "Koşullu";
        System.out.println("GANO: " + gano + " (" + durum + ")");
    }
}
