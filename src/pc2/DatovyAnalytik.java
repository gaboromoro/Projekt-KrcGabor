package pc2;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DatovyAnalytik extends Zamestnanec {
    public DatovyAnalytik(int id, String meno, String priezvisko, int rokNarodenia) {
        super(id, meno, priezvisko, rokNarodenia);
    }

    @Override
    public Skupina getSkupina() {
        return Skupina.DATOVY_ANALYTIK;
    }

    @Override
    public String spustiDovednost(DatabazaZamestnancov databaza) {
        int najlepsieId = -1;
        int najviacSpolocnych = -1;
        Set<Integer> mojiKolegovia = new HashSet<Integer>(getSpolupracovnici().keySet());

        for (Zamestnanec iny : databaza.getZamestnanci()) {
            if (iny.getId() == getId()) {
                continue;
            }

            int pocet = 0;
            for (Integer idKolegu : iny.getSpolupracovnici().keySet()) {
                if (mojiKolegovia.contains(idKolegu)) {
                    pocet++;
                }
            }

            if (pocet > najviacSpolocnych) {
                najviacSpolocnych = pocet;
                najlepsieId = iny.getId();
            }
        }

        if (najlepsieId == -1) {
            return "Datovy analytik nema s kym porovnat spolupracovnikov.";
        }

        Zamestnanec najdeny = databaza.najdiPodlaId(najlepsieId);
        return "Najviac spolocnych spolupracovnikov ma s: "
                + najdeny.getMeno() + " " + najdeny.getPriezvisko()
                + " (" + najviacSpolocnych + ")";
    }

    public int pocetSpolupracPodlaUrovne(UrovenSpoluprace hladanaUroven) {
        int pocet = 0;
        for (Map.Entry<Integer, UrovenSpoluprace> zaznam : getSpolupracovnici().entrySet()) {
            if (zaznam.getValue() == hladanaUroven) {
                pocet++;
            }
        }
        return pocet;
    }
}
