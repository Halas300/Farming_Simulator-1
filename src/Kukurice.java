// Třída Kukurice - je jedna z plodin
public class Kukurice extends Plodina {
    @Override
    public String getNazev() {
        return "Kukurice";
    }

    @Override
    public int getDobaRustu() {
        return 8;
    }

    @Override
    public int getCenaOsiva() {
        return 60;
    }
}