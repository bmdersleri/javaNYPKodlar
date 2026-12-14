import java.util.Arrays;

public class DanismanKrediRaporu {
    static int katalogIndisi(String[] dersKodlari, String arananKod) {
        for (int i = 0; i < dersKodlari.length; i++) {
            if (arananKod.equals(dersKodlari[i])) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] dersKodlari = {"MAT201", "BLM204", "BLM202"};
        int[] katalogKredileri = {3, 4, 6};

        String[] siraliKodlar = Arrays.copyOf(dersKodlari, dersKodlari.length);
        Arrays.sort(siraliKodlar);
        System.out.println("Katalog sırası: " + Arrays.toString(dersKodlari));
        System.out.println("Arama sırası: " + Arrays.toString(siraliKodlar));

        int indis = katalogIndisi(dersKodlari, "BLM202");
        System.out.println("BLM202 katalog indisi: " + indis + ", kredi " + katalogKredileri[indis]);
    }
}
