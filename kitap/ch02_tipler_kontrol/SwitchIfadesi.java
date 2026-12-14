public class SwitchIfadesi {
    // Eski biçim: break unutulursa bir sonraki durumun kodu da çalışır
    static String eskiHarfNotu(int onlukDilim) {
        String harfNotu;
        switch (onlukDilim) {
            case 10:
            case 9:
                harfNotu = "AA";
            case 8:
                harfNotu = "BA";
                break;
            default:
                harfNotu = "FF";
        }
        return harfNotu;
    }

    static String yeniHarfNotu(int onlukDilim) {
        return switch (onlukDilim) {
            case 10, 9 -> "AA";
            case 8 -> "BA";
            default -> "FF";
        };
    }
    public static void main(String[] args) {
        for (int dilim : new int[] {10, 9, 8, 3}) {
            System.out.println(dilim + " -> eski: " + eskiHarfNotu(dilim) + ", yeni: " + yeniHarfNotu(dilim));
        }
    }
}
