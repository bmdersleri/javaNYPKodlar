// File: SurumDenetimi.java
import javax.tools.ToolProvider;

public class SurumDenetimi {
    public static void main(String[] args) {
        // Çalışan JVM'in ana sürümü (25.0.5 için 25)
        int anaSurum = Runtime.version().feature();
        // Derleyici yalnızca JDK'da bulunur, JRE'de null döner
        boolean derleyiciVar = ToolProvider.getSystemJavaCompiler() != null;
        System.out.println("Ana surum         : " + anaSurum);
        System.out.println("Derleyici (javac) : " + (derleyiciVar ? "var" : "yok"));
        System.out.println(anaSurum >= 25 ? "Kurulum kitap icin uygun." : "JDK 25 kurun.");
    }
}
