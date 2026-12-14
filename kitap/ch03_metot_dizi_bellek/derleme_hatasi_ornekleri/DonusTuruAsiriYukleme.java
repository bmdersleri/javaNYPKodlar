public class DonusTuruAsiriYukleme {
    static int toplamKredi(int[] krediler) {
        int toplam = 0;
        for (int kredi : krediler) {
            toplam += kredi;
        }
        return toplam;
    }

    static double toplamKredi(int[] krediler) {
        return 0.0;
    }

    public static void main(String[] args) {
        System.out.println(toplamKredi(new int[] {4, 6, 3}));
    }
}
