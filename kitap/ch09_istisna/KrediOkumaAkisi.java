public class KrediOkumaAkisi {
    static int krediOku(String[] hucreler, int indis) {
        try {
            int kredi = Integer.parseInt(hucreler[indis]);
            System.out.println("Kredi hazır: " + kredi);
            return kredi;
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException hata) {
            System.out.println("Okuma reddedildi, tür: " + hata.getClass().getSimpleName());
            return 0;
        } finally {
            System.out.println("Okuma denemesi kapandı.");
        }
    }

    public static void main(String[] args) {
        String[] hucreler = {"3", "üç"};
        System.out.println("Çağıranın aldığı: " + krediOku(hucreler, 0));
        System.out.println("Çağıranın aldığı: " + krediOku(hucreler, 1));
        System.out.println("Çağıranın aldığı: " + krediOku(hucreler, 8));
    }
}
