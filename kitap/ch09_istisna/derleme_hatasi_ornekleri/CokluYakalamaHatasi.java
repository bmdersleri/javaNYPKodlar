public class CokluYakalamaHatasi {
    public static void main(String[] args) {
        try {
            Integer.parseInt("üç");
        } catch (NumberFormatException | IllegalArgumentException hata) {
            System.out.println("Okuma başarısız.");
        }
    }
}
