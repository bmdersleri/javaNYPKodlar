import java.util.Scanner;

public class ScannerKonumu {
    public static void main(String[] args) {
        try (Scanner girdi = new Scanner("4  \n\nBLM204\n")) {
            int kredi = girdi.nextInt();
            String birinci = girdi.nextLine();
            String ikinci = girdi.nextLine();
            String ucuncu = girdi.nextLine();
            System.out.println("Kredi: " + kredi);
            System.out.println("Birinci: [" + birinci + "] uzunluk " + birinci.length());
            System.out.println("İkinci: [" + ikinci + "] boş mu " + ikinci.isEmpty());
            System.out.println("Üçüncü: [" + ucuncu + "]");
            System.out.println("Başka satır var mı: " + girdi.hasNextLine());
        }
    }
}
