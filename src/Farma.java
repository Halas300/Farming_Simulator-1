// Trida farma
import java.util.*;

public class Farma {
    private ArrayList<Pole> pole;
    private ArrayList<Zvire> zvirata;
    // Sklad je pole nazvu plodin a jejich poctu
    private ArrayList<String> skladNazvy;
    private ArrayList<Integer> skladPocty;

    private int penize;
    private boolean mamTraktor = false;
    private boolean mamKombajn = false;
    private int zasazeno = 0;
    private int sklizeno = 0;
    private int ziskCelkem = 0;
    // Statistiky zisku podle plodin
    private ArrayList<String> statNazvy;
    private ArrayList<Integer> statZisky;

    public Farma() {
        pole = new ArrayList<Pole>();
        for (int i = 0; i < 3; i++) {
            pole.add(new Pole());
        }
        zvirata = new ArrayList<Zvire>();
        zvirata.add(new Krava());
        zvirata.add(new Slepice());
        zvirata.add(new Ovce());
        skladNazvy = new ArrayList<String>();
        skladPocty = new ArrayList<Integer>();
        penize = 500;
        statNazvy = new ArrayList<String>();
        statZisky = new ArrayList<Integer>();
    }

    // Vraci jesli jsou splnene podminky pro pokracovani
    public boolean hratelne() {
        if (penize > 0) return true;
        for (int i = 0; i < skladPocty.size(); i++) {
            if (skladPocty.get(i) > 0) return true;
        }
        return false;
    }

    public int getZasazeno() { return zasazeno; }
    public int getSklizeno() { return sklizeno; }
    public int getZiskCelkem() { return ziskCelkem; }

    // Najde index nazvu ve skladu, nebo -1 když tam není
    private int najdiVSeznamu(ArrayList<String> seznam, String hledany) {
        for (int i = 0; i < seznam.size(); i++) {
            if (seznam.get(i).equals(hledany)) return i;
        }
        return -1;
    }

    // Zasadi plodinu na prvni volne pole a odecte cenu osiva
    public void zasitPlodinu(Plodina p) {
        boolean zasazenoNekam = false;
        for (int i = 0; i < pole.size(); i++) {
            Pole pol = pole.get(i);
            if (pol.jeVolne() && !zasazenoNekam) {
                if (penize >= p.getCenaOsiva()) {
                    penize -= p.getCenaOsiva();
                    int doba = p.getDobaRustu();
                    if (mamTraktor && doba > 2 ) doba = doba / 2;
                    pol.zasit(p, doba);
                    zasazeno++;
                    zasazenoNekam = true;
                } else {
                    System.out.println("Nemas dost penez");
                    return;
                }
            }
        }
        if (!zasazenoNekam) {
            System.out.println("Vsechna pole jsou obsazena");
        }
    }

    // Sklidi Zrale plodiny a prida je do skladu
    public void skliditVse() {
        boolean sklidilNeco = false;
        for (int i = 0; i < pole.size(); i++) {
            Pole p = pole.get(i);
            if (p.jeZrale()) {
                Plodina pl = p.sklidit();
                if (pl != null) {
                    String nazev = pl.getNazev();
                    int kolikPridat = mamKombajn ? 2 : 1;
                    int idx = najdiVSeznamu(skladNazvy, nazev);
                    if (idx == -1) {
                        skladNazvy.add(nazev);
                        skladPocty.add(kolikPridat);
                    } else {
                        skladPocty.set(idx, skladPocty.get(idx) + kolikPridat);
                    }
                    System.out.println("Sklizena " + nazev + (mamKombajn ? " x2" : ""));
                    sklizeno++;
                    sklidilNeco = true;
                }
            }
        }
        if (!sklidilNeco) {
            System.out.println("Nemas co sklidit");
        }
    }

    // Prodej vypestku na trhu
    public void prodejVypestky(Trh trh, int trhNum) {
        int celkovyZiskTotoKolo = 0;
        for (int i = 0; i < skladNazvy.size(); i++) {
            String nazev = skladNazvy.get(i);
            int pocet = skladPocty.get(i);
            if (pocet > 0) {
                int cena = trh.cenaPlodiny(trhNum, nazev);
                int castka = cena * pocet;
                celkovyZiskTotoKolo += castka;
                int idx = najdiVSeznamu(statNazvy, nazev);
                if (idx == -1) {
                    statNazvy.add(nazev);
                    statZisky.add(castka);
                } else {
                    statZisky.set(idx, statZisky.get(idx) + castka);
                }
                skladPocty.set(i, 0);
            }
        }
        ziskCelkem += celkovyZiskTotoKolo;
        penize += celkovyZiskTotoKolo;
        System.out.println("Za vypestky jsi dostal " + celkovyZiskTotoKolo + " Kc.");
    }

    // Nakrmeni zvirat
    public void krmZvirata() {
        for (int i = 0; i < zvirata.size(); i++) {
            zvirata.get(i).krmit();
        }
    }

    // Prodani produktu ze zvirat
    public void prodejZvirata() {
        int zisk = 0;
        for (int i = 0; i < zvirata.size(); i++) {
            zisk += zvirata.get(i).prodatProdukty();
        }
        penize += zisk;
        System.out.println("Za produkty od zvirat jsi vydelal " + zisk + " Kc.");
    }

    // Posune hru na dalsi kolo
    public void posunKolo() {
        for (int i = 0; i < pole.size(); i++) {
            pole.get(i).posunCasu();
        }
        for (int i = 0; i < zvirata.size(); i++) {
            zvirata.get(i).produkuj();
        }
    }

    // Vypise stav farmy
    public void stavFarma() {
        System.out.println("--- Stav farmy ---");
        System.out.println("Penize: " + penize + " Kc");
        System.out.println("Traktor: " + (mamTraktor ? "ANO" : "NE") + "  Kombajn: " + (mamKombajn ? "ANO" : "NE"));
        System.out.println("Pole:");
        for (int i = 0; i < pole.size(); i++) {
            System.out.print((i+1) + ". ");
            pole.get(i).stav();
        }
        System.out.println("Zvirata:");
        for (int i = 0; i < zvirata.size(); i++) {
            zvirata.get(i).stav();
        }
        System.out.println("Sklad:");
        boolean prazdny = true;
        for (int i = 0; i < skladNazvy.size(); i++) {
            if (skladPocty.get(i) > 0) {
                prazdny = false;
                System.out.println(skladNazvy.get(i) + ": " + skladPocty.get(i));
            }
        }
        if (prazdny) System.out.println("nic");
    }

    // Kupovani traktoru
    public void kupTraktor() {
        if (mamTraktor) {
            System.out.println("Traktor uz mas");
            return;
        }
        if (penize >= 2000) {
            penize -= 2000;
            mamTraktor = true;
            System.out.println("Koupil jsi traktor");
        } else {
            System.out.println("Nemas dostatek penez na traktor");
        }
    }

    // Kupovani kombajnu
    public void kupKombajn() {
        if (mamKombajn) {
            System.out.println("Kombajn uz mas");
            return;
        }
        if (penize >= 2000) {
            penize -= 2000;
            mamKombajn = true;
            System.out.println("Koupil jsi kombajn");
        } else {
            System.out.println("Nedostatek penez na kombajn");
        }
    }

    // Najde plodinu s nejvetsim ziskem
    public String getNejvicPlodina() {
        String nejlepsi = "zadna";
        int max = 0;
        for (int i = 0; i < statNazvy.size(); i++) {
            if (statZisky.get(i) > max) {
                max = statZisky.get(i);
                nejlepsi = statNazvy.get(i);
            }
        }
        return nejlepsi;
    }
}