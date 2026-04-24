package quickbite.orders;

public enum OrderType {
    PENDING("Pending"),
    PREPARING("Preparing"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled");

    private final String name;

    OrderType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    public static OrderType fromString(String text) {
        for (OrderType type : OrderType.values()) {
            if (type.name.equalsIgnoreCase(text)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No OrderType with name " + text);
    }
}
