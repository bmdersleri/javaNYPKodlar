public class CagriSecimi {
    static String sinirTuru(int sinir) {
        return "int sürümü: " + sinir;
    }

    static String sinirTuru(long sinir) {
        return "long sürümü: " + sinir;
    }

    static String sinirTuru(double sinir) {
        return "double sürümü: " + sinir;
    }

    public static void main(String[] args) {
        short kisa = 18;
        System.out.println(sinirTuru(24));
        System.out.println(sinirTuru(24L));
        System.out.println(sinirTuru(24.0));
        System.out.println(sinirTuru(kisa));
        System.out.println(sinirTuru('A'));
    }
}
