// Třída Brambory - je jedna z plodin
public class Brambory extends Plodina {
    @Override
    public String getNazev() {
        return "Brambory";
    }

    @Override
    public int getDobaRustu() {
        return 4;
    }

    @Override
    public int getCenaOsiva() {
        return 50;
    }
}