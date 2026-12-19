import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

public class Kontrol {
    static String duzelt(String satir) {
        return satir.strip().replaceAll("\\s+", " ");
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("java Kontrol.java Uygulama.java");
        Path kaynak = Path.of(args[0]).toAbsolutePath();
        var hedefler = Files.readAllLines(Path.of("testler", "beklenen.txt"));
        if (hedefler.isEmpty()) throw new IllegalStateException("Beklenen satırlar eksik");
        Path dosya = Files.createTempFile("foy-", ".txt");
        try {
            Process calisma = new ProcessBuilder(
                ProcessHandle.current().info().command().orElse("java"),
                "-Dstdout.encoding=UTF-8", kaynak.toString())
                .redirectOutput(dosya.toFile()).redirectError(ProcessBuilder.Redirect.INHERIT).start();
            calisma.getOutputStream().close();
            if (!calisma.waitFor(30, TimeUnit.SECONDS)) {
                calisma.destroyForcibly().waitFor();
                throw new AssertionError("30 saniye aşıldı");
            }
            if (calisma.exitValue() != 0) throw new AssertionError("Program tamamlanamadı");
            var satirlar = Files.readAllLines(dosya, StandardCharsets.UTF_8).iterator();
            for (String hedef : hedefler) {
                boolean bulundu = false;
                while (satirlar.hasNext()) {
                    if (duzelt(satirlar.next()).equals(duzelt(hedef))) {
                        bulundu = true;
                        break;
                    }
                }
                if (!bulundu) throw new AssertionError("Sırada beklenen satır: " + hedef);
            }
            System.out.println("Geçti • " + kaynak.getFileName() + " • " + hedefler.size() + " kontrol");
        } finally {
            Files.deleteIfExists(dosya);
        }
    }
}
