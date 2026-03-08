// Abstraktni trida Plodina
public abstract class Plodina {
    public abstract String getNazev();
    public abstract int getDobaRustu();
    public abstract int getCenaOsiva();

    public void vypisInfo() {
        System.out.println("Plodina: " + getNazev());
        System.out.println("Doba rustu: " + getDobaRustu() + " kol");
        System.out.println("Cena osiva: " + getCenaOsiva() + " Kc");
    }
}