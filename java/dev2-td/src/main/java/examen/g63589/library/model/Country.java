package examen.g63589.library.model;

public enum Country {
    BE("Belgium"),
    FR("France"),
    NL("Kingdom of the Netherlands"),
    LU("Luxembourg"),
    DE("Germany");

    private final String name;  // nom complet du pays

    Country(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

