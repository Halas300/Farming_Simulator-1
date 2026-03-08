// Trh s cenami pro vypestky, ceny se meni kazde kolo
import java.util.*;

public class Trh {
    private int[] cenaPsenice;
    private int[] cenaKukurice;
    private int[] cenaBrambor;
    private int[] cenaMrkve;

    private Random rnd = new Random();

    public Trh() {
        cenaPsenice = new int[3];
        cenaKukurice = new int[3];
        cenaBrambor = new int[3];
        cenaMrkve = new int[3];
        nastavCeny();
    }

    // Nastaví ceny pro všechny trhy náhodně v určitém rozmezí
    public void nastavCeny() {
        for (int i = 0; i < 3; i++) {
            cenaPsenice[i] = 70 + rnd.nextInt(41);    // 70 - 110
            cenaKukurice[i] = 90 + rnd.nextInt(51);   // 90 - 140
            cenaBrambor[i] = 50 + rnd.nextInt(41);    // 50 - 90
            cenaMrkve[i] = 80 + rnd.nextInt(41);      // 80 - 120
        }
    }

    // Vypíše aktuální ceny všech plodin pro každý trh
    public void ukazCeny() {
        System.out.println("Ceny vypestku:");
        System.out.println("Psenice: A=" + cenaPsenice[0] + " B=" + cenaPsenice[1] + " C=" + cenaPsenice[2]);
        System.out.println("Kukurice: A=" + cenaKukurice[0] + " B=" + cenaKukurice[1] + " C=" + cenaKukurice[2]);
        System.out.println("Brambory: A=" + cenaBrambor[0] + " B=" + cenaBrambor[1] + " C=" + cenaBrambor[2]);
        System.out.println("Mrkev: A=" + cenaMrkve[0] + " B=" + cenaMrkve[1] + " C=" + cenaMrkve[2]);
    }

    // Vrati cenu plodiny podle trhu a jmena
    public int cenaPlodiny(int trh, String nazev) {
        if (trh < 1 || trh > 3) return 0;
        if ("Psenice".equals(nazev)) return cenaPsenice[trh-1];
        if ("Kukurice".equals(nazev)) return cenaKukurice[trh-1];
        if ("Brambory".equals(nazev)) return cenaBrambor[trh-1];
        if ("Mrkev".equals(nazev)) return cenaMrkve[trh-1];
        return 0;
    }
}