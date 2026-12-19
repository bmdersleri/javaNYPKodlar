import java.nio.file.Files;

public class Hafta14 {
    static void main() throws java.io.IOException {
        var rapor = new java.util.ArrayList<String>();
        Hafta13.kayitRaporu(rapor::add);
        var dosya = Files.createTempFile("kayit-", ".txt");
        try {
            Files.write(dosya, rapor);
            var beklenen = java.util.List.of("Kabul NYP101", "Ret NYP101 dolu", "Uygun [NYP205]");
            if (!Files.readAllLines(dosya).equals(beklenen)) throw new AssertionError(rapor);
            System.out.println("Dosya doğrulandı • 3 satır");
        } finally {
            Files.deleteIfExists(dosya);
        }
    }
}
