import java.util.Arrays;

public class IkiliAramaYorumu {
    public static void main(String[] args) {
        String[] katalog = {"MAT201", "BLM204", "BLM202", "FIZ201"};
        String[] arama = Arrays.copyOfRange(katalog, 0, 3);
        Arrays.sort(arama);

        int ilk = Arrays.binarySearch(arama, "BLM202");
        int son = Arrays.binarySearch(arama, "ZZZ100");
        int bas = Arrays.binarySearch(arama, "AAA100");
        System.out.println("Arama dizisi: " + Arrays.toString(arama));
        System.out.println("BLM202: " + ilk);
        System.out.println("ZZZ100: " + son + ", ekleme noktası " + (-son - 1));
        System.out.println("AAA100: " + bas + ", ekleme noktası " + (-bas - 1));
        System.out.println("Katalog: " + Arrays.toString(katalog));
    }
}
