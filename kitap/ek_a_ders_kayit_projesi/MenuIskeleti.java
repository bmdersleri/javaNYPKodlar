import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class MenuIskeleti {
    static void calistir(BufferedReader girdi) throws IOException {
        int toplamKredi = 0;
        while (true) {
            System.out.print("Seçim> ");
            String secim = girdi.readLine();
            System.out.println(secim == null ? "" : secim);
            if (secim == null || secim.equals("0")) {
                System.out.println("Güle güle.");
                return;
            }
            switch (secim) {
                case "1" -> System.out.println("Toplam kredi: " + toplamKredi);
                case "2" -> { toplamKredi += 4; System.out.println("Kabul: BLM101"); }
                default -> System.out.println("Geçersiz seçim: " + secim);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String senaryo = "2\n1\n7\n";
        try (BufferedReader girdi = new BufferedReader(new StringReader(senaryo))) {
            calistir(girdi);
        }
    }
}
