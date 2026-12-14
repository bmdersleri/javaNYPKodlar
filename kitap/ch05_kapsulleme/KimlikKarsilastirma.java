public class KimlikKarsilastirma {
    public static void main(String[] args) {
        KimlikliOgrenci ilk = new KimlikliOgrenci("20240001");
        KimlikliOgrenci ikinci = new KimlikliOgrenci("20240001");

        System.out.println("Öğrenci numarası: " + ilk.getOgrenciNo());
        System.out.println("Aynı numara: " + ilk.ayniNumara(ikinci));
        System.out.println("Aynı nesne: " + (ilk == ikinci));
    }
}

class KimlikliOgrenci {
    private final String ogrenciNo;

    KimlikliOgrenci(String ogrenciNo) {
        if (ogrenciNo == null || ogrenciNo.isBlank()) {
            throw new IllegalArgumentException("Öğrenci numarası boş olamaz");
        }
        this.ogrenciNo = ogrenciNo;
    }

    public String getOgrenciNo() {
        return ogrenciNo;
    }

    public boolean ayniNumara(KimlikliOgrenci diger) {
        return ogrenciNo.equals(diger.ogrenciNo);
    }
}
