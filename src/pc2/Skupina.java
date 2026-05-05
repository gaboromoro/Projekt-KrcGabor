package pc2;

public enum Skupina {
    DATOVY_ANALYTIK("Datovy analytik"),
    BEZPECNOSTNY_SPECIALISTA("Bezpecnostny specialista");

    private final String nazov;

    Skupina(String nazov) {
        this.nazov = nazov;
    }

    public String getNazov() {
        return nazov;
    }
}
