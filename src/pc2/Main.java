package pc2;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final String SUBOR_DATA = "zamestnanci.txt";

    private final Scanner scanner;
    private final SuborovyManager suborovyManager;
    private DatabazaZamestnancov databaza;

    public Main() {
        this.scanner = new Scanner(System.in);
        this.suborovyManager = new SuborovyManager();
        this.databaza = new DatabazaZamestnancov();
    }

    public static void main(String[] args) {
        new Main().spusti();
    }

    private void spusti() {
        nacitajPriStarte();

        boolean bezi = true;
        while (bezi) {
            vypisMenu();
            int volba = nacitajInt("Volba: ");

            switch (volba) {
                case 1:
                    pridajZamestnanca();
                    break;
                case 2:
                    pridajSpolupracu();
                    break;
                case 3:
                    odoberZamestnanca();
                    break;
                case 4:
                    vyhladajZamestnanca();
                    break;
                case 5:
                    spustiDovednost();
                    break;
                case 6:
                    vypisAbecednePodlaSkupin();
                    break;
                case 7:
                    vypisStatistiky();
                    break;
                case 8:
                    vypisPoctyVSkupinach();
                    break;
                case 9:
                    ulozZamestnancaDoSuboru();
                    break;
                case 10:
                    nacitajZoSuboru();
                    break;
                case 0:
                    ulozPriUkonceni();
                    bezi = false;
                    break;
                default:
                    System.out.println("Neznama volba.");
            }
        }
    }

    private void vypisMenu() {
        System.out.println();
        System.out.println("DATABAZOVY SYSTEM ZAMESTNANCOV" 
        + "\n");
        System.out.println("1 - Pridat zamestnanca");
        System.out.println("2 - Pridat spolupracu");
        System.out.println("3 - Odobrat zamestnanca");
        System.out.println("4 - Vyhladat zamestnanca podla ID");
        System.out.println("5 - Spustit dovednost zamestnanca");
        System.out.println("6 - Abecedny vypis podla skupin");
        System.out.println("7 - Statistiky");
        System.out.println("8 - Pocty zamestnancov v skupinach");
        System.out.println("9 - Ulozit zamestnanca do suboru");
        System.out.println("10 - Nacitat zamestnanca zo suboru");
        System.out.println("0 - Koniec");
    }

    private void pridajZamestnanca() {
        Skupina skupina = nacitajSkupinu();
        String meno = nacitajText("Meno: ");
        String priezvisko = nacitajText("Priezvisko: ");
        int rok = nacitajInt("Rok narodenia: ");

        Zamestnanec z = databaza.pridajZamestnanca(skupina, meno, priezvisko, rok);
        System.out.println("Zamestnanec pridany s ID: " + z.getId());
    }

    private void pridajSpolupracu() {
        int idZamestnanca = nacitajInt("ID zamestnanca: ");
        int idKolegu = nacitajInt("ID kolegu: ");
        UrovenSpoluprace uroven = nacitajUroven();

        if (databaza.pridajSpolupracu(idZamestnanca, idKolegu, uroven)) {
            System.out.println("Spolupraca pridana.");
        } else {
            System.out.println("Spolupracu sa nepodarilo pridat.");
        }
    }

    private void odoberZamestnanca() {
        int id = nacitajInt("ID zamestnanca: ");
        if (databaza.odoberZamestnanca(id)) {
            System.out.println("Zamestnanec bol odstraneny.");
        } else {
            System.out.println("Zamestnanec neexistuje.");
        }
    }

    private void vyhladajZamestnanca() {
        int id = nacitajInt("ID zamestnanca: ");
        Zamestnanec z = databaza.najdiPodlaId(id);
        if (z == null) {
            System.out.println("Zamestnanec neexistuje.");
            return;
        }

        System.out.println(z.zakladnyVypis());
        for (Map.Entry<Integer, UrovenSpoluprace> spolupraca : z.getSpolupracovnici().entrySet()) {
            Zamestnanec kolega = databaza.najdiPodlaId(spolupraca.getKey());
            String menoKolegu = kolega == null ? "neznamy" : kolega.getMeno() + " " + kolega.getPriezvisko();
            System.out.println(" - " + menoKolegu + " (" + spolupraca.getValue().getNazov() + ")");
        }
    }

    private void spustiDovednost() {
        int id = nacitajInt("ID zamestnanca: ");
        Zamestnanec z = databaza.najdiPodlaId(id);
        if (z == null) {
            System.out.println("Zamestnanec neexistuje.");
            return;
        }

        System.out.println(z.spustiDovednost(databaza));
    }

    private void vypisAbecednePodlaSkupin() {
        List<Zamestnanec> zoznam = databaza.abecednePodlaSkupin();
        System.out.println("Datovi analytici:");
        for (Zamestnanec z : zoznam) {
            if (z.getSkupina() == Skupina.DATOVY_ANALYTIK) {
                System.out.println(z.zakladnyVypis());
            }
        }

        System.out.println("Bezpecnostni specialisti:");
        for (Zamestnanec z : zoznam) {
            if (z.getSkupina() == Skupina.BEZPECNOSTNY_SPECIALISTA) {
                System.out.println(z.zakladnyVypis());
            }
        }
    }

    private void vypisStatistiky() {
        System.out.println("Prevazujuca kvalita spoluprace: " + databaza.prevazujucaKvalita().getNazov());
        Zamestnanec najlepsi = databaza.zamestnanecSNajviacVazbami();
        if (najlepsi == null) {
            System.out.println("Ziadny zamestnanec v databaze.");
        } else {
            System.out.println("Najviac vazieb ma: " + najlepsi.getMeno() + " " + najlepsi.getPriezvisko()
                    + " (" + najlepsi.getSpolupracovnici().size() + ")");
        }
    }

    private void vypisPoctyVSkupinach() {
        Map<Skupina, Integer> pocty = databaza.poctyVSkupinach();
        for (Skupina skupina : Skupina.values()) {
            System.out.println(skupina.getNazov() + ": " + pocty.get(skupina));
        }
    }

    private void ulozZamestnancaDoSuboru() {
        int id = nacitajInt("ID zamestnanca: ");
        Zamestnanec z = databaza.najdiPodlaId(id);
        if (z == null) {
            System.out.println("Zamestnanec neexistuje.");
            return;
        }

        String cesta = "zamestnanec_" + id + ".txt";
        try {
            suborovyManager.ulozJednehoZamestnanca(z, cesta);
            System.out.println("Zamestnanec ulozeny do suboru: " + cesta);
        } catch (IOException e) {
            System.out.println("Chyba pri ukladani: " + e.getMessage());
        }
    }

    private void nacitajZoSuboru() {
        String cesta = nacitajText("Nazov suboru: ");
        try {
            Zamestnanec z = suborovyManager.nacitajJednehoZamestnanca(databaza, cesta);
            if (z == null) {
                System.out.println("Subor neobsahuje zamestnanca.");
            } else {
                System.out.println("Zamestnanec nacitany: " + z.zakladnyVypis());
            }
        } catch (IOException e) {
            System.out.println("Chyba pri nacitani: " + e.getMessage());
        }
    }

    private void nacitajPriStarte() {
        try {
            databaza = suborovyManager.nacitajVsetko(SUBOR_DATA);
            System.out.println("Data boli nacitane zo suboru.");
        } catch (IOException e) {
            System.out.println("Nepodarilo sa nacitat data, zacinam s prazdnou databazou.");
        }
    }

    private void ulozPriUkonceni() {
        try {
            suborovyManager.ulozVsetko(databaza, SUBOR_DATA);
            System.out.println("Data ulozene do suboru.");
        } catch (IOException e) {
            System.out.println("Chyba pri ukladani do suboru: " + e.getMessage());
        }
    }

    private Skupina nacitajSkupinu() {
        System.out.println("1 - Datovy analytik");
        System.out.println("2 - Bezpecnostny specialista");
        int volba = nacitajInt("Skupina: ");
        if (volba == 1) {
            return Skupina.DATOVY_ANALYTIK;
        }
        return Skupina.BEZPECNOSTNY_SPECIALISTA;
    }

    private UrovenSpoluprace nacitajUroven() {
        System.out.println("1 - spatna");
        System.out.println("2 - priemerna");
        System.out.println("3 - dobra");
        return UrovenSpoluprace.zVolby(nacitajInt("Uroven: "));
    }

    private int nacitajInt(String text) {
        while (true) {
            System.out.print(text);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Zadaj cele cislo.");
            }
        }
    }

    private String nacitajText(String text) {
        System.out.print(text);
        return scanner.nextLine();
    }
}
