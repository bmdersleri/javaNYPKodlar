public class Hafta10 {
    static java.util.Map<String, Hafta05.Sube> katalog() {
        var tablo = new java.util.LinkedHashMap<String, Hafta05.Sube>();
        for (var d : Hafta07.dersler()) tablo.put(d.kod, new Hafta05.Sube(d, 1));
        return tablo;
    }

    static void main() throws Hafta09.Dolu {
        var tablo = katalog();
        Hafta09.kaydet(tablo.get("NYP101"));
        System.out.println(tablo.keySet() + " kalan=" + tablo.get("NYP101").bosYer());
    }
}
