public class LabGolgeleme {
    public static void main(String[] args) {
        HataliDers hataliDers = new HataliDers("BLM204", 4);
        DogruDers dogruDers = new DogruDers("BLM204", 4);
        System.out.println("Hatalı: " + hataliDers.kod + " / " + hataliDers.kredi);
        System.out.println("Doğru: " + dogruDers.kod + " / " + dogruDers.kredi);
    }
}

class HataliDers {
    String kod;
    int kredi;

    // Parametre alanı gölgeler: atama parametreyi kendisine yapar
    HataliDers(String kod, int kredi) {
        kod = kod;
        kredi = kredi;
    }
}

class DogruDers {
    String kod;
    int kredi;

    DogruDers(String kod, int kredi) {
        this.kod = kod;
        this.kredi = kredi;
    }
}
