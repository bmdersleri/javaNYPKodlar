public class Hafta11 {
    static java.util.List<String> uygunlar(java.util.Collection<Hafta05.Sube> subeler) {
        return subeler.stream().filter(s -> s.bosYer() > 0)
                .map(s -> s.ders.kod).sorted().toList();
    }

    static void main() throws Hafta09.Dolu {
        var tablo = Hafta10.katalog();
        Hafta09.kaydet(tablo.get("NYP101"));
        System.out.println(uygunlar(tablo.values()));
    }
}
