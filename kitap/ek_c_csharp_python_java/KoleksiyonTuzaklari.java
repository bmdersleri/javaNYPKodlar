import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KoleksiyonTuzaklari {
    public static void main(String[] args) {
        int[] krediler = {4, 3, 5};
        // Dizi doğrudan yazdırılırsa içerik değil tür ve kimlik bilgisi görünür
        System.out.println("Dizi: " + Arrays.toString(krediler) + ", length: " + krediler.length);

        List<Integer> sayilar = new ArrayList<>(List.of(10, 20, 3));
        sayilar.remove(1);                  // indeks 1'deki 20 silinir
        sayilar.remove(Integer.valueOf(3)); // değeri 3 olan öğe silinir
        System.out.println("Liste: " + sayilar + ", size(): " + sayilar.size()
                + ", getLast(): " + sayilar.getLast());

        Map<String, Integer> kontenjan = new HashMap<>();
        kontenjan.put("BLM101", 40);
        // Eksik anahtar istisna değil null verir
        System.out.println("get: " + kontenjan.get("MAT999")
                + ", getOrDefault: " + kontenjan.getOrDefault("MAT999", 0));

        List<String> sabit = List.of("BLM101", "MAT201");
        try {
            sabit.add("FIZ101");
        } catch (UnsupportedOperationException hata) {
            System.out.println("List.of değiştirilemez: UnsupportedOperationException");
        }
    }
}
