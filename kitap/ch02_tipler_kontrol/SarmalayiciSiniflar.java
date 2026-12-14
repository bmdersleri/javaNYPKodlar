import java.util.ArrayList;
import java.util.List;

public class SarmalayiciSiniflar {
    public static void main(String[] args) {
        // Otomatik kutulama: ilkel değer Integer nesnesine sarılır
        Integer kucukA = 127;
        Integer kucukB = 127;
        Integer buyukA = 1000;
        Integer buyukB = 1000;
        System.out.println("127 == 127 : " + (kucukA == kucukB));
        System.out.println("1000 == 1000 : " + (buyukA == buyukB));
        System.out.println("1000 equals 1000 : " + buyukA.equals(buyukB));
        // Boş kutuyu açmak çalışma anında hata verir
        Integer girilmemisNot = null;
        try {
            int notDegeri = girilmemisNot;
            System.out.println("Not: " + notDegeri);
        } catch (NullPointerException hata) {
            System.out.println("null değer ilkel tipe açılamadı");
        }
        // Koleksiyon ve metinden sayıya dönüşüm sarmalayıcı sınıfları kullanır
        List<Integer> notListesi = new ArrayList<>();
        notListesi.add(85);
        int ilkNot = notListesi.get(0);
        int krediSayisi = Integer.parseInt("6");
        System.out.println("İlk not: " + ilkNot + ", kredi: " + krediSayisi);
    }
}
