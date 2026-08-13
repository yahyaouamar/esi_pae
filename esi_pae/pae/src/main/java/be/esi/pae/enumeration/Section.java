package be.esi.pae.enumeration;

public enum Section {
    GESTION(0),
    INDUSTRIELLE(1),
    RÉSEAU(2);

    private final int value;

    Section(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}