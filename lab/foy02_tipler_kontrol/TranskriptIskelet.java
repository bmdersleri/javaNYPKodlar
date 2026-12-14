public class TranskriptIskelet {
    public static void main(String[] args) {
        // Girdi verisi: paralel ilkel tip dizileri ve var ile çıkarım
        var ogrenciAdi = "Elif Çifci";
        String[] dersKodlari = {"BM201", "BM203", "MAT101", "FIZ102"};
        int[] krediler = {6, 5, 4, 4};
        int[] basariPuanlari = {72, 88, 45, 91};

        System.out.println("Öğrenci: " + ogrenciAdi);
        for (int sira = 0; sira < dersKodlari.length; sira++) {
            int puan = basariPuanlari[sira];
            String harfNotu = switch (puan / 10) {
                case 10, 9 -> "AA";
                case 8 -> "BA";
                case 7 -> "BB";
                case 6 -> "CB";
                default -> "FF";
            };
            System.out.println(dersKodlari[sira] + " (" + krediler[sira] + " kredi): " + puan + " -> " + harfNotu);
        }
    }
}
