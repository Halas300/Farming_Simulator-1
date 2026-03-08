// Trida statistika - pro vypsani a ulozeni statistik
import java.nio.file.*;

public class Statistika{
    // Tento kod mi delala umela inteligence
    public static void zpracujStatistiky(int kola, int zasazeno, int sklizeno, String nej, int zisk) {
        try {
            String radek = kola + "," + zasazeno + "," + sklizeno + "," + nej + "," + zisk + "\n";
            Files.writeString(Path.of("vysledky.txt"), radek, StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            int max = 0;
            for (String r : Files.readAllLines(Path.of("vysledky.txt"))) {
                String[] casti = r.split(",");
                if (casti.length == 5) {
                    int z = Integer.parseInt(casti[4]);
                    if (z > max) max = z;
                }
            }
            if (zisk >= max) {
                System.out.println("REKORD FARMY!");
            }
        } catch (Exception e) {
            System.out.println("Chyba pri zapisu nebo cteni statistik.");
        }
    }
}