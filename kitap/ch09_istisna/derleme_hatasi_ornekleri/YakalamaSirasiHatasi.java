public class YakalamaSirasiHatasi {
    public static void main(String[] args) {
        try {
            Integer.parseInt("üç");
        } catch (IllegalArgumentException hata) {
            System.out.println("Geçersiz argüman");
        } catch (NumberFormatException hata) {
            System.out.println("Geçersiz sayı");
        }
    }
}
