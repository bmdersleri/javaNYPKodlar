public class MetinBlogu {
    public static void main(String[] args) {
        String ogrenciAdi = "Elif Çifci";
        int toplamKredi = 24;

        // Eski yol: kaçış karakterleri ve + işaretleri okunurluğu bozar
        String eskiYol = "{\n  \"ogrenci\": \"" + ogrenciAdi
                + "\",\n  \"toplamKredi\": " + toplamKredi + "\n}";
        System.out.println(eskiYol);

        // Metin bloğu: kapanış sınırının girintisi ortak girinti olarak kırpılır
        String yeniYol = """
                {
                  "ogrenci": "%s",
                  "toplamKredi": %d
                }
                """.formatted(ogrenciAdi, toplamKredi);
        System.out.print(yeniYol);
        System.out.println(yeniYol.lines().count() + " satır, aynı metin: " + eskiYol.equals(yeniYol.strip()));
    }
}
