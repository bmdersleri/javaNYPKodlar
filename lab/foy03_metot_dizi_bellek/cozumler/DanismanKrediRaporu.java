import java.util.Arrays;
import java.util.Scanner;

public class DanismanKrediRaporu {
    static int katalogIndisi(String[] dersKodlari, String arananKod) {
        for (int i = 0; i < dersKodlari.length; i++) {
            if (arananKod.equals(dersKodlari[i])) {
                return i;
            }
        }
        return -1;
    }

    static int toplamKredi(int[] krediler) {
        int toplam = 0;
        for (int kredi : krediler) {
            toplam += kredi;
        }
        return toplam;
    }

    static int toplamKredi(int[][] ogrenciKredileri) {
        int toplam = 0;
        for (int[] krediler : ogrenciKredileri) {
            if (krediler != null) {
                toplam += toplamKredi(krediler);
            }
        }
        return toplam;
    }

    static void kataloguSorgula(String veri, String[] dersKodlari,
                                int[] katalogKredileri, String[] siraliKodlar) {
        try (Scanner girdi = new Scanner(veri)) {
            while (girdi.hasNextLine()) {
                String arananKod = girdi.nextLine().strip();
                int siraliIndis = Arrays.binarySearch(siraliKodlar, arananKod);
                if (siraliIndis < 0) {
                    System.out.println(arananKod + " katalogda yok (sonuç: " + siraliIndis + ").");
                    continue;
                }

                int indis = katalogIndisi(dersKodlari, arananKod);
                System.out.printf("%s: %d kredi (katalog indisi %d, sıralı indis %d)%n",
                        arananKod, katalogKredileri[indis], indis, siraliIndis);
            }
        }
    }

    public static void main(String[] args) {
        String[] dersKodlari = {"MAT201", "BLM204", "BLM202"};
        int[] katalogKredileri = {3, 4, 6};
        int[][] ogrenciKredileri = {{4, 6}, {}, {3}, null};

        String[] siraliKodlar = Arrays.copyOf(dersKodlari, dersKodlari.length);
        Arrays.sort(siraliKodlar);
        System.out.println("Katalog sırası: " + Arrays.toString(dersKodlari));
        System.out.println("Arama sırası: " + Arrays.toString(siraliKodlar));
        kataloguSorgula(" BLM202 \nBLM203\n", dersKodlari, katalogKredileri, siraliKodlar);

        for (int i = 0; i < ogrenciKredileri.length; i++) {
            int[] krediler = ogrenciKredileri[i];
            String ozet = krediler == null ? "henüz yüklenmedi" : toplamKredi(krediler) + " kredi";
            System.out.println("Öğrenci " + (i + 1) + ": " + ozet);
        }
        System.out.println("Yüklenmiş kayıtların toplamı: " + toplamKredi(ogrenciKredileri));

        int[] asil = ogrenciKredileri[0];
        int[] onizleme = Arrays.copyOf(asil, asil.length);
        int[] takmaAd = onizleme;
        System.out.println("Başlangıçta içerikler eşit: " + Arrays.equals(asil, onizleme));
        takmaAd[0] = 5;
        System.out.println("Takma ad ve önizleme aynı dizi: " + (takmaAd == onizleme));
        System.out.println("Önizleme: " + Arrays.toString(onizleme));
        System.out.println("Asıl kayıt: " + Arrays.toString(asil));
    }
}
