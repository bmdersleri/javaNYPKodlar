import java.util.Arrays;
import java.util.Scanner;

public class BolumUygulamasi {
    static int toplamKredi(int[] krediler) {
        int toplam = 0;
        for (int kredi : krediler) {
            toplam += kredi;
        }
        return toplam;
    }

    static int toplamKredi(int[][] ogrenciKredileri) {
        int toplam = 0;
        for (int[] satir : ogrenciKredileri) {
            toplam += toplamKredi(satir);
        }
        return toplam;
    }

    static void krediDuzelt(int[] krediler, int indis, int yeniKredi) {
        krediler[indis] = yeniKredi;
    }

    static Integer sayiOku(Scanner girdi, String istem, int enAz, int enCok) {
        while (true) {
            System.out.println(istem + " (" + enAz + "-" + enCok + ")");
            if (!girdi.hasNextLine()) {
                return null;
            }

            String satir = girdi.nextLine().strip();
            try {
                int deger = Integer.parseInt(satir);
                if (deger >= enAz && deger <= enCok) {
                    return deger;
                }
                System.out.println("Sayı izin verilen aralıkta değil.");
            } catch (NumberFormatException hata) {
                System.out.println("Bir tamsayı girin.");
            }
        }
    }

    public static void main(String[] args) {
        String[] dersKodlari = {"BLM204", "BLM202", "MAT201"};
        int[][] ogrenciKredileri = {{4, 6, 3}, {5, 3}, {}};
        int[] krediler = ogrenciKredileri[0];
        int[] oncekiKrediler = Arrays.copyOf(krediler, krediler.length);

        try (Scanner girdi = new Scanner("\n0\n2\n5\n")) {
            for (int i = 0; i < dersKodlari.length; i++) {
                System.out.printf("%d. %s (%d kredi)%n",
                        i + 1, dersKodlari[i], krediler[i]);
            }

            Integer secim = sayiOku(girdi, "Ders sırası", 1, dersKodlari.length);
            if (secim == null) {
                System.out.println("Girdi sona erdi. Kayıt değişmedi.");
                return;
            }

            Integer yeniKredi = sayiOku(girdi, "Yeni kredi", 1, 10);
            if (yeniKredi == null) {
                System.out.println("Girdi sona erdi. Kayıt değişmedi.");
                return;
            }

            int indis = secim - 1;
            krediDuzelt(krediler, indis, yeniKredi);

            System.out.println("Ders: " + dersKodlari[indis]);
            System.out.println("Önceki: " + Arrays.toString(oncekiKrediler));
            System.out.println("Güncel: " + Arrays.toString(ogrenciKredileri[0]));
            System.out.println("Öğrenci toplam: " + toplamKredi(krediler));
            System.out.println("Tüm öğrenciler: " + toplamKredi(ogrenciKredileri));
        }
    }
}
