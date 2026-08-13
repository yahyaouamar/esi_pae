package be.esi.pae.enumeration;

public enum Genre {
    M(0),
    F(1);

    private final int value;

    Genre(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}