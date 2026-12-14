import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class BellektenOkuma {
    static int satirSay(BufferedReader okuyucu) throws IOException {
        int toplam = 0;
        while (okuyucu.readLine() != null) { toplam++; }
        return toplam;
    }

    public static void main(String[] args) {
        String metin = "NYP101;Yazılım\nNYP105;Ağlar\n";
        try (BufferedReader okuyucu = new BufferedReader(new StringReader(metin))) {
            System.out.println("Satır sayısı: " + satirSay(okuyucu));
        } catch (IOException hata) {
            System.out.println("Okuma: " + hata.getClass().getSimpleName());
        }
    }
}
