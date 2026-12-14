public class KrediYigiti {
    static int toplamKredi(int[] krediler) {
        int toplam = 0;
        for (int kredi : krediler) {
            toplam += kredi;
        }
        System.out.println("Satır toplamı dönüyor: " + toplam);
        return toplam;
    }

    static int toplamKredi(int[][] kayitlar) {
        int toplam = 0;
        System.out.println("Rapor çerçevesi açıldı.");
        for (int i = 0; i < kayitlar.length; i++) {
            System.out.println("İşlenen öğrenci sırası: " + (i + 1));
            toplam += toplamKredi(kayitlar[i]);
            System.out.println("Biriken kredi: " + toplam);
        }
        return toplam;
    }

    public static void main(String[] args) {
        int[][] kayitlar = {{4, 6}, {}, {3}};
        System.out.println("Genel toplam: " + toplamKredi(kayitlar));
    }
}
