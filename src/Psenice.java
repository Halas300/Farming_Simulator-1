// Třída psenice - je jedna z plodin
public class Psenice extends Plodina {
    @Override
    public String getNazev() {
        return "Psenice";
    }

    @Override
    public int getDobaRustu() {
        return 6;
    }

    @Override
    public int getCenaOsiva() {
        return 50;
    }
}