// Třída Mrkev - je jedna z plodin
public class Mrkev extends Plodina {
    @Override
    public String getNazev() {
        return "Mrkev";
    }

    @Override
    public int getDobaRustu() {
        return 10;
    }

    @Override
    public int getCenaOsiva() {
        return 70;
    }
}