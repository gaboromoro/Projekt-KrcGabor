package pc2;

import java.util.HashMap;
import java.util.Map;

public abstract class Zamestnanec {
    private final int id;
    private final String meno;
    private final String priezvisko;
    private final int rokNarodenia;
    private final Map<Integer, UrovenSpoluprace> spolupracovnici;

    public Zamestnanec(int id, String meno, String priezvisko, int rokNarodenia) {
        this.id = id;
        this.meno = meno;
        this.priezvisko = priezvisko;
        this.rokNarodenia = rokNarodenia;
        this.spolupracovnici = new HashMap<Integer, UrovenSpoluprace>();
    }

    public int getId() {
        return id;
    }

    public String getMeno() {
        return meno;
    }

    
    public String getPriezvisko() {
        return priezvisko;
    }

    public int getRokNarodenia() {
        return rokNarodenia;
    }

    public Map<Integer, UrovenSpoluprace> getSpolupracovnici() {
        return spolupracovnici;
    }

    
    public void pridajSpolupracu(int idKolegu, UrovenSpoluprace uroven) {
        spolupracovnici.put(idKolegu, uroven);
    }

    public void odstranSpolupracu(int idKolegu) {
        spolupracovnici.remove(idKolegu);
    }

    public double priemernaKvalita() {
        if (spolupracovnici.isEmpty()) {
            return 0;
        }

        int sucet = 0;
        for (UrovenSpoluprace uroven : spolupracovnici.values()) {
            sucet += uroven.getHodnota();
        }
        return (double) sucet / spolupracovnici.size();
    }

    public abstract Skupina getSkupina();

    public abstract String spustiDovednost(DatabazaZamestnancov databaza);

    public String zakladnyVypis() {
        return "ID: " + id
                + ", meno: " + meno
                + ", priezvisko: " + priezvisko
                + ", rok narodenia: " + rokNarodenia
                + ", skupina: " + getSkupina().getNazov()
                + ", pocet spolupracovnikov: " + spolupracovnici.size()
                + ", priemerna kvalita: " + String.format("%.2f", priemernaKvalita());
    }
}
