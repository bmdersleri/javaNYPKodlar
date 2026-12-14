import java.util.Scanner;

public class ScannerSatirDeneyi {
    public static void main(String[] args) {
        String veri = "4\nBLM204\n";
        try (Scanner girdi = new Scanner(veri)) {
            System.out.println("Okunan kredi: " + girdi.nextInt());
            System.out.println("İlk nextLine sonucu: [" + girdi.nextLine() + "]");
            System.out.println("İkinci nextLine sonucu: [" + girdi.nextLine() + "]");
        }

        try (Scanner girdi = new Scanner(veri)) {
            int kredi = Integer.parseInt(girdi.nextLine().strip());
            String dersKodu = girdi.nextLine().strip();
            System.out.println("Satır tabanlı okuma: " + dersKodu + " — " + kredi + " kredi");
        }
    }
}
