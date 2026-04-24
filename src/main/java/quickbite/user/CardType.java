package quickbite.user;

public enum CardType {
    DEBIT("Debit"),
    CREDIT("Credit");

    private final String name;

    CardType(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return name;   
    }
}
