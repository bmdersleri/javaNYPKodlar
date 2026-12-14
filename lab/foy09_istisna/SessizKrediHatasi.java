public class SessizKrediHatasi {
    static int krediOku(String metin) {
        try {
            return Integer.parseInt(metin);
        } catch (Exception hata) {
        }
        return 0;
    }

    public static void main(String[] args) {
        int toplam = 0;
        int islenen = 0;
        for (String metin : new String[] {"4", "üç", "2"}) {
            toplam += krediOku(metin);
            islenen++;
        }
        System.out.println("Kabul edilen satır: " + islenen);
        System.out.println("Kredi toplamı: " + toplam);
    }
}
