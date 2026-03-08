// Trida pole
public class Pole {
    private Plodina plodina;
    private int dobaDozrani;

    public Pole() {
        plodina = null;
        dobaDozrani = 0;
    }   

    // Vraci true, pokud je pole volne
    public boolean jeVolne() {
        return plodina == null;
    }

    // Vraci true, pokud je plodina pripravena ke sklizni
    public boolean jeZrale() {
        return plodina != null && dobaDozrani <= 0;
    }

    // Zasít plodinu a nastavit dobu dozrávání
    public void zasit(Plodina p, int doba) {
        if (plodina == null) {
            plodina = p;
            dobaDozrani = doba;
            System.out.println("Zasazena " + p.getNazev());
        } else {
            System.out.println("Na poli uz neco roste");
        }
    }

    // Posun casu, takze se zkrati doba rustu
    public void posunCasu() {
        if (plodina != null && dobaDozrani > 0) {
            dobaDozrani--;
        }
    }

    // Sklidi plodiny pokud jsou zrale
    public Plodina sklidit() {
        if (jeZrale()) {
            Plodina sklizena = plodina;
            plodina = null;
            dobaDozrani = 0;
            return sklizena;
        }
        return null;
    }

    // Vypise co je zrovna na poli
    public void stav() {
        if (plodina == null) {
            System.out.println("prazdne");
        } else if (dobaDozrani <= 0) {
            System.out.println(plodina.getNazev() + " - pripraveno ke sklizni");
        } else {
            System.out.println(plodina.getNazev() + " - dozraje za " + dobaDozrani + " kol");
        }
    }
}