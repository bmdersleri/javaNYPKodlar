sealed abstract class Ders permits ZorunluDers, SecmeliDers {}
final class ZorunluDers extends Ders {}
final class SecmeliDers extends Ders {}

public class SealedSinif {
    public static void main(String[] args) {
        Ders ders = new ZorunluDers();
        System.out.println(ders instanceof ZorunluDers);
    }
}
