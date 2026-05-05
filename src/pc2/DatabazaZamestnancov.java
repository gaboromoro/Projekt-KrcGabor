package pc2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabazaZamestnancov {
    private final List<Zamestnanec> zamestnanci;
    private int dalsieId;

    public DatabazaZamestnancov() {
        this.zamestnanci = new ArrayList<Zamestnanec>();
        this.dalsieId = 1;
    }

    public List<Zamestnanec> getZamestnanci() {
        return zamestnanci;
    }

    public int getDalsieId() {
        return dalsieId;
    }

    public void nastavDalsieId(int dalsieId) {
        this.dalsieId = dalsieId;
    }

    public Zamestnanec pridajZamestnanca(Skupina skupina, String meno, String priezvisko, int rokNarodenia) {
        Zamestnanec zamestnanec = vytvorZamestnanca(dalsieId, skupina, meno, priezvisko, rokNarodenia);
        zamestnanci.add(zamestnanec);
        dalsieId++;
        return zamestnanec;
    }

    public void pridajExistujuceho(Zamestnanec zamestnanec) {
        zamestnanci.add(zamestnanec);
        if (zamestnanec.getId() >= dalsieId) {
            dalsieId = zamestnanec.getId() + 1;
        }
    }

    public Zamestnanec vytvorZamestnanca(int id, Skupina skupina, String meno, String priezvisko, int rokNarodenia) {
        if (skupina == Skupina.DATOVY_ANALYTIK) {
            return new DatovyAnalytik(id, meno, priezvisko, rokNarodenia);
        }
        return new BezpecnostnySpecialista(id, meno, priezvisko, rokNarodenia);
    }

    public Zamestnanec najdiPodlaId(int id) {
        for (Zamestnanec zamestnanec : zamestnanci) {
            if (zamestnanec.getId() == id) {
                return zamestnanec;
            }
        }
        return null;
    }

    public boolean pridajSpolupracu(int idZamestnanca, int idKolegu, UrovenSpoluprace uroven) {
        if (idZamestnanca == idKolegu) {
            return false;
        }

        Zamestnanec zamestnanec = najdiPodlaId(idZamestnanca);
        Zamestnanec kolega = najdiPodlaId(idKolegu);

        if (zamestnanec == null || kolega == null) {
            return false;
        }

        zamestnanec.pridajSpolupracu(idKolegu, uroven);
        kolega.pridajSpolupracu(idZamestnanca, uroven);
        return true;
    }

    public boolean odoberZamestnanca(int id) {
        Zamestnanec naOdstranenie = najdiPodlaId(id);
        if (naOdstranenie == null) {
            return false;
        }

        zamestnanci.remove(naOdstranenie);
        for (Zamestnanec zamestnanec : zamestnanci) {
            zamestnanec.odstranSpolupracu(id);
        }
        return true;
    }

    public List<Zamestnanec> abecednePodlaSkupin() {
        List<Zamestnanec> kopia = new ArrayList<Zamestnanec>(zamestnanci);
        Collections.sort(kopia, new Comparator<Zamestnanec>() {
            @Override
            public int compare(Zamestnanec a, Zamestnanec b) {
                int skupina = a.getSkupina().getNazov().compareTo(b.getSkupina().getNazov());
                if (skupina != 0) {
                    return skupina;
                }
                return a.getPriezvisko().compareToIgnoreCase(b.getPriezvisko());
            }
        });
        return kopia;
    }

    public UrovenSpoluprace prevazujucaKvalita() {
        Map<UrovenSpoluprace, Integer> pocty = new HashMap<UrovenSpoluprace, Integer>();
        for (UrovenSpoluprace uroven : UrovenSpoluprace.values()) {
            pocty.put(uroven, 0);
        }

        for (Zamestnanec zamestnanec : zamestnanci) {
            for (UrovenSpoluprace uroven : zamestnanec.getSpolupracovnici().values()) {
                pocty.put(uroven, pocty.get(uroven) + 1);
            }
        }

        UrovenSpoluprace najlepsia = UrovenSpoluprace.PRIEMERNA;
        int max = -1;
        for (Map.Entry<UrovenSpoluprace, Integer> zaznam : pocty.entrySet()) {
            if (zaznam.getValue() > max) {
                max = zaznam.getValue();
                najlepsia = zaznam.getKey();
            }
        }
        return najlepsia;
    }

    public Zamestnanec zamestnanecSNajviacVazbami() {
        Zamestnanec najlepsi = null;
        for (Zamestnanec zamestnanec : zamestnanci) {
            if (najlepsi == null
                    || zamestnanec.getSpolupracovnici().size() > najlepsi.getSpolupracovnici().size()) {
                najlepsi = zamestnanec;
            }
        }
        return najlepsi;
    }

    public Map<Skupina, Integer> poctyVSkupinach() {
        Map<Skupina, Integer> pocty = new HashMap<Skupina, Integer>();
        for (Skupina skupina : Skupina.values()) {
            pocty.put(skupina, 0);
        }
        for (Zamestnanec zamestnanec : zamestnanci) {
            Skupina skupina = zamestnanec.getSkupina();
            pocty.put(skupina, pocty.get(skupina) + 1);
        }
        return pocty;
    }
}
