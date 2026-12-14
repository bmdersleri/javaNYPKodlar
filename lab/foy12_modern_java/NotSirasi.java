enum HarfNotu { AA, BA, BB, CB, FF }

public class NotSirasi {
    public static void main(String[] args) {
        for (HarfNotu harf : HarfNotu.values()) {
            System.out.println(harf.name() + " " + harf.ordinal());
        }
        System.out.println(HarfNotu.BA.compareTo(HarfNotu.BB) < 0);
    }
}
