import java.util.Arrays;

public class DerinKopya {
    static int[][] derinKopya(int[][] kayitlar) {
        int[][] kopya = new int[kayitlar.length][];
        for (int i = 0; i < kayitlar.length; i++) {
            kopya[i] = Arrays.copyOf(kayitlar[i], kayitlar[i].length);
        }
        return kopya;
    }

    public static void main(String[] args) {
        int[][] asil = {{4, 6}, {}, {3}};
        int[][] sigKopya = Arrays.copyOf(asil, asil.length);
        int[][] kopya = derinKopya(asil);
        System.out.println("Başlangıçta derin eşit: " + Arrays.deepEquals(asil, kopya));
        System.out.println("İlk satır paylaşılıyor mu (sığ): " + (sigKopya[0] == asil[0]));
        System.out.println("İlk satır paylaşılıyor mu (derin): " + (kopya[0] == asil[0]));
        kopya[0][0] = 5;
        System.out.println("Değişiklikten sonra derin eşit: " + Arrays.deepEquals(asil, kopya));
        System.out.println("Asıl: " + Arrays.deepToString(asil));
        System.out.println("Kopya: " + Arrays.deepToString(kopya));
    }
}
