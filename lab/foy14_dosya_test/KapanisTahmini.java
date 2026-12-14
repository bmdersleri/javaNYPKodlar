import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

final class IzliOkuyucu extends BufferedReader {
    IzliOkuyucu(String metin) { super(new StringReader(metin)); }
    public void close() throws IOException {
        super.close();
        System.out.println("Okuyucu kapandı.");
    }
}

public class KapanisTahmini {
    public static void main(String[] args) {
        try (IzliOkuyucu okuyucu = new IzliOkuyucu("NYP101\n!\nNYP103\n")) {
            System.out.println(okuyucu.readLine());
            if ("!".equals(okuyucu.readLine())) { throw new IOException("Ayırıcı geçersiz."); }
            System.out.println(okuyucu.readLine());
        } catch (IOException hata) {
            System.out.println("Yakalandı: " + hata.getClass().getSimpleName());
        }
    }
}
