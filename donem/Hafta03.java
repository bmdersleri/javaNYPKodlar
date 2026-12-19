public class Hafta03 {
    static int toplam(int[] krediler) {
        int sonuc = 0;
        for (int k : krediler) sonuc += k;
        return sonuc;
    }

    static void main() {
        int[] krediler = {Hafta02.kredi("4"), Hafta02.kredi("3")};
        System.out.println("Toplam = " + toplam(krediler));
    }
}
