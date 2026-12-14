public class YanlisOverride {
    public static void main(String[] args) {
        System.out.println(new YanlisRapor().tanitim("Danışman"));
    }
}

class AnaRapor {
    public String tanitim() {
        return "Kişi kaydı";
    }
}

class YanlisRapor extends AnaRapor {
    @Override
    public String tanitim(String ekran) {
        return ekran + " — " + super.tanitim();
    }
}
