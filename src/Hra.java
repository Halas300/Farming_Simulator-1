// Trida hra
import java.util.Scanner;

public class Hra {
    private Farma farma;
    private Trh trh;
    private int kolo;
    private Scanner scanner;

    public Hra() {
        farma = new Farma();
        trh = new Trh();
        kolo = 1;
        scanner = new Scanner(System.in);
    }

    // Hlavni cyklus a menu
    public void spustit() {
        System.out.println("Vitej na farme!");
        System.out.println("Zkus vydelat co nejvic a udrzet farmu pri zivote. Hra konci po 100 kolech nebo kdyz nemaš penize ani plodiny");
        while (kolo <= 100 && farma.hratelne()) {
            System.out.println();
            System.out.println("Kolo cislo: " + kolo);
            farma.stavFarma();
            trh.nastavCeny();
            trh.ukazCeny();
            menu();
            farma.posunKolo();
            kolo++
        }
        System.out.println("Konec hry.");
    }

    // Nabidne hraci co chce v dannem kole delat
    private void menu() {
        boolean konec = false;
        while (!konec) {
            System.out.println();
            System.out.println("Co chces ted udelat?");
            System.out.println("1. Zasit plodinu");
            System.out.println("2. Sklidit pole");
            System.out.println("3. Prodat vypestky");
            System.out.println("4. Nakrmit zvirata");
            System.out.println("5. Prodat produkty od zvirat");
            System.out.println("6. Koupit traktor nebo kombajn");
            System.out.println("7. Zobrazit farmu");
            System.out.println("8. Ukoncit kolo");
            int volba = nactiCislo();
            if (volba == 1) zasij();
            else if (volba == 2) farma.skliditVse();
            else if (volba == 3) prodej();
            else if (volba == 4) farma.krmZvirata();
            else if (volba == 5) farma.prodejZvirata();
            else if (volba == 6) kupTechniku();
            else if (volba == 7) farma.stavFarma();
            else if (volba == 8) konec = true;
            else System.out.println("Napis to co mas na vyber");
        }
    }

    // Nacte cislo od hrace
    private int nactiCislo() {
        int cislo = 0;
        try {
            String text = scanner.nextLine();
            cislo = Integer.parseInt(text);
        } catch (Exception e) {
            cislo = 0;
        }
        return cislo;
    }

    // Nabidne hraci jakou plodinu chce zasadit
    private void zasij() {
        System.out.println("Vyber plodinu:");
        System.out.println("1. Psenice (50 kc)");
        System.out.println("2. Kukurice (60 kc)");
        System.out.println("3. Brambory (50 kc)");
        System.out.println("4. Mrkev (70 kc)");
        int cislo = nactiCislo();
        Plodina pl = null;
        if (cislo == 1) pl = new Psenice();
        else if (cislo == 2) pl = new Kukurice();
        else if (cislo == 3) pl = new Brambory();
        else if (cislo == 4) pl = new Mrkev();
        else System.out.println("Napis to co mas na vyber");
        if (pl != null)
            farma.zasitPlodinu(pl);
    }

    // Nabidne hraci misto prodeje vypestku
    private void prodej() {
        System.out.println("Kam chces prodat?");
        System.out.println("1. Trh A");
        System.out.println("2. Trh B");
        System.out.println("3. Trh C");
        int kam = nactiCislo();
        farma.prodejVypestky(trh, kam);
    }

    // Nabidne hraci co chce koupit za stroj
    private void kupTechniku() {
        System.out.println("Co chces koupit?");
        System.out.println("1. Traktor (2000 kc)");
        System.out.println("2. Kombajn (2000 kc)");
        int v = nactiCislo();
        if (v == 1) farma.kupTraktor();
        else if (v == 2) farma.kupKombajn();
        else System.out.println("Napis to co mas na vyber");
    }
    public Farma getFarma() { return farma; }
    public int getKolo() { return kolo; }
}