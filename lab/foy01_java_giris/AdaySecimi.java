// File: AdaySecimi.java
// İki main adayı: başlatıcı hangisini seçer?
public class AdaySecimi {

    // Parametresiz aday
    static void main() {
        System.out.println("Parametresiz aday");
    }

    // String[] parametreli aday
    public static void main(String[] args) {
        System.out.println("Parametreli aday, argüman: " + args.length);
        // Seçilmeyen aday sıradan bir metot gibi çağrılabilir
        main();
    }
}
