public class OzelYakalayici {
    static void oku(String metin) {
        try {
            if (metin.isEmpty()) { throw new IllegalArgumentException("Metin boş"); }
            System.out.println("Kredi: " + Integer.parseInt(metin));
        } catch (NumberFormatException hata) {
            System.out.println("Sayı biçimi: " + hata.getClass().getSimpleName());
        } catch (IllegalArgumentException hata) {
            System.out.println("Argüman: " + hata.getMessage());
        } finally {
            System.out.println("Deneme tamamlandı.");
        }
    }
    public static void main(String[] args) {
        oku("üç");
        oku("");
        oku("4");
    }
}
