// Spusteni hry a vypis statistik po skonceni hry
public class Main {
    public static void main(String[] args) {
        Hra hra = new Hra();
        hra.spustit();

        Farma mojeFarma = hra.getFarma();
        int pocetKol = hra.getKolo() - 1;
        int celkemZasazeno = mojeFarma.getZasazeno();
        int celkemSklizeno = mojeFarma.getSklizeno();
        String nejlepsiPlodina = mojeFarma.getNejvicPlodina();
        int celkovyZisk = mojeFarma.getZiskCelkem();

        System.out.println();
        System.out.println("--- Statistiky ---");
        System.out.println("Pocet kol: " + pocetKol);
        System.out.println("Zasazenych plodin: " + celkemZasazeno);
        System.out.println("Sklizenych plodin: " + celkemSklizeno);
        System.out.println("Nejvic vydelala plodina: " + nejlepsiPlodina);
        System.out.println("Celkovy zisk: " + celkovyZisk + " Kc");

        Statistika.zpracujStatistiky(pocetKol, celkemZasazeno, celkemSklizeno, nejlepsiPlodina, celkovyZisk);
    }
}