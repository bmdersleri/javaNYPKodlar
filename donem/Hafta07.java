public class Hafta07 {
    static Hafta04.Ders[] dersler() {
        return new Hafta04.Ders[]{new Hafta06.Zorunlu(), new Hafta06.Secmeli()};
    }

    static void main() {
        int toplam = 0;
        for (Hafta04.Ders d : dersler()) toplam += d.katkı();
        System.out.println("Katkı = " + toplam);
    }
}
