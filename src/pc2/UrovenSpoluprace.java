package pc2;

public enum UrovenSpoluprace {
    SPATNA(1, "spatna"),
    PRIEMERNA(2, "priemerna"),
    DOBRA(3, "dobra");

    private final int hodnota;
    private final String nazov;

    UrovenSpoluprace(int hodnota, String nazov) {
        this.hodnota = hodnota;
        this.nazov = nazov;
    }

    public int getHodnota() {
        return hodnota;
    }

    public String getNazov() {
        return nazov;
    }

    public static UrovenSpoluprace zVolby(int volba) {
        switch (volba) {
            case 1:
                return SPATNA;
            case 2:
                return PRIEMERNA;
            case 3:
                return DOBRA;
            default:
                return PRIEMERNA;
        }
    }
}
