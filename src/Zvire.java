// Abstraktni trida pro zvirata
public abstract class Zvire {
    protected boolean nakrmeno;
    protected int produkty;

    public Zvire() {
        nakrmeno = false;
        produkty = 0;
    }
    // Krmeni
    public void krmit() {
        nakrmeno = true;
        System.out.println(getNazev() + " dostalo najist ");
    }
    // Produkovani produktu
    public void produkuj() {
        if (nakrmeno) {
            produkty += produktMnozstvi();
            nakrmeno = false;
        }
    }
    // Prodavani produktu
    public int prodatProdukty() {
        int zisk = produkty * cenaProduktu();
        produkty = 0;
        return zisk;
    }
    // Vypis stavu
    public void stav() {
        System.out.println(getNazev() + " - produkty: " + produkty);
    }

    public abstract String getNazev();
    public abstract int produktMnozstvi();
    public abstract int cenaProduktu();
}