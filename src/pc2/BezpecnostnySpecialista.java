package pc2;

public class BezpecnostnySpecialista extends Zamestnanec {
    public BezpecnostnySpecialista(int id, String meno, String priezvisko, int rokNarodenia) {
        super(id, meno, priezvisko, rokNarodenia);
    }

    @Override
    public Skupina getSkupina() {
        return Skupina.BEZPECNOSTNY_SPECIALISTA;
    }

    @Override
    public String spustiDovednost(DatabazaZamestnancov databaza) {
        double riziko = vypocitajRizikoveSkore();
        return "Rizikove skore spoluprace je: " + String.format("%.2f", riziko);
    }

    public double vypocitajRizikoveSkore() {
        int pocet = getSpolupracovnici().size();
        double priemer = priemernaKvalita();

        if (pocet == 0) {
            return 0;
        }

        double zlaKvalita = 4 - priemer;
        return pocet * zlaKvalita * 10;
    }
}
