public class YanlisEqualsImzasi {
    public static void main(String[] args) {
        System.out.println(new Ders("BLM101").equals(new Ders("BLM101")));
    }
}

final class Ders {
    private final String kod;

    Ders(String kod) {
        this.kod = kod;
    }

    @Override
    public boolean equals(Ders diger) {
        return diger != null && kod.equals(diger.kod);
    }
}
