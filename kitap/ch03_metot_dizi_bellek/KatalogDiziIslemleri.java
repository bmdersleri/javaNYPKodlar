import java.util.Arrays;

public class KatalogDiziIslemleri {
    public static void main(String[] args) {
        String[] katalog = {"MAT201", "BLM204", "BLM202", "FIZ201"};
        String[] secili = Arrays.copyOfRange(katalog, 0, 3);
        int[] planKredileri = new int[secili.length];
        Arrays.fill(planKredileri, 4);

        System.out.println("Seçilen katalog aralığı: " + Arrays.toString(secili));
        Arrays.sort(secili);
        System.out.println("Sıralı arama dizisi: " + Arrays.toString(secili));
        System.out.println("Katalog sırası: " + Arrays.toString(katalog));
        System.out.println("Başlangıç kredileri: " + Arrays.toString(planKredileri));

        int bulunan = Arrays.binarySearch(secili, "BLM204");
        int bulunamayan = Arrays.binarySearch(secili, "BLM203");
        System.out.println("BLM204 için indis: " + bulunan);
        System.out.println("BLM203 için sonuç: " + bulunamayan);
        System.out.println("BLM203 için ekleme noktası: " + (-bulunamayan - 1));
    }
}
