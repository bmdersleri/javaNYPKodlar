public class BaslangicKaydi {
    public static void main(String[] args) {
        AcikOgrenci ogrenci = new AcikOgrenci("20240001", 4);
        System.out.println("İlk kayıt: [" + ogrenci.ogrenciNo + "], " + ogrenci.kredi + " kredi");

        ogrenci.ogrenciNo = "";
        ogrenci.kredi = -3;

        System.out.println("Doğrudan atamadan sonra: [" + ogrenci.ogrenciNo
                + "], " + ogrenci.kredi + " kredi");
    }
}

class AcikOgrenci {
    String ogrenciNo;
    int kredi;

    AcikOgrenci(String ogrenciNo, int kredi) {
        if (ogrenciNo == null || ogrenciNo.isBlank() || kredi < 0) {
            throw new IllegalArgumentException("Geçersiz öğrenci bilgisi");
        }
        this.ogrenciNo = ogrenciNo;
        this.kredi = kredi;
    }
}
