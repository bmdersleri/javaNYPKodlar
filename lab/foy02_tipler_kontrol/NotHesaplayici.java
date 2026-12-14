public class NotHesaplayici {
    public static void main(String[] args) {
        // Üç sınav notundan ortalama ve geçme durumu hesaplanır
        // Kural: ortalama tam sayıya yuvarlanır, 60 ve üzeri geçer
        int[] sinavNotlari = {60, 59, 60};
        int toplamNot = 0;
        for (int sira = 0; sira < sinavNotlari.length; sira++) {
            toplamNot += sinavNotlari[sira];
        }
        double ortalama = toplamNot / sinavNotlari.length;
        int tamOrtalama = (int) ortalama;
        var dersKredisi = 6;
        String durum;
        if (tamOrtalama > 60) {
            durum = "Geçti";
        } else {
            durum = "Kaldı";
        }
        System.out.println("Toplam: " + toplamNot + ", ortalama: " + ortalama + ", tam: " + tamOrtalama);
        System.out.println(durum + " (" + dersKredisi + " kredi)");
    }
}
