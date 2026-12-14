public class MetinIslemleri {
    public static void main(String[] args) {
        // Metotlar yeni String döndürür, ham metin olduğu gibi kalır
        String hamKod = "  bm204  ";
        String temizKod = hamKod.strip();
        String buyukKod = temizKod.toUpperCase();
        System.out.println("[" + hamKod + "] [" + temizKod + "] [" + buyukKod + "]");

        String dersAdi = "Nesneye Yönelik Programlama";
        System.out.println(dersAdi.length() + " " + dersAdi.charAt(0) + " " + dersAdi.indexOf("Yönelik"));
        System.out.println(dersAdi.substring(0, 7) + " | " + dersAdi.replace("Nesneye", "Nesne"));
        String[] ogrenciAdlari = "Elif,Rıfat,Hatice".split(",");
        System.out.println(ogrenciAdlari.length + " öğrenci: " + String.join(" | ", ogrenciAdlari));

        // == referansı, equals içeriği karşılaştırır
        String birinci = "Java";
        String ikinci = "Java";
        String ucuncu = new String("Java");
        System.out.println((birinci == ikinci) + " " + (birinci == ucuncu) + " " + birinci.equals(ucuncu));
        StringBuilder haftaListesi = new StringBuilder();
        for (int hafta = 1; hafta <= 3; hafta++) {
            haftaListesi.append("Hafta ").append(hafta);
            if (hafta < 3) {
                haftaListesi.append(", ");
            }
        }
        System.out.println(haftaListesi);
    }
}
